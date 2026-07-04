package com.company.aiengineering.service.impl;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.service.EmbeddingService;
import com.company.aiengineering.service.VectorStoreService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Hybrid Retrieval Service
 *
 * Combines:
 * 1. Vector Similarity Search (Chroma)
 * 2. Keyword Search (BM25 placeholder)
 * 3. Reciprocal Rank Fusion (RRF)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HybridRetrievalService {

    private final EmbeddingService embeddingService;
    private final VectorStoreService vectorStoreService;

    /**
     * Retrieve relevant context using Hybrid Search.
     *
     * @param query requirement/query
     * @return ranked search results
     */
    public List<SearchResult> retrieve(String query, int topK, boolean hybridSearch) {

        log.info("Executing retrieval for query: {}", query);

        if (query == null || query.isBlank()) {
            return List.of();
        }

        // Step 1 - Generate embedding
        List<Float> embedding = embeddingService.generateEmbedding(query);

        // Step 2 - Vector Search
        List<SearchResult> vectorResults =
                vectorStoreService.similaritySearch(embedding, topK);

        if (!hybridSearch) {
            return vectorResults;
        }

        // Step 3 - Keyword Search
        List<SearchResult> keywordResults =
                keywordSearch(query, vectorResults);

        // Step 4 - Reciprocal Rank Fusion
        List<SearchResult> merged =
                reciprocalRankFusion(vectorResults, keywordResults);

        return merged.stream()
                .limit(topK)
                .toList();
    }

    /**
     * Placeholder keyword search.
     *
     * Replace with Lucene / BM25 implementation later.
     */
    private List<SearchResult> keywordSearch(String query, List<SearchResult> candidates) {

        log.info("Executing keyword search...");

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

        Map<String, Double> scoreMap = new HashMap<>();
        Map<String, SearchResult> resultMap = new HashMap<>();

        int k = 60;

        // Vector ranking
        for (int i = 0; i < vectorResults.size(); i++) {

            SearchResult result = vectorResults.get(i);

            scoreMap.merge(
                    result.getChunkId(),
                    1.0 / (k + i + 1),
                    Double::sum
            );

            resultMap.put(result.getChunkId(), result);
        }

        // Keyword ranking
        for (int i = 0; i < keywordResults.size(); i++) {

            SearchResult result = keywordResults.get(i);

            scoreMap.merge(
                    result.getChunkId(),
                    1.0 / (k + i + 1),
                    Double::sum
            );

            resultMap.putIfAbsent(result.getChunkId(), result);
        }

        return scoreMap.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .map(entry -> {
                    SearchResult result = resultMap.get(entry.getKey());
                    result.setScore(entry.getValue());
                    return result;
                })
                .collect(Collectors.toList());
    }
}