package com.company.aiengineering.service.impl;

import com.company.aiengineering.model.DocumentChunk;
import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.service.VectorStoreService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ChromaDB implementation of VectorStoreService.
 *
 * Supports:
 *  - Collection creation
 *  - Document indexing
 *  - Vector similarity search
 */
@Slf4j
@Service
public class ChromaVectorStoreService implements VectorStoreService {

    private final WebClient chromaClient;

    public ChromaVectorStoreService(@Qualifier("chromaWebClient") WebClient chromaClient) {
        this.chromaClient = chromaClient;
    }

    @Value("${app.rag.collection-name}")
    private String collectionName;

    @Override
    public void index(List<DocumentChunk> chunks) {

        if (chunks == null || chunks.isEmpty()) {
            log.warn("No chunks available for indexing.");
            return;
        }

        log.info("Indexing {} chunks into Chroma.", chunks.size());

        try {

            createCollectionIfRequired();

            for (DocumentChunk chunk : chunks) {

                Map<String, Object> payload = new HashMap<>();

                payload.put("ids", List.of(chunk.getId()));
                payload.put("documents", List.of(chunk.getContent()));
                payload.put("metadatas", List.of(buildMetadata(chunk)));

                /*
                 * NOTE:
                 * This assumes embeddings are already generated.
                 * If you later integrate EmbeddingService here,
                 * include:
                 *
                 * payload.put("embeddings", List.of(embedding));
                 */

                chromaClient.post()
                        .uri("/collections/{collection}/add", collectionName)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(payload)
                        .retrieve()
                        .toBodilessEntity()
                        .block();
            }

            log.info("Successfully indexed {} chunks.", chunks.size());

        } catch (Exception ex) {

            log.error("Failed to index documents into Chroma.", ex);

            throw new RuntimeException("Vector indexing failed.", ex);
        }
    }

    @Override
    public List<SearchResult> similaritySearch(List<Float> queryEmbedding, int topK) {

        log.info("Executing vector similarity search.");

        try {

            Map<String, Object> payload = new HashMap<>();

            payload.put("query_embeddings", List.of(queryEmbedding));
            payload.put("n_results", topK);

            ChromaQueryResponse response = chromaClient.post()
                    .uri("/collections/{collection}/query", collectionName)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(payload)
                    .retrieve()
                    .bodyToMono(ChromaQueryResponse.class)
                    .block();

            return mapResults(response);

        } catch (Exception ex) {

            log.error("Vector search failed.", ex);

            throw new RuntimeException("Unable to perform similarity search.", ex);
        }
    }

    /**
     * Creates collection if it doesn't already exist.
     */
    private void createCollectionIfRequired() {

        try {

            Map<String, Object> body = new HashMap<>();
            body.put("name", collectionName);

            chromaClient.post()
                    .uri("/collections")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .toBodilessEntity()
                    .block();

        } catch (Exception ignored) {
            // Collection already exists.
        }

    }

    private Map<String, Object> buildMetadata(DocumentChunk chunk) {

        Map<String, Object> metadata = new HashMap<>();

        metadata.put("document", chunk.getDocumentName());
        metadata.put("heading", chunk.getHeading());
        metadata.put("sequence", chunk.getSequence());

        if (chunk.getMetadata() != null) {
            metadata.putAll(chunk.getMetadata());
        }

        return metadata;
    }

    private List<SearchResult> mapResults(ChromaQueryResponse response) {

        List<SearchResult> results = new ArrayList<>();

        if (response == null ||
                response.getDocuments() == null ||
                response.getDocuments().isEmpty()) {

            return results;
        }

        List<String> ids =
                response.getIds().isEmpty() ? List.of() : response.getIds().get(0);

        List<String> docs =
                response.getDocuments().isEmpty() ? List.of() : response.getDocuments().get(0);

        List<Double> distances =
                response.getDistances().isEmpty() ? List.of() : response.getDistances().get(0);

        List<Map<String, Object>> metadata =
                response.getMetadatas().isEmpty() ? List.of() : response.getMetadatas().get(0);

        for (int i = 0; i < docs.size(); i++) {

            Map<String, Object> meta =
                    metadata.size() > i ? metadata.get(i) : Map.of();

            results.add(SearchResult.builder()
                    .chunkId(ids.size() > i ? ids.get(i) : "")
                    .documentName(String.valueOf(meta.getOrDefault("document", "")))
                    .heading(String.valueOf(meta.getOrDefault("heading", "")))
                    .content(docs.get(i))
                    .score(distances.size() > i ? 1 - distances.get(i) : 0.0)
                    .build());

        }

        return results;
    }

    /**
     * DTO representing Chroma query response.
     */
    @lombok.Data
    public static class ChromaQueryResponse {

        private List<List<String>> ids = new ArrayList<>();

        private List<List<String>> documents = new ArrayList<>();

        private List<List<Double>> distances = new ArrayList<>();

        private List<List<Map<String, Object>>> metadatas = new ArrayList<>();

    }

}