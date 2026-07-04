package com.company.aiengineering.model.orchestrator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Represents the execution details of a single workflow stage
 * within the AI Engineering Orchestrator.
 *
 * Each agent execution (Requirement, Architecture, Code Generation)
 * creates one WorkflowExecution instance, allowing the orchestrator
 * to maintain a complete execution history.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkflowExecution {

    /**
     * Unique workflow execution identifier.
     */
    private String executionId;

    /**
     * Unique identifier for this stage execution.
     */
    private String stageExecutionId;

    /**
     * Workflow stage.
     *
     * Example:
     * REQUIREMENT_ANALYSIS
     * ARCHITECTURE_DESIGN
     * CODE_GENERATION
     */
    private String stage;

    /**
     * Agent responsible for this stage.
     *
     * Example:
     * RequirementAnalysisAgent
     * ArchitectureAgent
     * CodeGenerationAgent
     */
    private String agentName;

    /**
     * Execution order.
     */
    private Integer sequence;

    /**
     * Stage status.
     *
     * NOT_STARTED
     * IN_PROGRESS
     * COMPLETED
     * FAILED
     * SKIPPED
     * WAITING_FOR_USER
     */
    private String status;

    /**
     * Execution message.
     */
    private String message;

    /**
     * LLM model used.
     */
    private String model;

    /**
     * Prompt version used.
     */
    private String promptVersion;

    /**
     * Number of retrieved RAG chunks.
     */
    private Integer retrievedChunks;

    /**
     * Processing time in milliseconds.
     */
    private Long processingTimeMs;

    /**
     * Indicates whether the stage completed successfully.
     */
    @Builder.Default
    private Boolean successful = false;

    /**
     * Indicates whether user clarification is required.
     */
    @Builder.Default
    private Boolean clarificationRequired = false;

    /**
     * Confidence score for this stage.
     */
    private Double confidenceScore;

    /**
     * Warnings generated during execution.
     */
    private List<String> warnings;

    /**
     * Recommendations generated during execution.
     */
    private List<String> recommendations;

    /**
     * Error code (if any).
     */
    private String errorCode;

    /**
     * Error message (if any).
     */
    private String errorMessage;

    /**
     * Exception type (if execution failed).
     */
    private String exceptionType;

    /**
     * Workflow stage start time.
     */
    @Builder.Default
    private LocalDateTime startedAt = LocalDateTime.now();

    /**
     * Workflow stage completion time.
     */
    private LocalDateTime completedAt;

    /**
     * Additional execution metadata.
     */
    private Map<String, Object> metadata;
}