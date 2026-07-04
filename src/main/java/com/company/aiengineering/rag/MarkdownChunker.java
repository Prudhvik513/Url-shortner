package com.company.aiengineering.rag;

import com.company.aiengineering.model.DocumentChunk;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
public class MarkdownChunker {

    @Value("${chunking.chunk-size:500}")
    private int chunkSize;

    @Value("${chunking.chunk-overlap:50}")
    private int overlap;

    public List<DocumentChunk> chunk(List<DocumentChunk> sections) {

        List<DocumentChunk> chunks = new ArrayList<>();

        for (DocumentChunk section : sections) {
            chunks.addAll(chunk(section));
        }

        return chunks;
    }

    public List<DocumentChunk> chunk(DocumentChunk section) {

        List<DocumentChunk> chunks = new ArrayList<>();

        String content = section.getContent();

        int start = 0;
        int sequence = 1;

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