package com.company.aiengineering.agent.requirement;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for Requirement Analysis Agent.
 */
@Configuration
@Data
public class RequirementAgentConfig {

    @Value("${agent.requirement.name:RequirementAnalysisAgent}")
    private String agentName;

    @Value("${agent.requirement.version:v1}")
    private String version;

    @Value("${agent.requirement.default-top-k:5}")
    private Integer defaultTopK;

    @Value("${agent.requirement.max-top-k:20}")
    private Integer maxTopK;

    @Value("${agent.requirement.enable-rag:true}")
    private Boolean ragEnabled;

    @Value("${agent.requirement.enable-hybrid-search:true}")
    private Boolean hybridSearchEnabled;

    @Value("${agent.requirement.include-context:true}")
    private Boolean includeContext;

    @Value("${agent.requirement.temperature:0.2}")
    private Double temperature;

    @Value("${agent.requirement.max-output-tokens:4096}")
    private Integer maxOutputTokens;

    /**
     * Shared ObjectMapper.
     */
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper()
                .findAndRegisterModules()
                .configure(
                        DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
                        false
                );
    }

    /**
     * ChatClient used by Requirement Analysis Agent.
     */
    @Bean
    public ChatClient requirementChatClient(ChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }
}