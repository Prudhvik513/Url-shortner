package com.company.aiengineering.orchestrator;

import com.company.aiengineering.model.orchestrator.OrchestratorRequest;
import com.company.aiengineering.model.orchestrator.OrchestratorResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StopWatch;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.UUID;

/**
 * Default implementation of the OrchestratorAgent.
 *
 * <p>This class is responsible for:
 * <ul>
 *     <li>Validating the incoming request.</li>
 *     <li>Delegating workflow execution to the OrchestratorExecutor.</li>
 *     <li>Handling exceptions.</li>
 *     <li>Returning the aggregated workflow response.</li>
 * </ul>
 *
 * <p>Business logic should remain inside the OrchestratorExecutor.
 * This class acts as a thin orchestration layer.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrchestratorAgentImpl implements OrchestratorAgent {

    private final OrchestratorExecutor orchestratorExecutor;

    @Override
    public OrchestratorResponse execute(OrchestratorRequest request) {

        validate(request);

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        String executionId = UUID.randomUUID().toString();

        try {

            log.info("Starting AI Engineering workflow. ExecutionId={}", executionId);

            OrchestratorResponse response =
                    orchestratorExecutor.execute(request, executionId);

            stopWatch.stop();

            response.setExecutionId(executionId);
            response.setProcessingTimeMs(stopWatch.getTotalTimeMillis());
            response.setTimestamp(LocalDateTime.now());

            log.info(
                    "Workflow completed successfully. ExecutionId={}, ProcessingTime={} ms",
                    executionId,
                    stopWatch.getTotalTimeMillis());

            return response;

        } catch (Exception ex) {

            if (stopWatch.isRunning()) {
                stopWatch.stop();
            }

            log.error(
                    "Workflow execution failed. ExecutionId={}",
                    executionId,
                    ex);

            return buildFailureResponse(
                    request,
                    executionId,
                    stopWatch.getTotalTimeMillis(),
                    ex);
        }
    }

    /**
     * Validates the incoming orchestration request.
     */
    private void validate(OrchestratorRequest request) {

        if (request == null) {
            throw new IllegalArgumentException(
                    "OrchestratorRequest cannot be null.");
        }

        if (!StringUtils.hasText(request.getProjectName())) {
            throw new IllegalArgumentException(
                    "Project name is required.");
        }

        if (!StringUtils.hasText(request.getModuleName())) {
            throw new IllegalArgumentException(
                    "Module name is required.");
        }

        if (!StringUtils.hasText(request.getRequirement())) {
            throw new IllegalArgumentException(
                    "Business requirement is required.");
        }

        if (!StringUtils.hasText(request.getExecutionMode())) {
            throw new IllegalArgumentException(
                    "Execution mode is required.");
        }
    }

    /**
     * Builds a failure response.
     */
    private OrchestratorResponse buildFailureResponse(
            OrchestratorRequest request,
            String executionId,
            long processingTime,
            Exception ex) {

        HashMap<String, Object> metadata = new HashMap<>();
        metadata.put("errorType", ex.getClass().getSimpleName());
        metadata.put("errorMessage", ex.getMessage());

        return OrchestratorResponse.builder()
                .status("FAILED")
                .message(ex.getMessage())
                .executionId(executionId)
                .workflowStatus("FAILED")
                .currentStage("FAILED")
                .projectName(request.getProjectName())
                .moduleName(request.getModuleName())
                .featureId(request.getFeatureId())
                .domain(request.getDomain())
                .requirement(request.getRequirement())
                .processingTimeMs(processingTime)
                .metadata(metadata)
                .timestamp(LocalDateTime.now())
                .build();
    }
}