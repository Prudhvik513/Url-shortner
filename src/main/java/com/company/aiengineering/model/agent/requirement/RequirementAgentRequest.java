package com.company.aiengineering.model.agent.requirement;

import com.company.aiengineering.model.SearchResult;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Request object for Requirement Analysis Agent.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequirementAgentRequest {

    /**
     * Business requirement provided by the user.
     */
    @NotBlank(message = "Requirement cannot be empty.")
    private String requirement;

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
     * Requirement type.
     * Example:
     * Functional
     * Enhancement
     * Bug Fix
     * Technical Story
     */
    @Builder.Default
    private String requirementType = "Functional";

    /**
     * Number of RAG chunks to retrieve.
     */
    @Builder.Default
    @Min(1)
    @Max(20)
    private Integer topK = 5;

    /**
     * Enable Hybrid Retrieval.
     */
    @Builder.Default
    private Boolean hybridSearch = true;

    /**
     * Include retrieved RAG context in response.
     */
    @Builder.Default
    private Boolean includeContext = true;

    /**
     * Enable LLM reasoning.
     */
    @Builder.Default
    private Boolean enableReasoning = true;

    /**
     * Preferred LLM model.
     */
    @Builder.Default
    private String model = "gpt-4.1";

    /**
     * User role initiating the request.
     */
    private String requestedBy;

    /**
     * Optional domain.
     * Example:
     * Banking
     * Insurance
     * Healthcare
     */
    private String domain;

    /**
     * Technology stack.
     */
    private List<String> techStack;

    /**
     * Additional business constraints.
     */
    private List<String> constraints;

    /**
     * Tags used for retrieval filtering.
     */
    private List<String> tags;

    /**
     * Retrieved RAG context from the orchestrator.
     */
    private List<SearchResult> retrievedContext;

    /**
     * Custom metadata.
     */
    private Map<String, Object> metadata;
}