package com.company.aiengineering.rag.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class ChromaRestClient {

    private final WebClient webClient;

    @Value("${app.rag.collection-name}")
    private String collectionName;

    public ChromaRestClient(@Qualifier("chromaWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    /**
     * Creates the collection if it does not already exist.
     */
    public void createCollection() {

        try {

            Map<String, Object> request = new HashMap<>();
            request.put("name", collectionName);

            webClient.post()
                    .uri("/collections")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(request)
                    .retrieve()
                    .toBodilessEntity()
                    .block();

            log.info("Collection {} created.", collectionName);

        } catch (Exception ex) {
            log.debug("Collection already exists: {}", collectionName);
        }
    }

    /**
     * Add a document with embedding into Chroma.
     */
    public void addDocument(String id,
                            String document,
                            List<Float> embedding,
                            Map<String, Object> metadata) {

        Map<String, Object> body = new HashMap<>();

        body.put("ids", List.of(id));
        body.put("documents", List.of(document));
        body.put("embeddings", List.of(embedding));
        body.put("metadatas", List.of(metadata));

        webClient.post()
                .uri("/collections/{collection}/add", collectionName)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .toBodilessEntity()
                .block();

        log.info("Indexed document {}", id);
    }

    /**
     * Query Chroma by embedding.
     */
    public ChromaQueryResponse query(List<Float> embedding, int topK) {

        Map<String, Object> body = new HashMap<>();

        body.put("query_embeddings", List.of(embedding));
        body.put("n_results", topK);

        return webClient.post()
                .uri("/collections/{collection}/query", collectionName)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(ChromaQueryResponse.class)
                .block();
    }

    /**
     * Delete a document.
     */
    public void delete(String id) {

        Map<String, Object> body = new HashMap<>();
        body.put("ids", List.of(id));

        webClient.post()
                .uri("/collections/{collection}/delete", collectionName)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .toBodilessEntity()
                .block();
    }

    /**
     * Retrieve collection metadata.
     */
    public Object getCollection() {

        return webClient.get()
                .uri("/collections/{collection}", collectionName)
                .retrieve()
                .bodyToMono(Object.class)
                .block();
    }

    /**
     * Chroma Query Response DTO.
     */
    @lombok.Data
    public static class ChromaQueryResponse {

        private List<List<String>> ids;

        private List<List<String>> documents;

        private List<List<Double>> distances;

        private List<List<Map<String, Object>>> metadatas;

        private List<List<List<Float>>> embeddings;
    }
}