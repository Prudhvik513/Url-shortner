package com.company.aiengineering.agent.requirement;

import com.company.aiengineering.model.agent.requirement.RequirementAgentRequest;
import com.company.aiengineering.model.agent.requirement.RequirementAgentResponse;
import com.company.aiengineering.exception.AgentExecutionException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * Executes the Requirement Analysis Agent workflow.
 *
 * Responsibilities:
 * - Validate request
 * - Execute RequirementAnalysisAgent
 * - Handle exceptions
 * - Log execution metrics
 *
 * This class will later be invoked by the AgentOrchestrator.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RequirementAgentExecutor {

    private final RequirementAnalysisAgent requirementAnalysisAgent;

    /**
     * Execute Requirement Analysis Agent.
     *
     * @param request Requirement request
     * @return RequirementAgentResponse
     */
    public RequirementAgentResponse execute(RequirementAgentRequest request) {

        validate(request);

        long start = System.currentTimeMillis();

        log.info("Starting Requirement Analysis Agent execution.");

        try {

            RequirementAgentResponse response =
                    requirementAnalysisAgent.execute(request);

            long executionTime = System.currentTimeMillis() - start;

            response.setProcessingTimeMs(executionTime);

            log.info(
                    "Requirement Analysis completed successfully in {} ms.",
                    executionTime);

            return response;

        } catch (Exception ex) {

            log.error("Requirement Analysis Agent execution failed.", ex);

            throw new AgentExecutionException(
                    "Requirement Analysis Agent execution failed.",
                    ex);
        }
    }

    /**
     * Validate incoming request.
     */
    private void validate(RequirementAgentRequest request) {

        if (request == null) {
            throw new AgentExecutionException(
                    "RequirementAgentRequest cannot be null.");
        }

        if (!StringUtils.hasText(request.getRequirement())) {
            throw new AgentExecutionException(
                    "Requirement cannot be empty.");
        }

        if (request.getTopK() == null || request.getTopK() <= 0) {
            request.setTopK(5);
        }

        if (request.getHybridSearch() == null) {
            request.setHybridSearch(Boolean.TRUE);
        }

        if (request.getIncludeContext() == null) {
            request.setIncludeContext(Boolean.TRUE);
        }

        if (!StringUtils.hasText(request.getRequirementType())) {
            request.setRequirementType("Functional");
        }

        if (!StringUtils.hasText(request.getModel())) {
            request.setModel("gpt-4.1");
        }
    }
}