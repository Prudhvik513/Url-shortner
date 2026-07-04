package com.company.aiengineering.model.agent.architecture;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.model.agent.requirement.RequirementAnalysisResult;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Request object for the Architecture Agent.
 *
 * The Architecture Agent consumes the validated output from the
 * Requirement Analysis Agent and produces the solution architecture.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArchitectureAgentRequest {

    /**
     * Project name.
     */
    private String projectName;

    /**
     * Module or feature name.
     */
    private String moduleName;

    /**
     * Feature identifier.
     */
    private String featureId;

    /**
     * Business domain.
     */
    private String domain;

    /**
     * Validated output from Requirement Analysis Agent.
     */
    @NotNull(message = "RequirementAnalysisResult is required.")
    private RequirementAnalysisResult requirementAnalysis;

    /**
     * Additional RAG context.
     */
    private List<SearchResult> retrievedContext;

    /**
     * Existing application architecture.
     * Examples:
     * Layered
     * Microservices
     * Event Driven
     * Hexagonal
     */
    private String currentArchitecture;

    /**
     * Preferred architecture style.
     * This is only a preference; the Architecture Agent may recommend
     * a different style if more suitable.
     */
    @Builder.Default
    private String architectureStyle = "Microservices";

    /**
     * Preferred technology stack.
     */
    private List<String> preferredTechnologyStack;

    /**
     * Preferred databases.
     */
    private List<String> preferredDatabases;

    /**
     * Preferred messaging technologies.
     */
    private List<String> preferredMessagingTechnologies;

    /**
     * Cloud platform.
     */
    private String cloudPlatform;

    /**
     * Deployment environment.
     */
    @Builder.Default
    private String deploymentEnvironment = "Kubernetes";

    /**
     * Existing reusable components.
     */
    private List<String> reusableComponents;

    /**
     * Architecture constraints.
     */
    private List<String> constraints;

    /**
     * Security requirements.
     */
    private List<String> securityRequirements;

    /**
     * Performance requirements.
     */
    private List<String> performanceRequirements;

    /**
     * Scalability requirements.
     */
    private List<String> scalabilityRequirements;

    /**
     * Organization architecture guidelines.
     */
    private List<String> architectureGuidelines;

    /**
     * Coding standards.
     */
    private List<String> codingStandards;

    /**
     * Additional architecture preferences.
     */
    private List<String> preferences;

    /**
     * Level of design to generate.
     * HIGH_LEVEL | DETAILED | LOW_LEVEL
     */
    @Builder.Default
    private String designLevel = "DETAILED";

    /**
     * Generate deployment diagram.
     */
    @Builder.Default
    private Boolean includeDeploymentDiagram = true;

    /**
     * Generate sequence diagram.
     */
    @Builder.Default
    private Boolean includeSequenceDiagram = true;

    /**
     * Generate component diagram.
     */
    @Builder.Default
    private Boolean includeComponentDiagram = true;

    /**
     * Generate database design.
     */
    @Builder.Default
    private Boolean includeDatabaseDesign = true;

    /**
     * Generate security architecture.
     */
    @Builder.Default
    private Boolean includeSecurityArchitecture = true;

    /**
     * LLM model.
     */
    @Builder.Default
    private String model = "gpt-4.1";

    /**
     * Additional metadata.
     */
    private Map<String, Object> metadata;
}