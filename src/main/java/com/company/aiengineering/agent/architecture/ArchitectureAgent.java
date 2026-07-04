package com.company.aiengineering.agent.architecture;

import com.company.aiengineering.model.agent.architecture.ArchitectureAgentRequest;
import com.company.aiengineering.model.agent.architecture.ArchitectureAgentResponse;
/**
 * Contract for the Architecture Agent.
 *
 * Responsibilities:
 * <ul>
 *     <li>Consume the Requirement Analysis output.</li>
 *     <li>Generate a high-level solution architecture.</li>
 *     <li>Recommend architecture patterns and technology stack.</li>
 *     <li>Produce API, database and deployment design.</li>
 *     <li>Return a structured ArchitectureDesignResult.</li>
 * </ul>
 *
 * The implementation should:
 * <ol>
 *     <li>Validate the incoming request.</li>
 *     <li>Retrieve additional RAG context (optional).</li>
 *     <li>Build the architecture prompt.</li>
 *     <li>Invoke the LLM.</li>
 *     <li>Parse the structured JSON response.</li>
 *     <li>Return an ArchitectureAgentResponse.</li>
 * </ol>
 */
public interface ArchitectureAgent {

    /**
     * Executes the Architecture Agent workflow.
     *
     * @param request Architecture agent request
     * @return Architecture agent response
     */
    ArchitectureAgentResponse execute(ArchitectureAgentRequest request);

}