package com.company.aiengineering.model.agent.code;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.model.agent.architecture.ArchitectureDesignResult;
import com.company.aiengineering.model.agent.requirement.RequirementAnalysisResult;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Request object for the Code Generation Agent.
 *
 * Consumes the outputs of the Requirement Analysis Agent and the
 * Architecture Agent to generate a complete implementation,
 * including production code, unit tests, integration tests,
 * configuration files, documentation, and build artifacts.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CodeGenerationAgentRequest {

    /**
     * Project name.
     */
    private String projectName;

    /**
     * Module or feature name.
     */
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
     * Requirement Analysis Agent output.
     */
    @NotNull(message = "RequirementAnalysisResult is required.")
    private RequirementAnalysisResult requirementAnalysis;

    /**
     * Architecture Agent output.
     */
    @NotNull(message = "ArchitectureDesignResult is required.")
    private ArchitectureDesignResult architectureDesign;

    /**
     * Retrieved RAG context.
     */
    private List<SearchResult> retrievedContext;

    /**
     * Base package for generated source code.
     * Example:
     * com.company.orders
     */
    private String basePackage;

    /**
     * Target programming language.
     */
    @Builder.Default
    private String language = "Java";

    /**
     * Target framework.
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
     * Maven | Gradle
     */
    @Builder.Default
    private String buildTool = "Maven";

    /**
     * Packaging type.
     * jar | war
     */
    @Builder.Default
    private String packaging = "jar";

    /**
     * Target database.
     */
    private String database;

    /**
     * Generate production source code.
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
     * Generate README documentation.
     */
    @Builder.Default
    private Boolean generateReadme = true;

    /**
     * Generate SQL migration scripts.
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
     * Generate CI/CD pipeline files.
     */
    @Builder.Default
    private Boolean generateCiCdFiles = false;

    /**
     * Generate mock data.
     */
    @Builder.Default
    private Boolean generateMockData = true;

    /**
     * Include comments in generated code.
     */
    @Builder.Default
    private Boolean includeComments = true;

    /**
     * Include JavaDoc.
     */
    @Builder.Default
    private Boolean includeJavaDoc = true;

    /**
     * Generate only selected layers.
     * Example:
     * Controller
     * Service
     * Repository
     */
    private List<String> targetLayers;

    /**
     * Files or folders to exclude.
     */
    private List<String> excludedArtifacts;

    /**
     * Preferred coding conventions.
     */
    private List<String> codingStandards;

    /**
     * Additional implementation constraints.
     */
    private List<String> constraints;

    /**
     * Target output directory.
     */
    private String outputDirectory;

    /**
     * LLM model to use.
     */
    @Builder.Default
    private String model = "gpt-4.1";

    /**
     * Indicates whether existing files may be overwritten.
     */
    @Builder.Default
    private Boolean overwriteExisting = false;

    /**
     * Additional execution metadata.
     */
    private Map<String, Object> metadata;
}