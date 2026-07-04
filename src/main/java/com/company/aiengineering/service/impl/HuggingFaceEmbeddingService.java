package com.company.aiengineering.service.impl;

import com.company.aiengineering.service.EmbeddingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;

/**
 * Generates embeddings using HuggingFace Inference API.
 *
 * Model:
 * sentence-transformers/all-MiniLM-L6-v2
 */
@Slf4j
@Service
public class HuggingFaceEmbeddingService implements EmbeddingService {

    private final WebClient webClient;

    @Value("${huggingface.model:sentence-transformers/all-MiniLM-L6-v2}")
    private String model;

    public HuggingFaceEmbeddingService(
            @Qualifier("huggingFaceWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public List<Float> generateEmbedding(String text) {

        log.info("Generating embedding for text ({} chars)", text.length());

        try {

            HuggingFaceRequest request = new HuggingFaceRequest(text);

            List<?> response = webClient.post()
                    .uri("/models/" + model)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(List.class)
                    .block();

            if (response == null || response.isEmpty()) {
                throw new RuntimeException("Empty embedding response received from HuggingFace.");
            }

            List<Float> embedding = new ArrayList<>();

            for (Object value : response) {

                if (value instanceof Number number) {
                    embedding.add(number.floatValue());
                }

            }

            log.info("Embedding generated successfully. Dimension={}", embedding.size());

            return embedding;

        } catch (Exception ex) {

            log.error("Failed to generate embedding.", ex);

            throw new RuntimeException("Embedding generation failed.", ex);
        }
    }

    /**
     * HuggingFace request payload.
     */
    private record HuggingFaceRequest(String inputs) {
    }
}