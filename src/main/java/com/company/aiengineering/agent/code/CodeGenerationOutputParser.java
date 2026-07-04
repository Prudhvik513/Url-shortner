package com.company.aiengineering.agent.code;

import com.company.aiengineering.model.agent.code.CodeGenerationResult;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Parses the LLM response produced by the Code Generation Agent.
 *
 * <p>Responsibilities:
 * <ul>
 *     <li>Extract JSON from markdown responses.</li>
 *     <li>Deserialize JSON into {@link CodeGenerationResult}.</li>
 *     <li>Perform basic validation.</li>
 * </ul>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CodeGenerationOutputParser {

    private final ObjectMapper objectMapper;

    /**
     * Parses the LLM response.
     *
     * @param llmResponse Raw response from the LLM
     * @return Parsed {@link CodeGenerationResult}
     */
    public CodeGenerationResult parse(String llmResponse) {

        if (llmResponse == null || llmResponse.isBlank()) {
            throw new IllegalArgumentException("LLM response is empty.");
        }

        String json = extractJson(llmResponse);

        try {

            ObjectMapper mapper = objectMapper.copy();
            mapper.configure(
                    DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
                    false);

            CodeGenerationResult result =
                    mapper.readValue(json, CodeGenerationResult.class);

            validate(result);

            return result;

        } catch (JsonProcessingException ex) {

            log.error("Failed to parse Code Generation response.", ex);

            throw new IllegalStateException(
                    "Unable to parse Code Generation Agent response.",
                    ex);
        }
    }

    /**
     * Performs basic validation.
     */
    private void validate(CodeGenerationResult result) {

        if (result == null) {
            throw new IllegalArgumentException(
                    "Parsed result is null.");
        }

        if (result.getProjectStructure() == null) {
            log.warn("Project structure is missing.");
        }

        if (result.getGeneratedFiles() == null
                || result.getGeneratedFiles().isEmpty()) {

            throw new IllegalArgumentException(
                    "No generated files were returned by the LLM.");
        }

        if (Boolean.TRUE.equals(result.getBuildReady())
                && result.getBuildCommand() == null) {

            log.warn("Project marked as build-ready but build command is missing.");
        }
    }

    /**
     * Extracts JSON from markdown/code block responses.
     */
    private String extractJson(String response) {

        String content = response.trim();

        if (content.startsWith("```json")) {

            content = content.substring(7);

            if (content.endsWith("```")) {
                content = content.substring(0, content.length() - 3);
            }

            return content.trim();
        }

        if (content.startsWith("```")) {

            content = content.substring(3);

            if (content.endsWith("```")) {
                content = content.substring(0, content.length() - 3);
            }

            return content.trim();
        }

        int start = content.indexOf('{');
        int end = content.lastIndexOf('}');

        if (start >= 0 && end > start) {
            return content.substring(start, end + 1);
        }

        return content;
    }
}