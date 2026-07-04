package com.company.aiengineering.dto;

import com.company.aiengineering.model.SearchResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetrievalResponse {

    private String status;

    private String message;

    private String query;

    private Integer totalResults;

    private List<SearchResult> results;

    private Long processingTimeMs;

    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}