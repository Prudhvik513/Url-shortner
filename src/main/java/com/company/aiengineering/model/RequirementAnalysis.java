package com.company.aiengineering.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequirementAnalysis {

    private String requirement;

    private List<String> functionalRequirements;

    private List<String> nonFunctionalRequirements;

    private List<String> assumptions;

    private List<String> risks;

    private List<String> clarificationQuestions;

    private List<SearchResult> retrievedContext;
}