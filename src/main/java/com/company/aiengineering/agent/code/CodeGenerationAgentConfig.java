package com.company.aiengineering.agent.code;

import com.company.aiengineering.agent.code.CodeGenerationOutputParser;
import com.company.aiengineering.agent.code.CodeGenerationPromptBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring configuration for the Code Generation Agent.
 *
 * Registers all supporting beans required by the agent:
 * <ul>
 *     <li>ChatClient</li>
 *     <li>Prompt Builder</li>
 *     <li>Output Parser</li>
 * </ul>
 */
@Slf4j
@Configuration
public class CodeGenerationAgentConfig {

    /**
     * Creates the ChatClient used by the Code Generation Agent.
     *
     * @param chatModel OpenAI chat model
     * @return ChatClient
     */
    @Bean
    public ChatClient codeGenerationChatClient(OpenAiChatModel chatModel) {

        log.info("Initializing Code Generation ChatClient.");

        return ChatClient.builder(chatModel).build();
    }

    /**
     * Prompt builder bean.
     *
     * @return CodeGenerationPromptBuilder
     */
    @Bean
    public CodeGenerationPromptBuilder codeGenerationPromptBuilder() {

        log.info("Initializing CodeGenerationPromptBuilder.");

        return new CodeGenerationPromptBuilder();
    }

    /**
     * Output parser bean.
     *
     * @param objectMapper Jackson ObjectMapper
     * @return CodeGenerationOutputParser
     */
    @Bean
    public CodeGenerationOutputParser codeGenerationOutputParser(
            ObjectMapper objectMapper) {

        log.info("Initializing CodeGenerationOutputParser.");

        return new CodeGenerationOutputParser(objectMapper);
    }
}