package com.company.aiengineering.service.impl;

import com.company.aiengineering.model.DocumentChunk;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Splits parsed markdown sections into smaller document chunks.
 */
@Slf4j
@Service
public class MarkdownChunkerServiceImpl {

    @Value("${chunking.chunk-size:500}")
    private int chunkSize;

    @Value("${chunking.chunk-overlap:50}")
    private int overlap;

    public List<DocumentChunk> chunk(List<DocumentChunk> sections) {

        List<DocumentChunk> chunks = new ArrayList<>();

        if (sections == null || sections.isEmpty()) {
            return chunks;
        }

        for (DocumentChunk section : sections) {
            chunks.addAll(chunk(section));
        }

        return chunks;
    }

    public List<DocumentChunk> chunk(DocumentChunk section) {

        List<DocumentChunk> chunks = new ArrayList<>();

        if (section == null || section.getContent() == null) {
            return chunks;
        }

        String content = section.getContent();
        int sequence = 1;
        int start = 0;

        while (start < content.length()) {
            int end = Math.min(start + chunkSize, content.length());
            String chunkText = content.substring(start, end).trim();

            chunks.add(DocumentChunk.builder()
                    .id(UUID.randomUUID().toString())
                    .documentName(section.getDocumentName())
                    .heading(section.getHeading())
                    .content(chunkText)
                    .sequence(sequence++)
                    .metadata(section.getMetadata())
                    .build());

            if (end == content.length()) {
                break;
            }

            start = Math.max(0, end - overlap);
        }

        log.info("Generated {} chunks for {}", chunks.size(), section.getDocumentName());

        return chunks;
    }

    public List<DocumentChunk> chunk(String markdown, String documentName) {

        if (markdown == null || markdown.isBlank()) {
            return List.of();
        }

        DocumentChunk section = DocumentChunk.builder()
                .id(UUID.randomUUID().toString())
                .documentName(documentName)
                .heading("Document")
                .content(markdown)
                .sequence(1)
                .build();

        return chunk(section);
    }
}
