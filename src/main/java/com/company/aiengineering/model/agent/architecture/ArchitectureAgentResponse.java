package com.company.aiengineering.model.agent.architecture;

import com.company.aiengineering.model.SearchResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Response produced by the Architecture Agent.
 *
 * This response is consumed by the Coding Agent to generate
 * the complete application implementation.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArchitectureAgentResponse {

    /**
     * Overall execution status.
     * SUCCESS | FAILED | PARTIAL_SUCCESS
     */
    private String status;

    /**
     * Human readable execution message.
     */
    private String message;

    /**
     * Generated architecture design.
     */
    private ArchitectureDesignResult architectureResult;

    /**
     * Retrieved RAG context used during architecture generation.
     */
    private List<SearchResult> retrievedContext;

    /**
     * Number of retrieved RAG chunks.
     */
    private Integer retrievedChunks;

    /**
     * Indicates whether the architecture is complete enough
     * for the Coding Agent.
     */
    private Boolean readyForCodeGeneration;

    /**
     * Validation issues identified during architecture generation.
     */
    private List<String> validationMessages;

    /**
     * Recommendations for the Coding Agent.
     */
    private List<String> implementationRecommendations;

    /**
     * LLM model used.
     */
    private String model;

    /**
     * Processing time in milliseconds.
     */
    private Long processingTimeMs;

    /**
     * Unique execution identifier.
     */
    private String executionId;

    /**
     * Agent name.
     */
    @Builder.Default
    private String agentName = "ArchitectureAgent";

    /**
     * Prompt version.
     */
    @Builder.Default
    private String promptVersion = "v1";

    /**
     * Prompt token count.
     */
    private Integer promptTokens;

    /**
     * Completion token count.
     */
    private Integer completionTokens;

    /**
     * Total token count.
     */
    private Integer totalTokens;

    /**
     * Additional execution metadata.
     */
    private Map<String, Object> metadata;

    /**
     * Execution timestamp.
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

}