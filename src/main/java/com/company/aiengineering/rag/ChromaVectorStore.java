package com.company.aiengineering.rag;

import com.company.aiengineering.model.DocumentChunk;
import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.rag.client.ChromaRestClient;
import com.company.aiengineering.rag.client.ChromaRestClient.ChromaQueryResponse;
import com.company.aiengineering.service.EmbeddingService;
import com.company.aiengineering.service.VectorStoreService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Wrapper around Chroma REST client.
 *
 * Responsibilities:
 * - Create collection
 * - Store embeddings
 * - Vector similarity search
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ChromaVectorStore implements VectorStoreService {

    private final ChromaRestClient chromaRestClient;
    private final EmbeddingService embeddingService;

    @PostConstruct
    public void initialize() {
        chromaRestClient.createCollection();
        log.info("Chroma Vector Store initialized.");
    }

    /**
     * Index a single chunk.
     */
    public void add(DocumentChunk chunk) {

        List<Float> embedding =
                embeddingService.generateEmbedding(chunk.getContent());

        Map<String, Object> metadata = new HashMap<>();

        metadata.put("document", chunk.getDocumentName());
        metadata.put("heading", chunk.getHeading());
        metadata.put("sequence", chunk.getSequence());

        if (chunk.getMetadata() != null) {
            metadata.putAll(chunk.getMetadata());
        }

        chromaRestClient.addDocument(
                chunk.getId(),
                chunk.getContent(),
                embedding,
                metadata
        );

        log.info("Indexed chunk {}", chunk.getId());
    }

    /**
     * Bulk index.
     */
    @Override
    public void index(List<DocumentChunk> chunks) {
        addAll(chunks);
    }

    public void addAll(List<DocumentChunk> chunks) {

        if (chunks == null || chunks.isEmpty()) {
            return;
        }

        chunks.forEach(this::add);

        log.info("{} chunks indexed.", chunks.size());
    }

    /**
     * Similarity Search.
     */
    @Override
    public List<SearchResult> similaritySearch(List<Float> queryEmbedding, int topK) {

        ChromaQueryResponse response =
                chromaRestClient.query(queryEmbedding, topK);

        return map(response);
    }

    /**
     * Delete vector.
     */
    public void delete(String id) {
        chromaRestClient.delete(id);
    }

    /**
     * Collection metadata.
     */
    public Object collectionInfo() {
        return chromaRestClient.getCollection();
    }

    /**
     * Maps Chroma response to SearchResult.
     */
    private List<SearchResult> map(ChromaQueryResponse response) {

        List<SearchResult> results = new ArrayList<>();

        if (response == null ||
                response.getDocuments() == null ||
                response.getDocuments().isEmpty()) {

            return results;
        }

        List<String> ids = response.getIds().get(0);
        List<String> docs = response.getDocuments().get(0);
        List<Double> distances = response.getDistances().get(0);
        List<Map<String, Object>> metadata = response.getMetadatas().get(0);

        for (int i = 0; i < docs.size(); i++) {

            Map<String, Object> meta = metadata.get(i);

            results.add(SearchResult.builder()
                    .chunkId(ids.get(i))
                    .documentName(String.valueOf(meta.getOrDefault("document", "")))
                    .heading(String.valueOf(meta.getOrDefault("heading", "")))
                    .content(docs.get(i))
                    .score(1 - distances.get(i))
                    .build());
        }

        return results;
    }
}