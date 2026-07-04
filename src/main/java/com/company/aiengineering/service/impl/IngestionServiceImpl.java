package com.company.aiengineering.service.impl;

import com.company.aiengineering.dto.IngestionResponse;
import com.company.aiengineering.exception.RAGException;
import com.company.aiengineering.model.DocumentChunk;
import com.company.aiengineering.rag.MarkdownChunker;
import com.company.aiengineering.rag.MarkdownParser;
import com.company.aiengineering.service.IngestionService;
import com.company.aiengineering.service.VectorStoreService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class IngestionServiceImpl implements IngestionService {

    private final MarkdownParser markdownParser;
    private final MarkdownChunker markdownChunker;
    private final VectorStoreService vectorStoreService;

    @Value("${app.ingestion.knowledge-base-path}")
    private String knowledgeBasePath;

    @Override
    public IngestionResponse ingest(MultipartFile file) {

        try {

            log.info("Starting ingestion for {}", file.getOriginalFilename());

            List<DocumentChunk> sections =
                    markdownParser.parse(
                            file.getInputStream(),
                            file.getOriginalFilename());

            List<DocumentChunk> chunks =
                    markdownChunker.chunk(sections);

            vectorStoreService.index(chunks);

            return buildResponse(
                    file.getOriginalFilename(),
                    sections.size(),
                    chunks.size(),
                    "SUCCESS"
            );

        } catch (IOException ex) {

            log.error("Failed to ingest markdown", ex);

            throw new RAGException(
                    "Unable to ingest markdown document.",
                    ex
            );
        }
    }

    @Override
    public IngestionResponse ingestKnowledgeBase() {

        try {

            Path root = Path.of(knowledgeBasePath);

            if (!Files.exists(root)) {
                throw new RAGException("Knowledge base directory not found.");
            }

            int documents = 0;
            int chunks = 0;

            List<Path> markdownFiles = Files.walk(root)
                    .filter(Files::isRegularFile)
                    .filter(file ->
                            file.toString().endsWith(".md"))
                    .toList();

            for (Path markdown : markdownFiles) {

                List<DocumentChunk> parsed =
                        markdownParser.parse(markdown);

                List<DocumentChunk> chunkList =
                        markdownChunker.chunk(parsed);

                vectorStoreService.index(chunkList);

                documents++;
                chunks += chunkList.size();

                log.info("Indexed {}", markdown.getFileName());
            }

            return IngestionResponse.builder()
                    .status("SUCCESS")
                    .documentsProcessed(documents)
                    .chunksIndexed(chunks)
                    .message("Knowledge Base Indexed Successfully")
                    .build();

        } catch (IOException ex) {

            throw new RAGException(
                    "Knowledge Base ingestion failed.",
                    ex);
        }
    }

    @Override
    public IngestionResponse ingestDocument(String fileName) {

        try {

            Path path = Path.of(knowledgeBasePath, fileName);

            if (!Files.exists(path)) {
                throw new RAGException("Document not found : " + fileName);
            }

            List<DocumentChunk> parsed =
                    markdownParser.parse(path);

            List<DocumentChunk> chunks =
                    markdownChunker.chunk(parsed);

            vectorStoreService.index(chunks);

            return buildResponse(
                    fileName,
                    parsed.size(),
                    chunks.size(),
                    "SUCCESS");

        } catch (IOException ex) {

            throw new RAGException(
                    "Unable to ingest document.",
                    ex);
        }
    }

    @Override
    public IngestionResponse reIndex() {

        log.info("Starting full knowledge base re-index.");

        return ingestKnowledgeBase();
    }

    /**
     * Utility method to build response.
     */
    private IngestionResponse buildResponse(
            String documentName,
            int sections,
            int chunks,
            String status) {

        return IngestionResponse.builder()
                .status(status)
                .documentName(documentName)
                .documentsProcessed(1)
                .sectionsParsed(sections)
                .chunksIndexed(chunks)
                .message("Document indexed successfully.")
                .build();
    }
}