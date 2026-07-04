package com.company.aiengineering.model;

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
public class KnowledgeDocument {

    private String id;

    private String fileName;

    private String path;

    private String content;

    private Integer totalChunks;

    private List<DocumentChunk> chunks;

    private LocalDateTime indexedAt;
}