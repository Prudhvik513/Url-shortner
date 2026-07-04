package com.company.aiengineering.model.agent.code;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Structured output produced by the Code Generation Agent.
 *
 * This model represents the complete implementation generated from
 * the Requirement Analysis and Architecture Design outputs. It contains
 * the generated project structure, source files, test files, generation
 * statistics, and additional metadata required by downstream components
 * such as the Orchestrator or File Writer.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CodeGenerationResult {

    /**
     * Generated project structure.
     */
    private GeneratedProjectStructure projectStructure;

    /**
     * Complete list of generated files.
     */
    private List<GeneratedFile> generatedFiles;

    /**
     * Summary statistics for the generated project.
     */
    private GenerationStatistics statistics;

    /**
     * Build tool selected.
     * Example:
     * Maven
     * Gradle
     */
    private String buildTool;

    /**
     * Target programming language.
     * Example:
     * Java
     */
    private String language;

    /**
     * Target framework.
     * Example:
     * Spring Boot 3
     */
    private String framework;

    /**
     * Java version.
     * Example:
     * Java 21
     */
    private String javaVersion;

    /**
     * Generated package names.
     */
    private List<String> generatedPackages;

    /**
     * Generated modules.
     */
    private List<String> generatedModules;

    /**
     * Generated REST API endpoints.
     */
    private List<String> generatedApis;

    /**
     * Generated database entities/tables.
     */
    private List<String> generatedDatabaseObjects;

    /**
     * Generated test suites.
     */
    private List<String> generatedTestSuites;

    /**
     * Generated documentation artifacts.
     */
    private List<String> generatedDocuments;

    /**
     * Build command.
     */
    private String buildCommand;

    /**
     * Run command.
     */
    private String runCommand;

    /**
     * Test command.
     */
    private String testCommand;

    /**
     * Indicates whether the generated project is ready to build.
     */
    @Builder.Default
    private Boolean buildReady = true;

    /**
     * Indicates whether the generated project is ready for deployment.
     */
    @Builder.Default
    private Boolean deploymentReady = false;

    /**
     * Indicates whether unit tests were generated.
     */
    @Builder.Default
    private Boolean unitTestsGenerated = true;

    /**
     * Indicates whether integration tests were generated.
     */
    @Builder.Default
    private Boolean integrationTestsGenerated = true;

    /**
     * Indicates whether API documentation was generated.
     */
    @Builder.Default
    private Boolean documentationGenerated = true;

    /**
     * Overall implementation complexity.
     * LOW | MEDIUM | HIGH
     */
    private String complexity;

    /**
     * Estimated implementation effort.
     * SMALL | MEDIUM | LARGE
     */
    private String estimatedEffort;

    /**
     * Warnings generated during code generation.
     */
    private List<String> warnings;

    /**
     * Recommendations for developers.
     */
    private List<String> recommendations;

    /**
     * Remaining manual implementation tasks.
     */
    private List<String> pendingTasks;

    /**
     * Overall confidence score.
     * Range: 0.0 - 1.0
     */
    private Double confidenceScore;

    /**
     * Additional remarks from the Code Generation Agent.
     */
    private String remarks;

    /**
     * Additional metadata.
     */
    private Map<String, Object> metadata;
}