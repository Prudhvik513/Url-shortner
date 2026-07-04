package com.company.aiengineering.agent.architecture;

import com.company.aiengineering.exception.AgentExecutionException;
import com.company.aiengineering.agent.architecture.ArchitectureAgent;
import com.company.aiengineering.model.agent.architecture.ArchitectureAgentRequest;
import com.company.aiengineering.model.agent.architecture.ArchitectureAgentResponse;
import com.company.aiengineering.model.agent.architecture.ArchitectureDesignResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

/**
 * Default implementation of the Architecture Agent.
 *
 * Responsibilities:
 * <ul>
 *     <li>Validate incoming request.</li>
 *     <li>Execute the Architecture Agent.</li>
 *     <li>Build the ArchitectureAgentResponse.</li>
 * </ul>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ArchitectureAgentImpl implements ArchitectureAgent {

    private final ArchitectureAgentExecutor architectureAgentExecutor;

    @Override
    public ArchitectureAgentResponse execute(
            ArchitectureAgentRequest request) {

        long startTime = System.currentTimeMillis();

        validate(request);

        try {

            log.info("Starting Architecture Agent for project [{}], module [{}]",
                    request.getProjectName(),
                    request.getModuleName());

            ArchitectureDesignResult architectureResult =
                    architectureAgentExecutor.execute(request);

            long processingTime = System.currentTimeMillis() - startTime;

            return ArchitectureAgentResponse.builder()
                    .status("SUCCESS")
                    .message("Architecture generated successfully.")
                    .architectureResult(architectureResult)
                    .retrievedContext(request.getRetrievedContext())
                    .retrievedChunks(
                            request.getRetrievedContext() == null
                                    ? 0
                                    : request.getRetrievedContext().size()
                    )
                    .readyForCodeGeneration(
                            architectureResult.getReadyForCodeGeneration()
                    )
                    .validationMessages(new ArrayList<>())
                    .implementationRecommendations(
                            architectureResult.getImplementationRecommendations()
                    )
                    .model(request.getModel())
                    .processingTimeMs(processingTime)
                    .executionId(UUID.randomUUID().toString())
                    .metadata(request.getMetadata())
                    .timestamp(LocalDateTime.now())
                    .build();

        } catch (Exception ex) {

            log.error("Architecture Agent execution failed.", ex);

            long processingTime = System.currentTimeMillis() - startTime;

            return ArchitectureAgentResponse.builder()
                    .status("FAILED")
                    .message(ex.getMessage())
                    .retrievedContext(request.getRetrievedContext())
                    .retrievedChunks(
                            request.getRetrievedContext() == null
                                    ? 0
                                    : request.getRetrievedContext().size()
                    )
                    .readyForCodeGeneration(false)
                    .validationMessages(
                            java.util.List.of(ex.getMessage())
                    )
                    .implementationRecommendations(new ArrayList<>())
                    .model(request.getModel())
                    .processingTimeMs(processingTime)
                    .executionId(UUID.randomUUID().toString())
                    .metadata(request.getMetadata())
                    .timestamp(LocalDateTime.now())
                    .build();
        }
    }

    /**
     * Validates the incoming request.
     */
    private void validate(ArchitectureAgentRequest request) {

        if (request == null) {
            throw new AgentExecutionException(
                    "ArchitectureAgentRequest cannot be null."
            );
        }

        if (request.getRequirementAnalysis() == null) {
            throw new AgentExecutionException(
                    "RequirementAnalysisResult is mandatory."
            );
        }

        if (Boolean.TRUE.equals(
                request.getRequirementAnalysis().getClarificationRequired())) {

            throw new AgentExecutionException(
                    "Requirement analysis is not complete. Clarifications are pending."
            );
        }

        if (!"READY".equalsIgnoreCase(
                request.getRequirementAnalysis().getReadinessStatus())) {

            throw new AgentExecutionException(
                    "Requirement analysis is not ready for architecture generation."
            );
        }
    }
}