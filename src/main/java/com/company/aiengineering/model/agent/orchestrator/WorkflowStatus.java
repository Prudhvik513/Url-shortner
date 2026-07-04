package com.company.aiengineering.model.orchestrator;

/**
 * Represents the overall execution status of the AI Engineering workflow.
 *
 * Unlike {@link WorkflowStage}, which indicates the current step being
 * executed, WorkflowStatus represents the overall health and progress
 * of the orchestration process.
 */
public enum WorkflowStatus {

    /**
     * Workflow has been created but execution has not yet started.
     */
    NOT_STARTED,

    /**
     * Workflow is currently executing.
     */
    IN_PROGRESS,

    /**
     * Workflow execution completed successfully.
     */
    COMPLETED,

    /**
     * Workflow completed with some recoverable failures.
     */
    PARTIAL_SUCCESS,

    /**
     * Workflow is waiting for clarification from the user before
     * continuing execution.
     */
    WAITING_FOR_USER,

    /**
     * Workflow execution failed due to an unrecoverable error.
     */
    FAILED,

    /**
     * Workflow execution was cancelled.
     */
    CANCELLED
}