package com.company.aiengineering.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ChromaConfig {

    @Value("${spring.ai.vectorstore.chroma.client.host}")
    private String host;

    @Value("${spring.ai.vectorstore.chroma.client.port}")
    private int port;

    @Bean(name = "chromaWebClient")
    public WebClient chromaWebClient() {

        return WebClient.builder()
                .baseUrl("http://" + host + ":" + port + "/api/v1")
                .build();
    }
}