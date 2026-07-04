package com.company.aiengineering.model.orchestrator;

/**
 * Represents the stages of the AI Engineering workflow.
 *
 * The Orchestrator executes these stages sequentially to transform
 * a business requirement into a production-ready application.
 */
public enum WorkflowStage {

    /**
     * Workflow has been initialized but execution has not started.
     */
    INITIALIZED,

    /**
     * Retrieving relevant project knowledge using RAG.
     */
    RAG_RETRIEVAL,

    /**
     * Analyzing the business requirement.
     */
    REQUIREMENT_ANALYSIS,

    /**
     * Waiting for business/user clarification before proceeding.
     */
    WAITING_FOR_CLARIFICATION,

    /**
     * Designing the software architecture.
     */
    ARCHITECTURE_DESIGN,

    /**
     * Generating production source code, tests, and documentation.
     */
    CODE_GENERATION,

    /**
     * Workflow completed successfully.
     */
    COMPLETED,

    /**
     * Workflow failed due to an unrecoverable error.
     */
    FAILED,

    /**
     * Workflow execution was cancelled.
     */
    CANCELLED
}