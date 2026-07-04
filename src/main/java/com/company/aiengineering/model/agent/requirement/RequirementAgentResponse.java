package com.company.aiengineering.model.agent.requirement;

import com.company.aiengineering.model.SearchResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Response returned by the Requirement Analysis Agent.
 *
 * This response is consumed by the Agent Orchestrator to determine
 * whether the workflow should proceed to the Architecture Agent
 * or pause for business clarification.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequirementAgentResponse {

    /**
     * Overall execution status.
     * SUCCESS | FAILED | PARTIAL_SUCCESS
     */
    private String status;

    /**
     * Human-readable execution message.
     */
    private String message;

    /**
     * Original user requirement.
     */
    private String requirement;

    /**
     * Structured analysis result produced by the agent.
     */
    private RequirementAnalysisResult analysisResult;

    /**
     * Indicates whether the workflow can continue
     * to the Architecture Agent.
     */
    private Boolean readyForArchitecture;

    /**
     * Indicates whether clarification from the
     * business user is required.
     */
    private Boolean clarificationRequired;

    /**
     * Clarification questions extracted from the analysis.
     * Duplicated here for easy consumption by UI/API clients.
     */
    private List<String> clarificationQuestions;

    /**
     * Retrieved RAG context.
     */
    private List<SearchResult> retrievedContext;

    /**
     * Number of retrieved RAG chunks.
     */
    private Integer retrievedChunks;

    /**
     * AI model used.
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
    private String agentName = "RequirementAnalysisAgent";

    /**
     * Prompt version used during execution.
     */
    @Builder.Default
    private String promptVersion = "v2";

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
     * Timestamp of execution.
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}