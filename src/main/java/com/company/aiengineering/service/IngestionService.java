package com.company.aiengineering.service;

import com.company.aiengineering.dto.IngestionResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * Responsible for ingesting markdown documents,
 * chunking them, generating embeddings, and indexing.
 */
public interface IngestionService {

    IngestionResponse ingest(MultipartFile file);

    IngestionResponse ingestKnowledgeBase();

    IngestionResponse ingestDocument(String fileName);

    IngestionResponse reIndex();

}