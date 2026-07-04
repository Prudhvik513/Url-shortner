package com.company.aiengineering.model.agent.requirement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Structured output produced by the Requirement Analysis Agent.
 * This object is consumed by downstream agents such as the
 * Architecture Agent once the requirement is validated.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequirementAnalysisResult {

    /**
     * Executive summary of the requirement.
     */
    private String summary;

    /**
     * Business objective.
     */
    private String businessGoal;

    /**
     * Type of request.
     * FEATURE | ENHANCEMENT | BUG_FIX | REFACTORING |
     * PERFORMANCE_IMPROVEMENT | SECURITY_ENHANCEMENT |
     * CONFIGURATION_CHANGE | TECHNICAL_DEBT | UNKNOWN
     */
    private String requestType;

    /**
     * Change category.
     */
    private String changeCategory;

    /**
     * Reason for classifying the request.
     */
    private String classificationReason;

    /**
     * Indicates whether clarification is required before
     * proceeding to architecture generation.
     */
    private Boolean clarificationRequired;

    /**
     * Overall readiness status.
     * READY | NEEDS_CLARIFICATION
     */
    private String readinessStatus;

    /**
     * Indicates whether the Architecture Agent
     * can be invoked.
     */
    private Boolean readyForArchitecture;

    /**
     * Questions that need answers from the business
     * before implementation.
     */
    private List<String> clarificationQuestions;

    /**
     * Functional requirements.
     */
    private List<String> functionalRequirements;

    /**
     * Non-functional requirements.
     */
    private List<String> nonFunctionalRequirements;

    /**
     * Business rules.
     */
    private List<String> businessRules;

    /**
     * Assumptions made during analysis.
     */
    private List<String> assumptions;

    /**
     * Constraints identified.
     */
    private List<String> constraints;

    /**
     * Suggested application modules involved in implementing
     * the requirement.
     */
    private List<String> suggestedModules;

    /**
     * Existing modules impacted by this change.
     */
    private List<String> impactedModules;

    /**
     * Existing services impacted.
     */
    private List<String> impactedServices;

    /**
     * Existing APIs impacted.
     */
    private List<String> impactedApis;

    /**
     * Existing related features.
     */
    private List<String> relatedFeatures;

    /**
     * Suggested database changes.
     *
     * Examples:
     * - New table
     * - Add column
     * - Modify relationship
     * - No database changes
     */
    private List<String> databaseChanges;

    /**
     * Internal and external dependencies.
     */
    private List<String> dependencies;

    /**
     * Existing reusable components identified
     * from project context.
     */
    private List<String> reusableComponents;

    /**
     * Acceptance criteria.
     */
    private List<String> acceptanceCriteria;

    /**
     * User stories derived from the requirement.
     */
    private List<String> userStories;

    /**
     * Suggested API endpoints for the implementation.
     */
    private List<String> apiEndpoints;

    /**
     * Suggested database entities for the implementation.
     */
    private List<String> databaseEntities;

    /**
     * Overall implementation scope.
     */
    private String implementationScope;

    /**
     * Estimated implementation complexity.
     * LOW | MEDIUM | HIGH
     */
    private String complexity;

    /**
     * Estimated implementation effort.
     * SMALL | MEDIUM | LARGE
     */
    private String estimatedEffort;

    /**
     * Estimated impact on the existing application.
     * LOW | MEDIUM | HIGH
     */
    private String estimatedImpact;

    /**
     * Indicates whether the proposed change
     * is backward compatible.
     */
    private Boolean backwardCompatible;

    /**
     * Implementation risks.
     */
    private List<String> risks;

    /**
     * Recommendations for the Architecture Agent.
     *
     * Examples:
     * - Reuse existing module
     * - Extend existing API
     * - Avoid schema changes
     * - Prefer asynchronous processing
     */
    private List<String> recommendations;

    /**
     * Confidence score of the analysis.
     * Range: 0.0 - 1.0
     */
    private Double confidenceScore;

    /**
     * Suggested implementation priority.
     * LOW | MEDIUM | HIGH | CRITICAL
     */
    private String priority;

    /**
     * Additional observations.
     */
    private String remarks;

    /**
     * Additional metadata.
     */
    private Map<String, Object> metadata;
}