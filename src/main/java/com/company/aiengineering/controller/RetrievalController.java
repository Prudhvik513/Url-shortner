package com.company.aiengineering.controller;

import com.company.aiengineering.dto.RetrievalRequest;
import com.company.aiengineering.dto.RetrievalResponse;
import com.company.aiengineering.service.RetrievalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/retrieval")
public class RetrievalController {

    private final RetrievalService retrievalService;

    /**
     * Perform hybrid retrieval from the vector store.
     */
    @PostMapping("/search")
    public ResponseEntity<RetrievalResponse> search(
            @Valid @RequestBody RetrievalRequest request) {

        log.info("Received retrieval request for query: {}",
                request.getQuery());

        RetrievalResponse response =
                retrievalService.retrieve(request);

        return ResponseEntity.ok(response);
    }

    /**
     * Retrieve only the most relevant context.
     */
    @PostMapping("/context")
    public ResponseEntity<RetrievalResponse> retrieveContext(
            @Valid @RequestBody RetrievalRequest request) {

        log.info("Retrieving context for requirement.");

        request.setIncludeContent(true);

        RetrievalResponse response =
                retrievalService.retrieve(request);

        return ResponseEntity.ok(response);
    }

    /**
     * Health check endpoint.
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {

        return ResponseEntity.ok(
                "Retrieval Service is running."
        );
    }
}