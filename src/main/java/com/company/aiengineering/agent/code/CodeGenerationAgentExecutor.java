package com.company.aiengineering.agent.code;

import com.company.aiengineering.model.agent.code.CodeGenerationAgentRequest;
import com.company.aiengineering.model.agent.code.CodeGenerationResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Executes the Code Generation Agent.
 *
 * Responsibilities:
 * <ul>
 *     <li>Load prompt templates.</li>
 *     <li>Build the final prompt.</li>
 *     <li>Invoke the LLM.</li>
 *     <li>Parse the response.</li>
 * </ul>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CodeGenerationAgentExecutor {

    private final ChatClient chatClient;
    private final CodeGenerationPromptBuilder promptBuilder;
    private final CodeGenerationOutputParser outputParser;

    @Value("classpath:prompts/system.md")
    private Resource systemPromptResource;

    @Value("classpath:prompts/code-generation.md")
    private Resource codeGenerationPromptResource;

    /**
     * Executes the Code Generation Agent.
     *
     * @param request code generation request
     * @return generated result
     */
    public CodeGenerationResult execute(CodeGenerationAgentRequest request) {

        log.info("Starting Code Generation Agent for project: {}",
                request.getProjectName());

        try {

            String systemPrompt = loadPrompt(systemPromptResource);
            String promptTemplate = loadPrompt(codeGenerationPromptResource);

            String finalPrompt = promptBuilder.buildPrompt(
                    systemPrompt,
                    promptTemplate,
                    request);

            log.debug("Invoking LLM for Code Generation Agent.");

            String response = chatClient.prompt()
                    .user(finalPrompt)
                    .call()
                    .content();

            log.debug("Received response from LLM.");

            CodeGenerationResult result =
                    outputParser.parse(response);

            log.info("Successfully generated {} files.",
                    result.getGeneratedFiles() != null
                            ? result.getGeneratedFiles().size()
                            : 0);

            return result;

        } catch (Exception ex) {

            log.error("Code Generation Agent execution failed.", ex);

            throw new RuntimeException(
                    "Failed to execute Code Generation Agent.",
                    ex);
        }
    }

    /**
     * Loads a prompt file from the classpath.
     *
     * @param resource prompt resource
     * @return prompt content
     */
    private String loadPrompt(Resource resource) {

        try {

            return new String(
                    resource.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8);

        } catch (IOException ex) {

            throw new IllegalStateException(
                    "Unable to load prompt: " + resource.getFilename(),
                    ex);
        }
    }
}