package com.company.aiengineering.agent.requirement;

import com.company.aiengineering.model.agent.requirement.RequirementAgentRequest;
import com.company.aiengineering.model.agent.requirement.RequirementAgentResponse;
import com.company.aiengineering.model.agent.requirement.RequirementAnalysisResult;
import com.company.aiengineering.dto.RetrievalRequest;
import com.company.aiengineering.dto.RetrievalResponse;
import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.service.RetrievalService;
import com.company.aiengineering.service.prompt.PromptLoader;
import com.company.aiengineering.agent.requirement.RequirementPromptBuilder;
import com.company.aiengineering.agent.requirement.RequirementOutputParser;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class RequirementAnalysisAgentImpl implements RequirementAnalysisAgent {

    private final RetrievalService retrievalService;
    private final PromptLoader promptLoader;
    private final RequirementPromptBuilder promptBuilder;
    private final RequirementOutputParser outputParser;
    private final ChatClient chatClient;

    @Override
    public RequirementAgentResponse execute(RequirementAgentRequest request) {

        long start = System.currentTimeMillis();

        log.info("Executing Requirement Analysis Agent.");

        // --------------------------------------------------------------------
        // Step 1 : Retrieve Context
        // --------------------------------------------------------------------

        RetrievalRequest retrievalRequest = RetrievalRequest.builder()
                .query(request.getRequirement())
                .topK(request.getTopK())
                .hybridSearch(request.getHybridSearch())
                .includeContent(true)
                .build();

        RetrievalResponse retrievalResponse =
                retrievalService.retrieve(retrievalRequest);

        List<SearchResult> searchResults =
                retrievalResponse.getResults() == null
                        ? Collections.emptyList()
                        : retrievalResponse.getResults();

        // --------------------------------------------------------------------
        // Step 2 : Load Prompt Templates
        // --------------------------------------------------------------------

        String systemPrompt =
                promptLoader.loadPrompt("prompts/system.md");

        String requirementPrompt =
                promptLoader.loadPrompt("prompts/requirement-analysis.md");

        // --------------------------------------------------------------------
        // Step 3 : Build Final Prompt
        // --------------------------------------------------------------------

        String prompt = promptBuilder.buildPrompt(
                systemPrompt,
                requirementPrompt,
                request,
                searchResults
        );

        // --------------------------------------------------------------------
        // Step 4 : Invoke LLM
        // --------------------------------------------------------------------

        String llmResponse = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        log.debug("LLM Response : {}", llmResponse);

        // --------------------------------------------------------------------
        // Step 5 : Parse JSON
        // --------------------------------------------------------------------

        RequirementAnalysisResult result =
                outputParser.parse(llmResponse);

        // --------------------------------------------------------------------
        // Step 6 : Build Response
        // --------------------------------------------------------------------

        long executionTime = System.currentTimeMillis() - start;

        RequirementAgentResponse response = RequirementAgentResponse.builder()
                .status("SUCCESS")
                .message("Requirement analysis completed successfully.")
                .requirement(request.getRequirement())
                .analysisResult(result)
                .retrievedContext(searchResults)
                .retrievedChunks(searchResults.size())
                .clarificationRequired(result.getClarificationRequired())
                .readyForArchitecture(result.getReadyForArchitecture())
                .clarificationQuestions(result.getClarificationQuestions())
                .processingTimeMs(executionTime)
                .executionId(UUID.randomUUID().toString())
                .model(request.getModel())
                .build();

        return response;
    }
}