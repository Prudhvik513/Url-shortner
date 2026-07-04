package com.company.aiengineering.agent.requirement;

import com.company.aiengineering.exception.AgentExecutionException;
import com.company.aiengineering.model.agent.requirement.RequirementAnalysisResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class RequirementOutputParser {

    private final ObjectMapper objectMapper;

    /**
     * Parses the LLM response into RequirementAnalysisResult.
     *
     * @param llmResponse Raw LLM response
     * @return Parsed RequirementAnalysisResult
     */
    public RequirementAnalysisResult parse(String llmResponse) {

        try {

            String json = extractJson(llmResponse);

            RequirementAnalysisResult result =
                    objectMapper.readValue(json, RequirementAnalysisResult.class);

            validate(result);

            deriveFields(result);

            return result;

        } catch (Exception ex) {

            log.error("Failed to parse Requirement Analysis response.", ex);

            throw new AgentExecutionException(
                    "Unable to parse Requirement Analysis response.",
                    ex
            );
        }
    }

    /**
     * Remove markdown formatting if present.
     */
    private String extractJson(String response) {

        if (response == null || response.isBlank()) {
            throw new IllegalArgumentException("LLM response is empty.");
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
     * Validate mandatory fields.
     */
    private void validate(RequirementAnalysisResult result) {

        require(result.getSummary(), "summary");
        require(result.getRequestType(), "requestType");
        require(result.getClassificationReason(), "classificationReason");
        require(result.getClarificationRequired(), "clarificationRequired");
        require(result.getReadinessStatus(), "readinessStatus");
        require(result.getComplexity(), "complexity");

        if (Boolean.TRUE.equals(result.getClarificationRequired())) {

            if (isEmpty(result.getClarificationQuestions())) {
                throw new IllegalArgumentException(
                        "clarificationQuestions must be provided when clarificationRequired is true."
                );
            }

            return;
        }

        validateReadyRequirement(result);
    }

    /**
     * Validation for READY requirements.
     */
    private void validateReadyRequirement(RequirementAnalysisResult result) {

        if (!"READY".equalsIgnoreCase(result.getReadinessStatus())) {
            throw new IllegalArgumentException(
                    "Invalid readinessStatus: " + result.getReadinessStatus()
            );
        }

        if (isEmpty(result.getFunctionalRequirements())) {
            throw new IllegalArgumentException(
                    "functionalRequirements cannot be empty."
            );
        }

        if (isEmpty(result.getAcceptanceCriteria())) {
            throw new IllegalArgumentException(
                    "acceptanceCriteria cannot be empty."
            );
        }
    }

    /**
     * Derive values after parsing.
     */
    private void deriveFields(RequirementAnalysisResult result) {

        boolean ready =
                !Boolean.TRUE.equals(result.getClarificationRequired())
                        && "READY".equalsIgnoreCase(result.getReadinessStatus());

        result.setReadyForArchitecture(ready);

        if (result.getConfidenceScore() == null) {
            result.setConfidenceScore(0.80);
        }

        if (result.getPriority() == null) {
            result.setPriority("MEDIUM");
        }
    }

    /**
     * Required field validation.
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
     * Checks whether a list is null or empty.
     */
    private boolean isEmpty(List<?> list) {
        return list == null || list.isEmpty();
    }
}