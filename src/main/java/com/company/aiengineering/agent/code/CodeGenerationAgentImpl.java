package com.company.aiengineering.agent.code;

import com.company.aiengineering.model.agent.code.CodeGenerationAgentRequest;
import com.company.aiengineering.model.agent.code.CodeGenerationAgentResponse;
import com.company.aiengineering.model.agent.code.CodeGenerationResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StopWatch;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.UUID;

/**
 * Default implementation of the Code Generation Agent.
 *
 * Responsibilities:
 * <ul>
 *     <li>Validate incoming requests.</li>
 *     <li>Invoke the CodeGenerationAgentExecutor.</li>
 *     <li>Build the response object.</li>
 *     <li>Handle execution errors.</li>
 * </ul>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CodeGenerationAgentImpl implements CodeGenerationAgent {

    private final CodeGenerationAgentExecutor executor;

    @Override
    public CodeGenerationAgentResponse generateCode(
            CodeGenerationAgentRequest request) {

        validate(request);

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        String executionId = UUID.randomUUID().toString();

        try {

            log.info("Starting Code Generation Agent. ExecutionId={}", executionId);

            CodeGenerationResult result = executor.execute(request);

            stopWatch.stop();

            return buildSuccessResponse(
                    request,
                    result,
                    executionId,
                    stopWatch.getTotalTimeMillis());

        } catch (Exception ex) {

            if (stopWatch.isRunning()) {
                stopWatch.stop();
            }

            log.error("Code Generation Agent failed. ExecutionId={}",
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
     * Validates the incoming request.
     */
    private void validate(CodeGenerationAgentRequest request) {

        if (request == null) {
            throw new IllegalArgumentException(
                    "CodeGenerationAgentRequest cannot be null.");
        }

        if (request.getRequirementAnalysis() == null) {
            throw new IllegalArgumentException(
                    "RequirementAnalysisResult is mandatory.");
        }

        if (request.getArchitectureDesign() == null) {
            throw new IllegalArgumentException(
                    "ArchitectureDesignResult is mandatory.");
        }

        if (!StringUtils.hasText(request.getProjectName())) {
            throw new IllegalArgumentException(
                    "Project name is mandatory.");
        }

        if (!StringUtils.hasText(request.getBasePackage())) {
            throw new IllegalArgumentException(
                    "Base package is mandatory.");
        }
    }

    /**
     * Builds a successful response.
     */
    private CodeGenerationAgentResponse buildSuccessResponse(
            CodeGenerationAgentRequest request,
            CodeGenerationResult result,
            String executionId,
            long processingTime) {

        int totalFiles = result.getGeneratedFiles() == null
                ? 0
                : result.getGeneratedFiles().size();

        int sourceFiles = result.getGeneratedFiles() == null
                ? 0
                : (int) result.getGeneratedFiles()
                .stream()
                .filter(file -> Boolean.TRUE.equals(file.getProductionFile()))
                .count();

        int testFiles = result.getGeneratedFiles() == null
                ? 0
                : (int) result.getGeneratedFiles()
                .stream()
                .filter(file -> Boolean.TRUE.equals(file.getTestFile()))
                .count();

        return CodeGenerationAgentResponse.builder()
                .status("SUCCESS")
                .message("Code generation completed successfully.")
                .projectName(request.getProjectName())
                .moduleName(request.getModuleName())
                .featureId(request.getFeatureId())
                .requirement(request.getRequirementAnalysis().getSummary())
                .requestType(request.getRequirementAnalysis().getRequestType())
                .generationResult(result)
                .retrievedContext(request.getRetrievedContext())
                .retrievedChunks(request.getRetrievedContext() == null
                        ? 0
                        : request.getRetrievedContext().size())
                .generatedFileCount(totalFiles)
                .sourceFileCount(sourceFiles)
                .testFileCount(testFiles)
                .generationSuccessful(true)
                .buildReady(result.getBuildReady())
                .unitTestsGenerated(result.getUnitTestsGenerated())
                .integrationTestsGenerated(result.getIntegrationTestsGenerated())
                .documentationGenerated(result.getDocumentationGenerated())
                .confidenceScore(result.getConfidenceScore())
                .warnings(result.getWarnings())
                .recommendations(result.getRecommendations())
                .processingTimeMs(processingTime)
                .executionId(executionId)
                .model(request.getModel())
                .metadata(result.getMetadata() == null
                        ? new HashMap<>()
                        : result.getMetadata())
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Builds a failure response.
     */
    private CodeGenerationAgentResponse buildFailureResponse(
            CodeGenerationAgentRequest request,
            String executionId,
            long processingTime,
            Exception exception) {

        HashMap<String, Object> metadata = new HashMap<>();
        metadata.put("errorType", exception.getClass().getSimpleName());
        metadata.put("errorMessage", exception.getMessage());

        return CodeGenerationAgentResponse.builder()
                .status("FAILED")
                .message(exception.getMessage())
                .projectName(request.getProjectName())
                .moduleName(request.getModuleName())
                .featureId(request.getFeatureId())
                .requirement(request.getRequirementAnalysis() != null
                        ? request.getRequirementAnalysis().getSummary()
                        : null)
                .requestType(request.getRequirementAnalysis() != null
                        ? request.getRequirementAnalysis().getRequestType()
                        : null)
                .generationSuccessful(false)
                .buildReady(false)
                .processingTimeMs(processingTime)
                .executionId(executionId)
                .model(request.getModel())
                .metadata(metadata)
                .timestamp(LocalDateTime.now())
                .build();
    }
}