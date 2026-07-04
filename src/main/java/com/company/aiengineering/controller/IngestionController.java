package com.company.aiengineering.controller;

import com.company.aiengineering.dto.IngestionResponse;
import com.company.aiengineering.service.IngestionService;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/v1/ingestion")
@RequiredArgsConstructor
public class IngestionController {

    private final IngestionService ingestionService;

    /**
     * Upload and ingest a Markdown file.
     */
    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IngestionResponse> uploadMarkdown(

            @RequestPart("file") MultipartFile file) {

        log.info("Received ingestion request for file: {}",
                file.getOriginalFilename());

        IngestionResponse response =
                ingestionService.ingest(file);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    /**
     * Ingest all markdown files from the configured knowledge folder.
     */
    @PostMapping(
            value = "/knowledge-base",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IngestionResponse> ingestKnowledgeBase() {

        log.info("Starting knowledge base ingestion.");

        IngestionResponse response =
                ingestionService.ingestKnowledgeBase();

        return ResponseEntity.ok(response);
    }

    /**
     * Re-index all documents.
     */
    @PostMapping(
            value = "/reindex",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IngestionResponse> reindex() {

        log.info("Starting full re-index.");

        IngestionResponse response =
                ingestionService.reIndex();

        return ResponseEntity.ok(response);
    }

    /**
     * Ingest a single markdown document from the knowledge folder.
     */
    @PostMapping(
            value = "/document/{fileName}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<IngestionResponse> ingestDocument(

            @PathVariable
            @NotBlank
            String fileName) {

        log.info("Ingesting document: {}", fileName);

        IngestionResponse response =
                ingestionService.ingestDocument(fileName);

        return ResponseEntity.ok(response);
    }

    /**
     * Health endpoint.
     */
    @GetMapping(
            value = "/health",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> health() {

        return ResponseEntity.ok("RAG Ingestion Service is UP");
    }
}