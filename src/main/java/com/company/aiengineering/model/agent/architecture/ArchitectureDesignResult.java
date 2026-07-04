package com.company.aiengineering.model.agent.architecture;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Structured output produced by the Architecture Agent.
 *
 * This model represents the complete solution design that will be
 * consumed by the Coding Agent for implementation.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArchitectureDesignResult {

    /**
     * High-level summary of the proposed architecture.
     */
    private String summary;

    /**
     * Business goal addressed by this architecture.
     */
    private String businessGoal;

    /**
     * Recommended architecture style.
     *
     * Examples:
     * Layered
     * Microservices
     * Event Driven
     * Hexagonal
     * Clean Architecture
     */
    private String architectureStyle;

    /**
     * Reason for selecting the architecture.
     */
    private String architectureDecision;

    /**
     * Overall implementation scope.
     */
    private String implementationScope;

    /**
     * Major application modules.
     */
    private List<String> modules;

    /**
     * Service decomposition.
     */
    private List<String> services;

    /**
     * Components within the solution.
     */
    private List<String> components;

    /**
     * Package structure recommendation.
     */
    private List<String> packageStructure;

    /**
     * REST APIs to be implemented.
     */
    private List<String> apiDesign;

    /**
     * Database design recommendations.
     */
    private List<String> databaseDesign;

    /**
     * Entity definitions.
     */
    private List<String> entities;

    /**
     * Relationships between entities.
     */
    private List<String> entityRelationships;

    /**
     * External integrations.
     */
    private List<String> integrations;

    /**
     * Event definitions for asynchronous communication.
     */
    private List<String> events;

    /**
     * Messaging architecture.
     */
    private List<String> messagingDesign;

    /**
     * Security architecture.
     */
    private List<String> securityDesign;

    /**
     * Authentication and authorization strategy.
     */
    private List<String> authenticationStrategy;

    /**
     * Logging and monitoring recommendations.
     */
    private List<String> observabilityDesign;

    /**
     * Deployment architecture.
     */
    private List<String> deploymentArchitecture;

    /**
     * Infrastructure recommendations.
     */
    private List<String> infrastructureComponents;

    /**
     * Recommended technology stack.
     */
    private List<String> technologyStack;

    /**
     * Design patterns to be used.
     */
    private List<String> designPatterns;

    /**
     * Coding standards and best practices.
     */
    private List<String> codingGuidelines;

    /**
     * Reusable existing components.
     */
    private List<String> reusableComponents;

    /**
     * Implementation sequence for development.
     */
    private List<String> implementationPlan;

    /**
     * Risks identified in the architecture.
     */
    private List<String> risks;

    /**
     * Architecture assumptions.
     */
    private List<String> assumptions;

    /**
     * Architecture constraints.
     */
    private List<String> constraints;

    /**
     * Recommendations for the Coding Agent.
     */
    private List<String> implementationRecommendations;

    /**
     * Mermaid component diagram.
     */
    private String componentDiagram;

    /**
     * Mermaid sequence diagram.
     */
    private String sequenceDiagram;

    /**
     * Mermaid deployment diagram.
     */
    private String deploymentDiagram;

    /**
     * Mermaid ER diagram.
     */
    private String erDiagram;

    /**
     * Estimated implementation complexity.
     */
    private String complexity;

    /**
     * Estimated implementation effort.
     */
    private String estimatedEffort;

    /**
     * Estimated architectural impact.
     */
    private String estimatedImpact;

    /**
     * Confidence score.
     */
    private Double confidenceScore;

    /**
     * Overall readiness for code generation.
     */
    private Boolean readyForCodeGeneration;

    /**
     * Additional observations.
     */
    private String remarks;

    /**
     * Additional metadata.
     */
    private Map<String, Object> metadata;
}