package com.company.aiengineering.model.orchestrator;

import com.company.aiengineering.model.SearchResult;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Request object for the AI Engineering Orchestrator.
 *
 * This is the entry point for the entire AI Engineering workflow.
 * The orchestrator coordinates Requirement Analysis,
 * Architecture Design, and Code Generation agents.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrchestratorRequest {

    /**
     * Project name.
     */
    @NotBlank(message = "Project name is required.")
    private String projectName;

    /**
     * Module or feature name.
     */
    @NotBlank(message = "Module name is required.")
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
     * Raw business requirement provided by the user.
     */
    @NotBlank(message = "Requirement is mandatory.")
    private String requirement;

    /**
     * Existing project name (optional).
     * Useful for enhancements.
     */
    private String existingProject;

    /**
     * Existing application version.
     */
    private String applicationVersion;

    /**
     * Preferred architecture style.
     */
    @Builder.Default
    private String architectureStyle = "Microservices";

    /**
     * Base package for generated source code.
     */
    private String basePackage;

    /**
     * Preferred programming language.
     */
    @Builder.Default
    private String language = "Java";

    /**
     * Preferred framework.
     */
    @Builder.Default
    private String framework = "Spring Boot";

    /**
     * Framework version.
     */
    @Builder.Default
    private String frameworkVersion = "3.5.x";

    /**
     * Java version.
     */
    @Builder.Default
    private String javaVersion = "21";

    /**
     * Build tool.
     */
    @Builder.Default
    private String buildTool = "Maven";

    /**
     * Packaging type.
     */
    @Builder.Default
    private String packaging = "jar";

    /**
     * Database technology.
     */
    private String database;

    /**
     * Cloud platform.
     */
    private String cloudPlatform;

    /**
     * Deployment environment.
     */
    @Builder.Default
    private String deploymentEnvironment = "Kubernetes";

    /**
     * Additional project documentation supplied by the user.
     */
    private List<SearchResult> additionalContext;

    /**
     * Generate source code.
     */
    @Builder.Default
    private Boolean generateSourceCode = true;

    /**
     * Generate unit tests.
     */
    @Builder.Default
    private Boolean generateUnitTests = true;

    /**
     * Generate integration tests.
     */
    @Builder.Default
    private Boolean generateIntegrationTests = true;

    /**
     * Generate API documentation.
     */
    @Builder.Default
    private Boolean generateApiDocumentation = true;

    /**
     * Generate database scripts.
     */
    @Builder.Default
    private Boolean generateDatabaseScripts = true;

    /**
     * Generate Docker artifacts.
     */
    @Builder.Default
    private Boolean generateDockerFiles = false;

    /**
     * Generate Kubernetes manifests.
     */
    @Builder.Default
    private Boolean generateKubernetesFiles = false;

    /**
     * Generate CI/CD pipeline.
     */
    @Builder.Default
    private Boolean generateCiCdFiles = false;

    /**
     * Include JavaDoc comments.
     */
    @Builder.Default
    private Boolean includeJavaDoc = true;

    /**
     * Include inline comments.
     */
    @Builder.Default
    private Boolean includeComments = true;

    /**
     * Preferred coding standards.
     */
    private List<String> codingStandards;

    /**
     * Business constraints.
     */
    private List<String> constraints;

    /**
     * Security requirements.
     */
    private List<String> securityRequirements;

    /**
     * Performance requirements.
     */
    private List<String> performanceRequirements;

    /**
     * Scalability requirements.
     */
    private List<String> scalabilityRequirements;

    /**
     * External integrations.
     */
    private List<String> integrations;

    /**
     * Output directory for generated project.
     */
    private String outputDirectory;

    /**
     * Allow overwriting existing files.
     */
    @Builder.Default
    private Boolean overwriteExisting = false;

    /**
     * Enable Retrieval-Augmented Generation.
     */
    @Builder.Default
    private Boolean enableRag = true;

    /**
     * Maximum RAG documents to retrieve.
     */
    @Builder.Default
    private Integer maxRagDocuments = 10;

    /**
     * LLM model used by the orchestrator.
     */
    @Builder.Default
    private String model = "gpt-4.1";

    /**
     * Workflow execution mode.
     *
     * Examples:
     * FULL
     * REQUIREMENT_ONLY
     * ARCHITECTURE_ONLY
     * CODE_ONLY
     */
    @Builder.Default
    private String executionMode = "FULL";

    /**
     * Additional execution metadata.
     */
    private Map<String, Object> metadata;
}