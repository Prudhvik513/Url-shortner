package com.company.aiengineering.orchestrator;

import com.company.aiengineering.agent.architecture.ArchitectureAgent;
import com.company.aiengineering.agent.code.CodeGenerationAgent;
import com.company.aiengineering.agent.requirement.RequirementAnalysisAgent;
import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.model.agent.architecture.ArchitectureAgentRequest;
import com.company.aiengineering.model.agent.architecture.ArchitectureAgentResponse;
import com.company.aiengineering.model.agent.code.CodeGenerationAgentRequest;
import com.company.aiengineering.model.agent.code.CodeGenerationAgentResponse;
import com.company.aiengineering.model.agent.requirement.RequirementAgentRequest;
import com.company.aiengineering.model.agent.requirement.RequirementAgentResponse;
import com.company.aiengineering.model.orchestrator.OrchestratorRequest;
import com.company.aiengineering.model.orchestrator.OrchestratorResponse;
import com.company.aiengineering.model.orchestrator.WorkflowContext;
import com.company.aiengineering.model.orchestrator.WorkflowStage;
import com.company.aiengineering.model.orchestrator.WorkflowStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Executes the end-to-end AI Engineering workflow.
 *
 * Workflow:
 *
 * 1. Retrieve RAG Context
 * 2. Requirement Analysis
 * 3. Clarification Check
 * 4. Architecture Design
 * 5. Code Generation
 * 6. Aggregate Response
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrchestratorExecutor {

    private final RequirementAnalysisAgent requirementAgent;
    private final ArchitectureAgent architectureAgent;
    private final CodeGenerationAgent codeGenerationAgent;

    // Replace with your actual RAG service implementation
    // private final RagService ragService;

    public OrchestratorResponse execute(
            OrchestratorRequest request,
            String executionId) {

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        WorkflowContext context = initializeContext(request, executionId);

        try {

            //-------------------------------------------------------
            // Stage 1 : Retrieve RAG Context
            //-------------------------------------------------------

            context.setCurrentStage(
                    WorkflowStage.RAG_RETRIEVAL.name());

            log.info("Retrieving project context...");

            List<SearchResult> ragContext = retrieveContext(request);

            context.setRetrievedContext(ragContext);

            //-------------------------------------------------------
            // Stage 2 : Requirement Analysis
            //-------------------------------------------------------

            context.setCurrentStage(
                    WorkflowStage.REQUIREMENT_ANALYSIS.name());

            RequirementAgentRequest requirementRequest =
                    buildRequirementRequest(request, ragContext);

            RequirementAgentResponse requirementResponse =
                    requirementAgent.execute(requirementRequest);

            context.setRequirementAnalysis(
                    requirementResponse.getAnalysisResult());

            //-------------------------------------------------------
            // Clarification Required?
            //-------------------------------------------------------

            if (Boolean.TRUE.equals(
                    requirementResponse.getAnalysisResult()
                            .getClarificationRequired())) {

                log.info("Workflow paused for clarification.");

                stopWatch.stop();

                return OrchestratorResponse.builder()
                        .status("NEEDS_CLARIFICATION")
                        .message("Business clarification required.")
                        .executionId(executionId)
                        .workflowStatus(
                                WorkflowStatus.WAITING_FOR_USER.name())
                        .currentStage(
                                WorkflowStage.WAITING_FOR_CLARIFICATION.name())
                        .projectName(request.getProjectName())
                        .moduleName(request.getModuleName())
                        .featureId(request.getFeatureId())
                        .domain(request.getDomain())
                        .requirement(request.getRequirement())
                        .clarificationRequired(true)
                        .requirementResponse(requirementResponse)
                        .retrievedContext(ragContext)
                        .retrievedChunks(ragContext.size())
                        .processingTimeMs(stopWatch.getTotalTimeMillis())
                        .timestamp(LocalDateTime.now())
                        .build();
            }

            //-------------------------------------------------------
            // Stage 3 : Architecture
            //-------------------------------------------------------

            context.setCurrentStage(
                    WorkflowStage.ARCHITECTURE_DESIGN.name());

            ArchitectureAgentRequest architectureRequest =
                    buildArchitectureRequest(
                            request,
                            requirementResponse,
                            ragContext);

            ArchitectureAgentResponse architectureResponse =
                    architectureAgent.execute(
                            architectureRequest);

            context.setArchitectureDesign(
                    architectureResponse.getArchitectureResult());

            //-------------------------------------------------------
            // Stage 4 : Code Generation
            //-------------------------------------------------------

            context.setCurrentStage(
                    WorkflowStage.CODE_GENERATION.name());

            CodeGenerationAgentRequest codeRequest =
                    buildCodeGenerationRequest(
                            request,
                            requirementResponse,
                            architectureResponse,
                            ragContext);

            CodeGenerationAgentResponse codeResponse =
                    codeGenerationAgent.generateCode(codeRequest);

            context.setCodeGeneration(
                    codeResponse.getGenerationResult());

            //-------------------------------------------------------
            // Completed
            //-------------------------------------------------------

            stopWatch.stop();

            context.setCompleted(true);

            context.setCurrentStage(
                    WorkflowStage.COMPLETED.name());

            context.setWorkflowStatus(
                    WorkflowStatus.COMPLETED.name());

            context.setCompletedAt(LocalDateTime.now());

            context.setProcessingTimeMs(
                    stopWatch.getTotalTimeMillis());

            return OrchestratorResponse.builder()
                    .status("SUCCESS")
                    .message("Workflow completed successfully.")
                    .executionId(executionId)
                    .workflowStatus(
                            WorkflowStatus.COMPLETED.name())
                    .currentStage(
                            WorkflowStage.COMPLETED.name())
                    .projectName(request.getProjectName())
                    .moduleName(request.getModuleName())
                    .featureId(request.getFeatureId())
                    .domain(request.getDomain())
                    .requirement(request.getRequirement())
                    .requestType(
                            requirementResponse.getAnalysisResult()
                                    .getRequestType())
                    .clarificationRequired(false)
                    .requirementResponse(requirementResponse)
                    .architectureResponse(architectureResponse)
                    .codeGenerationResponse(codeResponse)
                    .retrievedContext(ragContext)
                    .retrievedChunks(ragContext.size())
                    .workflowContext(context)
                    .confidenceScore(
                            codeResponse.getConfidenceScore())
                    .processingTimeMs(
                            stopWatch.getTotalTimeMillis())
                    .timestamp(LocalDateTime.now())
                    .build();

        } catch (Exception ex) {

            log.error("Workflow execution failed.", ex);

            if (stopWatch.isRunning()) {
                stopWatch.stop();
            }

            context.setFailed(true);

            return OrchestratorResponse.builder()
                    .status("FAILED")
                    .message(ex.getMessage())
                    .executionId(executionId)
                    .workflowStatus(
                            WorkflowStatus.FAILED.name())
                    .currentStage(
                            WorkflowStage.FAILED.name())
                    .projectName(request.getProjectName())
                    .moduleName(request.getModuleName())
                    .featureId(request.getFeatureId())
                    .domain(request.getDomain())
                    .requirement(request.getRequirement())
                    .processingTimeMs(
                            stopWatch.getTotalTimeMillis())
                    .timestamp(LocalDateTime.now())
                    .build();
        }
    }

    // ------------------------------------------------------------------------
    // Helper Methods
    // ------------------------------------------------------------------------

    private WorkflowContext initializeContext(
            OrchestratorRequest request,
            String executionId) {

        return WorkflowContext.builder()
                .executionId(executionId)
                .projectName(request.getProjectName())
                .moduleName(request.getModuleName())
                .featureId(request.getFeatureId())
                .domain(request.getDomain())
                .requirement(request.getRequirement())
                .currentStage(WorkflowStage.INITIALIZED.name())
                .workflowStatus(WorkflowStatus.NOT_STARTED.name())
                .startedAt(LocalDateTime.now())
                .build();
    }

    /**
     * Replace this implementation with your RAG service.
     */
    private List<SearchResult> retrieveContext(
            OrchestratorRequest request) {

        if (request.getAdditionalContext() != null) {
            return request.getAdditionalContext();
        }

        return new ArrayList<>();

        // Example:
        // return ragService.retrieve(
        //      request.getRequirement(),
        //      request.getMaxRagDocuments());
    }

    private RequirementAgentRequest buildRequirementRequest(
            OrchestratorRequest request,
            List<SearchResult> ragContext) {

        return RequirementAgentRequest.builder()
                .projectName(request.getProjectName())
                .moduleName(request.getModuleName())
                .featureId(request.getFeatureId())
                .domain(request.getDomain())
                .requirement(request.getRequirement())
                .retrievedContext(ragContext)
                .model(request.getModel())
                .metadata(request.getMetadata())
                .build();
    }

    private ArchitectureAgentRequest buildArchitectureRequest(
            OrchestratorRequest request,
            RequirementAgentResponse requirementResponse,
            List<SearchResult> ragContext) {

        return ArchitectureAgentRequest.builder()
                .projectName(request.getProjectName())
                .moduleName(request.getModuleName())
                .featureId(request.getFeatureId())
                .domain(request.getDomain())
                .requirementAnalysis(
                        requirementResponse.getAnalysisResult())
                .retrievedContext(ragContext)
                .architectureStyle(request.getArchitectureStyle())
                .cloudPlatform(request.getCloudPlatform())
                .constraints(request.getConstraints())
                .securityRequirements(
                        request.getSecurityRequirements())
                .performanceRequirements(
                        request.getPerformanceRequirements())
                .scalabilityRequirements(
                        request.getScalabilityRequirements())
                .model(request.getModel())
                .metadata(request.getMetadata())
                .build();
    }

    private CodeGenerationAgentRequest buildCodeGenerationRequest(
            OrchestratorRequest request,
            RequirementAgentResponse requirementResponse,
            ArchitectureAgentResponse architectureResponse,
            List<SearchResult> ragContext) {

        return CodeGenerationAgentRequest.builder()
                .projectName(request.getProjectName())
                .moduleName(request.getModuleName())
                .featureId(request.getFeatureId())
                .basePackage(request.getBasePackage())
                .requirementAnalysis(
                        requirementResponse.getAnalysisResult())
                .architectureDesign(
                        architectureResponse.getArchitectureResult())
                .retrievedContext(ragContext)
                .language(request.getLanguage())
                .framework(request.getFramework())
                .frameworkVersion(request.getFrameworkVersion())
                .javaVersion(request.getJavaVersion())
                .buildTool(request.getBuildTool())
                .database(request.getDatabase())
                .generateUnitTests(
                        request.getGenerateUnitTests())
                .generateIntegrationTests(
                        request.getGenerateIntegrationTests())
                .generateApiDocumentation(
                        request.getGenerateApiDocumentation())
                .generateDatabaseScripts(
                        request.getGenerateDatabaseScripts())
                .generateDockerFiles(
                        request.getGenerateDockerFiles())
                .generateKubernetesFiles(
                        request.getGenerateKubernetesFiles())
                .model(request.getModel())
                .metadata(request.getMetadata())
                .build();
    }
}