package com.company.aiengineering.dto;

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
 * Request DTO for Requirement Analysis Agent.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequirementAnalysisRequest {

    /**
     * User requirement or feature description.
     */
    @NotBlank(message = "Requirement cannot be empty.")
    private String requirement;

    /**
     * Number of relevant chunks to retrieve from the vector store.
     */
    @Builder.Default
    @Min(value = 1, message = "Top K must be at least 1.")
    @Max(value = 20, message = "Top K cannot exceed 20.")
    private Integer topK = 5;

    /**
     * Enable hybrid retrieval (Vector + Keyword).
     */
    @Builder.Default
    private Boolean hybridSearch = true;

    /**
     * Include retrieved context in the response.
     */
    @Builder.Default
    private Boolean includeContext = false;

    /**
     * Optional module or feature name.
     */
    private String module;

    /**
     * Optional project identifier.
     */
    private String projectName;

    /**
     * Optional user story or feature ID.
     */
    private String featureId;

    /**
     * Additional metadata.
     */
    private Map<String, Object> metadata;

    /**
     * Tags to improve retrieval filtering.
     */
    private List<String> tags;
}