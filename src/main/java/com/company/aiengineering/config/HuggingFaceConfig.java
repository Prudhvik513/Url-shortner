package com.company.aiengineering.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class HuggingFaceConfig {

    @Value("${huggingface.api-key:}")
    private String apiKey;

    @Bean(name = "huggingFaceWebClient")
    public WebClient huggingFaceWebClient() {

        WebClient.Builder builder = WebClient.builder()
                .baseUrl("https://api-inference.huggingface.co");

        if (!apiKey.isBlank()) {
            builder.defaultHeader("Authorization", "Bearer " + apiKey);
        }

        return builder.build();
    }
}