package com.company.aiengineering.service;

import com.company.aiengineering.dto.RetrievalRequest;
import com.company.aiengineering.dto.RetrievalResponse;
import com.company.aiengineering.model.RequirementAnalysis;
import com.company.aiengineering.model.SearchResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Slf4j
@Service
@ConditionalOnProperty(name = "spring.ai.openai.api-key")
@RequiredArgsConstructor
public class RequirementAnalysisService {

    private final RetrievalService retrievalService;
    private final ChatClient chatClient;

    public RequirementAnalysis analyze(String requirement) {

        RetrievalResponse retrievalResponse =
                retrievalService.retrieve(
                        RetrievalRequest.builder()
                                .query(requirement)
                                .build());

        String prompt = loadPrompt()
                .replace("{{requirement}}", requirement)
                .replace("{{context}}",
                        retrievalResponse.getResults()
                                .stream()
                                .map(SearchResult::getContent)
                                .reduce("", (a, b) -> a + "\n\n" + b));

        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return RequirementAnalysis.builder()
                .requirement(requirement)
                .retrievedContext(retrievalResponse.getResults())
                .functionalRequirements(
                        List.of(response))
                .build();
    }

    private String loadPrompt() {

        try {

            return new String(
                    new ClassPathResource(
                            "prompts/requirement-analysis.md")
                            .getInputStream()
                            .readAllBytes(),
                    StandardCharsets.UTF_8);

        } catch (IOException ex) {

            throw new RuntimeException(
                    "Unable to load requirement-analysis prompt.", ex);
        }
    }
}