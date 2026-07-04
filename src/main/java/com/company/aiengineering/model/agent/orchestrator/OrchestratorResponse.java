package com.company.aiengineering.model.orchestrator;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.model.agent.architecture.ArchitectureAgentResponse;
import com.company.aiengineering.model.agent.code.CodeGenerationAgentResponse;
import com.company.aiengineering.model.agent.requirement.RequirementAgentResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Final response returned by the AI Engineering Orchestrator.
 *
 * This response aggregates the outputs of all individual agents
 * executed during the workflow and provides an end-to-end view
 * of the AI engineering process.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrchestratorResponse {

    /**
     * Overall workflow status.
     *
     * SUCCESS
     * PARTIAL_SUCCESS
     * FAILED
     * NEEDS_CLARIFICATION
     */
    private String status;

    /**
     * Human-readable response message.
     */
    private String message;

    /**
     * Workflow execution identifier.
     */
    private String executionId;

    /**
     * Current workflow stage.
     *
     * REQUIREMENT_ANALYSIS
     * ARCHITECTURE_DESIGN
     * CODE_GENERATION
     * COMPLETED
     */
    private String currentStage;

    /**
     * Overall workflow status.
     *
     * NOT_STARTED
     * IN_PROGRESS
     * COMPLETED
     * FAILED
     * WAITING_FOR_USER
     */
    private String workflowStatus;

    /**
     * Project name.
     */
    private String projectName;

    /**
     * Module name.
     */
    private String moduleName;

    /**
     * Feature identifier.
     */
    private String featureId;

    /**
     * Business domain.
     */
    private String domain;

    /**
     * Original business requirement.
     */
    private String requirement;

    /**
     * Request type determined during requirement analysis.
     */
    private String requestType;

    /**
     * Indicates whether clarification is required before continuing.
     */
    @Builder.Default
    private Boolean clarificationRequired = false;

    /**
     * Requirement Analysis Agent response.
     */
    private RequirementAgentResponse requirementResponse;

    /**
     * Architecture Agent response.
     */
    private ArchitectureAgentResponse architectureResponse;

    /**
     * Code Generation Agent response.
     */
    private CodeGenerationAgentResponse codeGenerationResponse;

    /**
     * Retrieved RAG context.
     */
    private List<SearchResult> retrievedContext;

    /**
     * Number of retrieved RAG documents.
     */
    private Integer retrievedChunks;

    /**
     * Overall workflow processing time.
     */
    private Long processingTimeMs;

    /**
     * Individual agent execution summary.
     */
    private AgentExecutionSummary executionSummary;

    /**
     * Workflow execution history.
     */
    private List<WorkflowExecution> workflowExecutions;

    /**
     * Current workflow context.
     */
    private WorkflowContext workflowContext;

    /**
     * Overall confidence score.
     */
    private Double confidenceScore;

    /**
     * Workflow warnings.
     */
    private List<String> warnings;

    /**
     * Recommendations for the user.
     */
    private List<String> recommendations;

    /**
     * Additional metadata.
     */
    private Map<String, Object> metadata;

    /**
     * Timestamp of workflow completion.
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}