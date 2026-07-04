package com.company.aiengineering.model.agent.code;

import com.company.aiengineering.model.SearchResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Response returned by the Code Generation Agent.
 *
 * Wraps the generated implementation along with execution metadata,
 * retrieved RAG context, and processing information.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CodeGenerationAgentResponse {

    /**
     * Overall execution status.
     * Examples:
     * SUCCESS
     * PARTIAL_SUCCESS
     * FAILED
     */
    private String status;

    /**
     * Response message.
     */
    private String message;

    /**
     * Original project name.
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
     * Original business requirement.
     */
    private String requirement;

    /**
     * Requirement analysis consumed by this agent.
     */
    private String requestType;

    /**
     * Code generation result.
     */
    private CodeGenerationResult generationResult;

    /**
     * Retrieved RAG context (optional).
     */
    private List<SearchResult> retrievedContext;

    /**
     * Number of retrieved RAG chunks.
     */
    private Integer retrievedChunks;

    /**
     * LLM model used.
     */
    private String model;

    /**
     * Processing time in milliseconds.
     */
    private Long processingTimeMs;

    /**
     * Agent execution identifier.
     */
    private String executionId;

    /**
     * Agent name.
     */
    @Builder.Default
    private String agentName = "CodeGenerationAgent";

    /**
     * Prompt version used.
     */
    @Builder.Default
    private String promptVersion = "v1";

    /**
     * Number of generated files.
     */
    private Integer generatedFileCount;

    /**
     * Number of generated source files.
     */
    private Integer sourceFileCount;

    /**
     * Number of generated test files.
     */
    private Integer testFileCount;

    /**
     * Indicates whether code generation completed successfully.
     */
    @Builder.Default
    private Boolean generationSuccessful = true;

    /**
     * Indicates whether the generated project is build-ready.
     */
    @Builder.Default
    private Boolean buildReady = false;

    /**
     * Indicates whether unit tests were generated.
     */
    @Builder.Default
    private Boolean unitTestsGenerated = false;

    /**
     * Indicates whether integration tests were generated.
     */
    @Builder.Default
    private Boolean integrationTestsGenerated = false;

    /**
     * Indicates whether documentation was generated.
     */
    @Builder.Default
    private Boolean documentationGenerated = false;

    /**
     * Overall confidence score.
     */
    private Double confidenceScore;

    /**
     * Execution warnings.
     */
    private List<String> warnings;

    /**
     * Execution recommendations.
     */
    private List<String> recommendations;

    /**
     * Additional execution metadata.
     */
    private Map<String, Object> metadata;

    /**
     * Execution timestamp.
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}