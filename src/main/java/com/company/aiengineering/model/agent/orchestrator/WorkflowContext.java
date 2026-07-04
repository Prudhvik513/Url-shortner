package com.company.aiengineering.model.orchestrator;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.model.agent.architecture.ArchitectureDesignResult;
import com.company.aiengineering.model.agent.code.CodeGenerationResult;
import com.company.aiengineering.model.agent.requirement.RequirementAnalysisResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Maintains the shared state of the orchestration workflow.
 *
 * This object is created when the workflow starts and is passed
 * between all agents. It stores the outputs of each stage along
 * with execution metadata, allowing the orchestrator to coordinate
 * the complete AI engineering pipeline.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkflowContext {

    /**
     * Workflow execution identifier.
     */
    private String executionId;

    /**
     * Project name.
     */
    private String projectName;

    /**
     * Module or feature name.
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
     * Original user requirement.
     */
    private String requirement;

    /**
     * Current workflow stage.
     */
    private String currentStage;

    /**
     * Overall workflow status.
     */
    private String workflowStatus;

    /**
     * Indicates whether clarification is required.
     */
    @Builder.Default
    private Boolean clarificationRequired = false;

    /**
     * Indicates whether workflow execution has completed.
     */
    @Builder.Default
    private Boolean completed = false;

    /**
     * Indicates whether workflow execution failed.
     */
    @Builder.Default
    private Boolean failed = false;

    /**
     * Retrieved RAG context shared across all agents.
     */
    private List<SearchResult> retrievedContext;

    /**
     * Requirement Analysis output.
     */
    private RequirementAnalysisResult requirementAnalysis;

    /**
     * Architecture Design output.
     */
    private ArchitectureDesignResult architectureDesign;

    /**
     * Code Generation output.
     */
    private CodeGenerationResult codeGeneration;

    /**
     * Execution history of all workflow stages.
     */
    private List<WorkflowExecution> workflowExecutions;

    /**
     * Current agent execution summary.
     */
    private AgentExecutionSummary executionSummary;

    /**
     * Current workflow warnings.
     */
    private List<String> warnings;

    /**
     * Recommendations produced during workflow execution.
     */
    private List<String> recommendations;

    /**
     * Overall workflow confidence score.
     */
    private Double confidenceScore;

    /**
     * Total processing time.
     */
    private Long processingTimeMs;

    /**
     * Workflow start time.
     */
    @Builder.Default
    private LocalDateTime startedAt = LocalDateTime.now();

    /**
     * Workflow completion time.
     */
    private LocalDateTime completedAt;

    /**
     * Additional workflow metadata.
     */
    private Map<String, Object> metadata;
}