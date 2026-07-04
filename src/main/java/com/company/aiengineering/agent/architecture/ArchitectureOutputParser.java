package com.company.aiengineering.agent.architecture;

import com.company.aiengineering.exception.AgentExecutionException;
import com.company.aiengineering.model.agent.architecture.ArchitectureDesignResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Parses and validates the LLM response produced by the
 * Architecture Agent.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ArchitectureOutputParser {

    private final ObjectMapper objectMapper;

    /**
     * Parse the raw LLM response.
     *
     * @param llmResponse Raw response from LLM
     * @return Parsed ArchitectureDesignResult
     */
    public ArchitectureDesignResult parse(String llmResponse) {

        try {

            String json = extractJson(llmResponse);

            ArchitectureDesignResult result =
                    objectMapper.readValue(json, ArchitectureDesignResult.class);

            validate(result);

            deriveFields(result);

            return result;

        } catch (Exception ex) {

            log.error("Failed to parse Architecture Agent response.", ex);

            throw new AgentExecutionException(
                    "Unable to parse Architecture Agent response.",
                    ex
            );
        }
    }

    /**
     * Extract JSON from markdown response.
     */
    private String extractJson(String response) {

        if (response == null || response.isBlank()) {
            throw new IllegalArgumentException("Architecture Agent response is empty.");
        }

        String json = response.trim();

        if (json.startsWith("```json")) {
            json = json.substring(7);
        }

        if (json.startsWith("```")) {
            json = json.substring(3);
        }

        if (json.endsWith("```")) {
            json = json.substring(0, json.length() - 3);
        }

        return json.trim();
    }

    /**
     * Validate mandatory architecture fields.
     */
    private void validate(ArchitectureDesignResult result) {

        require(result.getSummary(), "summary");
        require(result.getBusinessGoal(), "businessGoal");
        require(result.getArchitectureStyle(), "architectureStyle");
        require(result.getArchitectureDecision(), "architectureDecision");
        require(result.getImplementationScope(), "implementationScope");
        require(result.getComplexity(), "complexity");

        validateNotEmpty(result.getModules(), "modules");
        validateNotEmpty(result.getServices(), "services");
        validateNotEmpty(result.getComponents(), "components");
        validateNotEmpty(result.getApiDesign(), "apiDesign");
        validateNotEmpty(result.getImplementationPlan(), "implementationPlan");
        validateNotEmpty(result.getImplementationRecommendations(), "implementationRecommendations");

        if (Boolean.TRUE.equals(result.getReadyForCodeGeneration())) {

            validateNotEmpty(result.getTechnologyStack(), "technologyStack");
            validateNotEmpty(result.getPackageStructure(), "packageStructure");
        }
    }

    /**
     * Derive fields that should not depend on the LLM.
     */
    private void deriveFields(ArchitectureDesignResult result) {

        if (result.getReadyForCodeGeneration() == null) {

            boolean ready =
                    hasContent(result.getModules())
                            && hasContent(result.getServices())
                            && hasContent(result.getApiDesign())
                            && hasContent(result.getImplementationPlan());

            result.setReadyForCodeGeneration(ready);
        }

        if (result.getConfidenceScore() == null) {
            result.setConfidenceScore(0.85);
        }

        if (result.getEstimatedImpact() == null) {
            result.setEstimatedImpact("MEDIUM");
        }

        if (result.getEstimatedEffort() == null) {
            result.setEstimatedEffort("MEDIUM");
        }
    }

    /**
     * Validate mandatory object.
     */
    private void require(Object value, String field) {

        if (value == null) {
            throw new IllegalArgumentException(field + " is mandatory.");
        }

        if (value instanceof String str && str.isBlank()) {
            throw new IllegalArgumentException(field + " is mandatory.");
        }
    }

    /**
     * Validate mandatory collection.
     */
    private void validateNotEmpty(List<?> list, String field) {

        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
    }

    /**
     * Checks whether a collection has content.
     */
    private boolean hasContent(List<?> list) {
        return list != null && !list.isEmpty();
    }
}