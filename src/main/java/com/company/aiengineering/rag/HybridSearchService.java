package com.company.aiengineering.rag;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.rag.client.ChromaRestClient;
import com.company.aiengineering.rag.client.ChromaRestClient.ChromaQueryResponse;
import com.company.aiengineering.service.EmbeddingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Hybrid Search
 *
 * Pipeline:
 * Query
 *   ↓
 * Embedding
 *   ↓
 * Chroma Vector Search
 *   ↓
 * Keyword Search
 *   ↓
 * Reciprocal Rank Fusion
 *   ↓
 * Top K Results
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HybridSearchService {

    private final EmbeddingService embeddingService;
    private final ChromaRestClient chromaRestClient;

    @Value("${retrieval.top-k:5}")
    private int topK;

    /**
     * Executes Hybrid Search.
     */
    public List<SearchResult> search(String query) {

        log.info("Hybrid Search started for query : {}", query);

        // Step 1 : Generate embedding
        List<Float> embedding = embeddingService.generateEmbedding(query);

        // Step 2 : Vector Search
        List<SearchResult> vectorResults =
                vectorSearch(embedding, topK);

        // Step 3 : Keyword Search
        List<SearchResult> keywordResults =
                keywordSearch(query, vectorResults);

        // Step 4 : Merge using RRF
        List<SearchResult> merged =
                reciprocalRankFusion(vectorResults, keywordResults);

        return merged.stream()
                .limit(topK)
                .toList();
    }

    /**
     * Vector Search against Chroma.
     */
    private List<SearchResult> vectorSearch(List<Float> embedding,
                                            int topK) {

        ChromaQueryResponse response =
                chromaRestClient.query(embedding, topK);

        if (response == null ||
                response.getDocuments() == null ||
                response.getDocuments().isEmpty()) {

            return Collections.emptyList();
        }

        List<SearchResult> results = new ArrayList<>();

        List<String> ids =
                response.getIds().get(0);

        List<String> docs =
                response.getDocuments().get(0);

        List<Double> distances =
                response.getDistances().get(0);

        List<Map<String, Object>> metadata =
                response.getMetadatas().get(0);

        for (int i = 0; i < docs.size(); i++) {

            Map<String, Object> meta =
                    metadata.get(i);

            results.add(SearchResult.builder()
                    .chunkId(ids.get(i))
                    .content(docs.get(i))
                    .documentName(String.valueOf(meta.getOrDefault("document", "")))
                    .heading(String.valueOf(meta.getOrDefault("heading", "")))
                    .score(1 - distances.get(i))
                    .build());

        }

        return results;
    }

    /**
     * Lightweight keyword search.
     *
     * Replace this later with Lucene/BM25.
     */
    private List<SearchResult> keywordSearch(String query,
                                             List<SearchResult> candidates) {

        Set<String> keywords =
                Arrays.stream(query.toLowerCase().split("\\s+"))
                        .collect(Collectors.toSet());

        return candidates.stream()
                .map(result -> {

                    long matches =
                            keywords.stream()
                                    .filter(word ->
                                            result.getContent()
                                                    .toLowerCase()
                                                    .contains(word))
                                    .count();

                    return SearchResult.builder()
                            .chunkId(result.getChunkId())
                            .documentName(result.getDocumentName())
                            .heading(result.getHeading())
                            .content(result.getContent())
                            .score((double) matches)
                            .build();

                })
                .sorted(Comparator.comparing(SearchResult::getScore).reversed())
                .toList();
    }

    /**
     * Reciprocal Rank Fusion.
     */
    private List<SearchResult> reciprocalRankFusion(
            List<SearchResult> vectorResults,
            List<SearchResult> keywordResults) {

        int k = 60;

        Map<String, Double> scores = new HashMap<>();
        Map<String, SearchResult> lookup = new HashMap<>();

        for (int i = 0; i < vectorResults.size(); i++) {

            SearchResult result = vectorResults.get(i);

            scores.merge(
                    result.getChunkId(),
                    1.0 / (k + i + 1),
                    Double::sum);

            lookup.put(result.getChunkId(), result);
        }

        for (int i = 0; i < keywordResults.size(); i++) {

            SearchResult result = keywordResults.get(i);

            scores.merge(
                    result.getChunkId(),
                    1.0 / (k + i + 1),
                    Double::sum);

            lookup.putIfAbsent(result.getChunkId(), result);
        }

        return scores.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .map(entry -> {

                    SearchResult result =
                            lookup.get(entry.getKey());

                    result.setScore(entry.getValue());

                    return result;

                })
                .collect(Collectors.toList());
    }
}