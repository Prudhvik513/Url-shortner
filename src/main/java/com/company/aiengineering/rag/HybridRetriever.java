package com.company.aiengineering.rag;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.rag.client.ChromaRestClient;
import com.company.aiengineering.rag.client.ChromaRestClient.ChromaQueryResponse;
import com.company.aiengineering.service.EmbeddingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Hybrid Retriever
 *
 * Flow:
 * Query
 *   ↓
 * Generate Embedding
 *   ↓
 * Chroma Vector Search
 *   ↓
 * Keyword Search
 *   ↓
 * Reciprocal Rank Fusion (RRF)
 *   ↓
 * Top-K Results
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class HybridRetriever {

    private final EmbeddingService embeddingService;
    private final ChromaRestClient chromaRestClient;

    @Value("${retrieval.top-k:5}")
    private int topK;

    /**
     * Hybrid retrieval entry point.
     */
    public List<SearchResult> retrieve(String query) {

        log.info("Executing Hybrid Retrieval for query: {}", query);

        List<Float> embedding = embeddingService.generateEmbedding(query);

        List<SearchResult> vectorResults =
                vectorSearch(embedding);

        List<SearchResult> keywordResults =
                keywordSearch(query, vectorResults);

        return reciprocalRankFusion(vectorResults, keywordResults)
                .stream()
                .limit(topK)
                .toList();
    }

    /**
     * Executes vector similarity search.
     */
    private List<SearchResult> vectorSearch(List<Float> embedding) {

        ChromaQueryResponse response =
                chromaRestClient.query(embedding, topK);

        if (response == null ||
                response.getDocuments() == null ||
                response.getDocuments().isEmpty()) {

            return Collections.emptyList();
        }

        List<SearchResult> results = new ArrayList<>();

        List<String> ids = response.getIds().get(0);
        List<String> docs = response.getDocuments().get(0);
        List<Double> distances = response.getDistances().get(0);
        List<Map<String, Object>> metadata = response.getMetadatas().get(0);

        for (int i = 0; i < docs.size(); i++) {

            Map<String, Object> meta =
                    metadata.size() > i ? metadata.get(i) : Map.of();

            results.add(SearchResult.builder()
                    .chunkId(ids.get(i))
                    .documentName(String.valueOf(meta.getOrDefault("document", "")))
                    .heading(String.valueOf(meta.getOrDefault("heading", "")))
                    .content(docs.get(i))
                    .score(1.0 - distances.get(i))
                    .build());
        }

        return results;
    }

    /**
     * Simple keyword search.
     *
     * Replace with Lucene/BM25 later.
     */
    private List<SearchResult> keywordSearch(String query,
                                             List<SearchResult> candidates) {

        Set<String> keywords = Arrays.stream(query.toLowerCase().split("\\s+"))
                .filter(word -> !word.isBlank())
                .collect(Collectors.toSet());

        return candidates.stream()
                .map(result -> {

                    long matches = keywords.stream()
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
     * Reciprocal Rank Fusion (RRF).
     */
    private List<SearchResult> reciprocalRankFusion(
            List<SearchResult> vectorResults,
            List<SearchResult> keywordResults) {

        final int k = 60;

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
                    SearchResult result = lookup.get(entry.getKey());
                    result.setScore(entry.getValue());
                    return result;
                })
                .collect(Collectors.toList());
    }
}