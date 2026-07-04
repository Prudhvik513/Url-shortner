package com.company.aiengineering.agent.requirement;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.model.agent.requirement.RequirementAgentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.StringJoiner;

/**
 * Builds the final prompt for the Requirement Analysis Agent.
 *
 * Responsibilities:
 * <ul>
 *     <li>Merge system prompt with requirement-analysis prompt template.</li>
 *     <li>Inject user requirement.</li>
 *     <li>Inject retrieved RAG context.</li>
 *     <li>Inject project metadata.</li>
 * </ul>
 */
@Slf4j
@Component
public class RequirementPromptBuilder {

    /**
     * Builds the final prompt for the Requirement Analysis Agent.
     *
     * @param systemPrompt System prompt
     * @param template Requirement analysis template
     * @param request Agent request
     * @param searchResults Retrieved RAG context
     * @return Final prompt
     */
    public String buildPrompt(
            String systemPrompt,
            String template,
            RequirementAgentRequest request,
            List<SearchResult> searchResults) {

        String prompt = template
                .replace("{{requirement}}", safe(request.getRequirement()))
                .replace("{{rag_context}}", buildRagContext(searchResults));

        return systemPrompt
                + System.lineSeparator()
                + System.lineSeparator()
                + prompt;
    }

    /**
     * Builds the RAG context section.
     */
    private String buildRagContext(List<SearchResult> searchResults) {

        if (searchResults == null || searchResults.isEmpty()) {
            return "No relevant project documentation was retrieved.";
        }

        StringJoiner joiner = new StringJoiner(
                System.lineSeparator()
                        + "------------------------------------------------------------"
                        + System.lineSeparator());

        int index = 1;

        for (SearchResult result : searchResults) {

            StringBuilder builder = new StringBuilder();

            builder.append("Context ")
                    .append(index++)
                    .append(System.lineSeparator());

            if (result.getDocumentName() != null) {
                builder.append("Document : ")
                        .append(result.getDocumentName())
                        .append(System.lineSeparator());
            }

            if (result.getHeading() != null) {
                builder.append("Heading : ")
                        .append(result.getHeading())
                        .append(System.lineSeparator());
            }

            if (result.getScore() != null) {
                builder.append("Similarity Score : ")
                        .append(result.getScore())
                        .append(System.lineSeparator());
            }

            builder.append(System.lineSeparator());

            if (result.getContent() != null) {
                builder.append(result.getContent());
            }

            joiner.add(builder.toString());
        }

        return joiner.toString();
    }

    /**
     * Converts a list to markdown bullet format.
     */
    private String toBulletList(List<String> values) {

        if (values == null || values.isEmpty()) {
            return "Not Provided";
        }

        StringBuilder builder = new StringBuilder();

        for (String value : values) {
            builder.append("- ")
                    .append(value)
                    .append(System.lineSeparator());
        }

        return builder.toString();
    }

    /**
     * Returns a safe string value.
     */
    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}