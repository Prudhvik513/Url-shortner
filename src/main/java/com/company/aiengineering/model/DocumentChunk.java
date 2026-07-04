package com.company.aiengineering.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentChunk {
    private String id;
    private String documentName;
    private String heading;
    private String content;
    private Integer sequence;
    private Map<String, Object> metadata;
}
