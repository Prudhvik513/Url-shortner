package com.company.aiengineering.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IngestionResponse {
    private String status;
    private String documentName;
    private int documentsProcessed;
    private int sectionsParsed;
    private int chunksIndexed;
    private String message;
}