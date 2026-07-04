package com.company.aiengineering.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchResult {

    private String chunkId;

    private String documentName;

    private String heading;

    private String content;

    private Double score;
}