package com.company.aiengineering.orchestrator;

import com.company.aiengineering.model.orchestrator.OrchestratorRequest;
import com.company.aiengineering.model.orchestrator.OrchestratorResponse;

/**
 * Main entry point for the AI Engineering workflow.
 *
 * <p>The Orchestrator coordinates the execution of all specialized AI agents
 * to transform a business requirement into a production-ready software solution.
 *
 * <p>Typical workflow:
 * <ol>
 *     <li>Validate the incoming request.</li>
 *     <li>Retrieve project knowledge using RAG.</li>
 *     <li>Execute Requirement Analysis Agent.</li>
 *     <li>If clarification is required, stop and return the questions.</li>
 *     <li>Execute Architecture Agent.</li>
 *     <li>Execute Code Generation Agent.</li>
 *     <li>Aggregate all outputs into a single response.</li>
 * </ol>
 *
 * <p>This interface represents the public API of the orchestration layer.
 */
public interface OrchestratorAgent {

    /**
     * Executes the complete AI Engineering workflow.
     *
     * <p>Depending on the execution mode, this method may execute:
     * <ul>
     *     <li>Requirement Analysis only</li>
     *     <li>Architecture Design only</li>
     *     <li>Code Generation only</li>
     *     <li>The complete end-to-end workflow</li>
     * </ul>
     *
     * @param request the orchestration request containing the business
     *                requirement, project configuration, and execution
     *                preferences
     * @return the aggregated workflow response containing the outputs
     *         of all executed agents
     */
    OrchestratorResponse execute(OrchestratorRequest request);
}