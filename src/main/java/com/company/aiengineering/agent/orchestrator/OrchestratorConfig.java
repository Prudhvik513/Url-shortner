package com.company.aiengineering.orchestrator.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring configuration for the AI Engineering Orchestrator.
 *
 * <p>The Orchestrator itself does not invoke the LLM directly.
 * Instead, it coordinates the execution of the individual AI agents:
 *
 * <ul>
 *     <li>Requirement Analysis Agent</li>
 *     <li>Architecture Agent</li>
 *     <li>Code Generation Agent</li>
 * </ul>
 *
 * <p>A ChatClient is exposed for future orchestration capabilities,
 * such as workflow planning, agent selection, or intelligent retries.
 */
@Slf4j
@Configuration
public class OrchestratorConfig {

    /**
     * ChatClient used by the Orchestrator.
     *
     * <p>Currently, the orchestrator primarily coordinates downstream
     * agents rather than interacting with the LLM directly. This bean
     * is provided to support future enhancements.
     *
     * @param chatModel configured OpenAI chat model
     * @return ChatClient
     */
    @Bean("orchestratorChatClient")
    public ChatClient orchestratorChatClient(OpenAiChatModel chatModel) {

        log.info("Initializing Orchestrator ChatClient.");

        return ChatClient.builder(chatModel).build();
    }
}