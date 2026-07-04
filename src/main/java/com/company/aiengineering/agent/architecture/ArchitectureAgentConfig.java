package com.company.aiengineering.agent.architecture.config;

import com.company.aiengineering.agent.architecture.ArchitectureOutputParser;
import com.company.aiengineering.agent.architecture.ArchitecturePromptBuilder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.util.FileCopyUtils;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Spring configuration for the Architecture Agent.
 *
 * Responsible for:
 * <ul>
 *     <li>Loading prompt templates</li>
 *     <li>Creating ChatClient</li>
 *     <li>Providing reusable prompt resources</li>
 * </ul>
 */
@Configuration
@RequiredArgsConstructor
@Getter
public class ArchitectureAgentConfig {

    private final ChatClient.Builder chatClientBuilder;

    /**
     * Architecture system prompt.
     */
    @Value("classpath:prompts/system.md")
    private Resource systemPromptResource;

    /**
     * Architecture prompt template.
     */
    @Value("classpath:prompts/architecture-design.md")
    private Resource architecturePromptResource;

    /**
     * Creates the ChatClient used by the Architecture Agent.
     */
    @Bean
    public ChatClient architectureChatClient() {
        return chatClientBuilder.build();
    }

    /**
     * Loads the system prompt.
     */
    @Bean(name = "architectureSystemPrompt")
    public String architectureSystemPrompt() throws IOException {
        return readResource(systemPromptResource);
    }

    /**
     * Loads the architecture prompt template.
     */
    @Bean(name = "architecturePromptTemplate")
    public String architecturePromptTemplate() throws IOException {
        return readResource(architecturePromptResource);
    }

    /**
     * Creates the prompt builder bean.
     */
    @Bean
    public ArchitecturePromptBuilder architecturePromptBuilder() {
        return new ArchitecturePromptBuilder();
    }

    /**
     * Creates the output parser bean.
     */
    @Bean
    public ArchitectureOutputParser architectureOutputParser(
            com.fasterxml.jackson.databind.ObjectMapper objectMapper) {

        return new ArchitectureOutputParser(objectMapper);
    }

    /**
     * Reads a classpath resource into a String.
     */
    private String readResource(Resource resource) throws IOException {

        try (InputStreamReader reader =
                     new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8)) {

            return FileCopyUtils.copyToString(reader);
        }
    }
}