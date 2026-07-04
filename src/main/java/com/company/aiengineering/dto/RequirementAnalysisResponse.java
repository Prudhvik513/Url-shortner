package com.company.aiengineering.dto;

import com.company.aiengineering.model.SearchResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Response DTO returned by the Requirement Analysis Agent.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequirementAnalysisResponse {

    /**
     * Processing status.
     */
    private String status;

    /**
     * Response message.
     */
    private String message;

    /**
     * Original user requirement.
     */
    private String requirement;

    /**
     * AI-generated summary.
     */
    private String summary;

    /**
     * Functional requirements.
     */
    private List<String> functionalRequirements;

    /**
     * Non-functional requirements.
     */
    private List<String> nonFunctionalRequirements;

    /**
     * Assumptions identified by the agent.
     */
    private List<String> assumptions;

    /**
     * Questions requiring clarification.
     */
    private List<String> clarificationQuestions;

    /**
     * Suggested modules/components.
     */
    private List<String> modules;

    /**
     * Dependencies identified.
     */
    private List<String> dependencies;

    /**
     * Risks identified.
     */
    private List<String> risks;

    /**
     * Acceptance criteria.
     */
    private List<String> acceptanceCriteria;

    /**
     * Suggested user stories.
     */
    private List<String> userStories;

    /**
     * Retrieved RAG context (optional).
     */
    private List<SearchResult> retrievedContext;

    /**
     * Additional metadata.
     */
    private Map<String, Object> metadata;

    /**
     * Number of retrieved chunks.
     */
    private Integer retrievedChunks;

    /**
     * LLM model used.
     */
    private String model;

    /**
     * Processing time in milliseconds.
     */
    private Long processingTimeMs;

    /**
     * Response timestamp.
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}