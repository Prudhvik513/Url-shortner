package com.company.aiengineering.agent.architecture;

import com.company.aiengineering.exception.AgentExecutionException;
import com.company.aiengineering.model.agent.architecture.ArchitectureAgentRequest;
import com.company.aiengineering.model.agent.architecture.ArchitectureDesignResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

/**
 * Executes the Architecture Agent.
 *
 * Responsibilities:
 * <ul>
 *     <li>Build the final prompt.</li>
 *     <li>Invoke the LLM.</li>
 *     <li>Parse the response.</li>
 * </ul>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ArchitectureAgentExecutor {

    private final ChatClient architectureChatClient;

    private final ArchitecturePromptBuilder promptBuilder;

    private final ArchitectureOutputParser outputParser;

    /**
     * Loaded from ArchitectureAgentConfig.
     */
    private final String architectureSystemPrompt;

    /**
     * Loaded from ArchitectureAgentConfig.
     */
    private final String architecturePromptTemplate;

    /**
     * Executes the Architecture Agent.
     *
     * @param request architecture request
     * @return parsed architecture design
     */
    public ArchitectureDesignResult execute(ArchitectureAgentRequest request) {

        long start = System.currentTimeMillis();

        try {

            log.info("Executing Architecture Agent for project [{}], module [{}]",
                    request.getProjectName(),
                    request.getModuleName());

            // ------------------------------------------------------------------
            // Build Prompt
            // ------------------------------------------------------------------
            String prompt = promptBuilder.buildPrompt(
                    architectureSystemPrompt,
                    architecturePromptTemplate,
                    request
            );

            log.debug("Architecture prompt successfully built.");

            // ------------------------------------------------------------------
            // Invoke LLM
            // ------------------------------------------------------------------
            String response = architectureChatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();

            if (response == null || response.isBlank()) {
                throw new AgentExecutionException(
                        "Architecture Agent returned an empty response."
                );
            }

            log.debug("Architecture Agent response received.");

            // ------------------------------------------------------------------
            // Parse Output
            // ------------------------------------------------------------------
            ArchitectureDesignResult result =
                    outputParser.parse(response);

            long executionTime = System.currentTimeMillis() - start;

            log.info("Architecture Agent completed successfully in {} ms.",
                    executionTime);

            return result;

        } catch (Exception ex) {

            log.error("Architecture Agent execution failed.", ex);

            if (ex instanceof AgentExecutionException) {
                throw (AgentExecutionException) ex;
            }

            throw new AgentExecutionException(
                    "Failed to execute Architecture Agent.",
                    ex
            );
        }
    }
}