package com.company.aiengineering.service;

import com.company.aiengineering.model.DocumentChunk;
import com.company.aiengineering.model.SearchResult;

import java.util.List;

/**
 * Handles indexing and retrieval from the vector database.
 */
public interface VectorStoreService {

    /**
     * Index document chunks into the vector database.
     *
     * @param chunks document chunks
     */
    void index(List<DocumentChunk> chunks);

    /**
     * Perform vector similarity search.
     *
     * @param queryEmbedding embedding vector
     * @param topK number of results
     * @return search results
     */
    List<SearchResult> similaritySearch(List<Float> queryEmbedding, int topK);

}