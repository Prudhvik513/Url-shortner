package com.company.aiengineering.service.impl;

import com.company.aiengineering.dto.RetrievalRequest;
import com.company.aiengineering.dto.RetrievalResponse;
import com.company.aiengineering.model.RetrievalContext;
import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.service.RetrievalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RetrievalServiceImpl implements RetrievalService {

    private final HybridRetrievalService hybridRetrievalService;

    @Value("${retrieval.top-k:5}")
    private int defaultTopK;

    @Override
    public RetrievalResponse retrieve(RetrievalRequest request) {

        log.info("Retrieving context for query.");

        int topK = request.getTopK() != null ? request.getTopK() : defaultTopK;
        boolean hybridSearch = request.getHybridSearch() == null || request.getHybridSearch();
        boolean includeContent = request.getIncludeContent() == null || request.getIncludeContent();

        List<SearchResult> results =
                hybridRetrievalService.retrieve(request.getQuery(), topK, hybridSearch);

        if (!includeContent) {
            results = results.stream()
                    .map(result -> SearchResult.builder()
                            .chunkId(result.getChunkId())
                            .documentName(result.getDocumentName())
                            .heading(result.getHeading())
                            .content("")
                            .score(result.getScore())
                            .build())
                    .toList();
        }

        RetrievalContext context = RetrievalContext.builder()
                .query(request.getQuery())
                .results(results)
                .totalResults(results.size())
                .build();

        return RetrievalResponse.builder()
                .status("SUCCESS")
                .message("Context retrieved successfully.")
                .query(request.getQuery())
                .totalResults(results.size())
                .results(results)
                .build();
    }
}