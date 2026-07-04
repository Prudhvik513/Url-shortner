package com.company.aiengineering.model.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Aggregated execution summary for the entire orchestration workflow.
 *
 * This model consolidates execution statistics from all agents and
 * provides a high-level overview of the workflow execution.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgentExecutionSummary {

    /**
     * Workflow execution identifier.
     */
    private String executionId;

    /**
     * Total number of workflow stages.
     */
    private Integer totalStages;

    /**
     * Number of successfully completed stages.
     */
    private Integer successfulStages;

    /**
     * Number of failed stages.
     */
    private Integer failedStages;

    /**
     * Number of skipped stages.
     */
    private Integer skippedStages;

    /**
     * Number of stages waiting for user clarification.
     */
    private Integer pendingStages;

    /**
     * Total number of executed agents.
     */
    private Integer totalAgents;

    /**
     * Number of successfully executed agents.
     */
    private Integer successfulAgents;

    /**
     * Number of failed agents.
     */
    private Integer failedAgents;

    /**
     * Overall workflow status.
     *
     * Examples:
     * SUCCESS
     * PARTIAL_SUCCESS
     * FAILED
     * NEEDS_CLARIFICATION
     */
    private String overallStatus;

    /**
     * Indicates whether the workflow completed successfully.
     */
    @Builder.Default
    private Boolean workflowCompleted = false;

    /**
     * Indicates whether user clarification is required.
     */
    @Builder.Default
    private Boolean clarificationRequired = false;

    /**
     * Current workflow stage.
     */
    private String currentStage;

    /**
     * Overall workflow confidence score.
     */
    private Double confidenceScore;

    /**
     * Total processing time across all agents.
     */
    private Long totalProcessingTimeMs;

    /**
     * Average processing time per agent.
     */
    private Long averageProcessingTimeMs;

    /**
     * Fastest executing agent.
     */
    private String fastestAgent;

    /**
     * Slowest executing agent.
     */
    private String slowestAgent;

    /**
     * Total RAG documents retrieved.
     */
    private Integer totalRetrievedChunks;

    /**
     * Total source code files generated.
     */
    private Integer generatedSourceFiles;

    /**
     * Total test files generated.
     */
    private Integer generatedTestFiles;

    /**
     * Total documentation files generated.
     */
    private Integer generatedDocumentationFiles;

    /**
     * Total generated artifacts.
     */
    private Integer totalGeneratedArtifacts;

    /**
     * Indicates whether the generated project is build-ready.
     */
    @Builder.Default
    private Boolean buildReady = false;

    /**
     * Indicates whether deployment artifacts were generated.
     */
    @Builder.Default
    private Boolean deploymentReady = false;

    /**
     * Overall execution warnings.
     */
    private List<String> warnings;

    /**
     * Overall recommendations.
     */
    private List<String> recommendations;

    /**
     * Individual agent execution results.
     */
    private List<AgentExecutionResult> agentExecutions;

    /**
     * Additional execution metrics.
     */
    private Map<String, Object> metrics;

    /**
     * Additional metadata.
     */
    private Map<String, Object> metadata;

    /**
     * Workflow start time.
     */
    private LocalDateTime startedAt;

    /**
     * Workflow completion time.
     */
    private LocalDateTime completedAt;
}