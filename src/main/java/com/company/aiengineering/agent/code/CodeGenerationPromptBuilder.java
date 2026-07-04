package com.company.aiengineering.agent.code;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.model.agent.architecture.ArchitectureDesignResult;
import com.company.aiengineering.model.agent.code.CodeGenerationAgentRequest;
import com.company.aiengineering.model.agent.requirement.RequirementAnalysisResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.StringJoiner;

/**
 * Builds the final prompt for the Code Generation Agent.
 *
 * Responsibilities:
 * <ul>
 *     <li>Merges the system prompt with the code-generation prompt template.</li>
 *     <li>Injects Requirement Analysis output.</li>
 *     <li>Injects Architecture Design output.</li>
 *     <li>Injects retrieved RAG context.</li>
 *     <li>Injects code generation preferences.</li>
 * </ul>
 */
@Slf4j
@Component
public class CodeGenerationPromptBuilder {

    /**
     * Builds the final prompt sent to the LLM.
     *
     * @param systemPrompt System prompt
     * @param template Prompt template
     * @param request Code generation request
     * @return Final prompt
     */
    public String buildPrompt(
            String systemPrompt,
            String template,
            CodeGenerationAgentRequest request) {

        RequirementAnalysisResult requirement = request.getRequirementAnalysis();
        ArchitectureDesignResult architecture = request.getArchitectureDesign();

        String prompt = template

                // Project
                .replace("{{project_name}}", safe(request.getProjectName()))
                .replace("{{module_name}}", safe(request.getModuleName()))
                .replace("{{feature_id}}", safe(request.getFeatureId()))
                .replace("{{domain}}", safe(request.getDomain()))

                // Requirement Analysis
                .replace("{{requirement_summary}}",
                        safe(requirement != null ? requirement.getSummary() : null))

                .replace("{{business_goal}}",
                        safe(requirement != null ? requirement.getBusinessGoal() : null))

                .replace("{{request_type}}",
                        safe(requirement != null ? requirement.getRequestType() : null))

                .replace("{{functional_requirements}}",
                        toBulletList(requirement != null
                                ? requirement.getFunctionalRequirements()
                                : null))

                .replace("{{business_rules}}",
                        toBulletList(requirement != null
                                ? requirement.getBusinessRules()
                                : null))

                .replace("{{acceptance_criteria}}",
                        toBulletList(requirement != null
                                ? requirement.getAcceptanceCriteria()
                                : null))

                .replace("{{user_stories}}",
                        toBulletList(requirement != null
                                ? requirement.getUserStories()
                                : null))

                .replace("{{api_endpoints}}",
                        toBulletList(requirement != null
                                ? requirement.getApiEndpoints()
                                : null))

                .replace("{{database_entities}}",
                        toBulletList(requirement != null
                                ? requirement.getDatabaseEntities()
                                : null))

                // Architecture
                .replace("{{architecture_style}}",
                        safe(extractArchitectureStyle(architecture)))

                .replace("{{technology_stack}}",
                        toBulletList(request.getArchitectureDesign() != null
                                ? request.getArchitectureDesign().getTechnologyStack()
                                : null))

                .replace("{{components}}",
                        toBulletList(extractComponents(architecture)))

                .replace("{{package_structure}}",
                        toBulletList(extractPackageStructure(architecture)))

                .replace("{{design_patterns}}",
                        toBulletList(extractDesignPatterns(architecture)))

                // Generation Preferences
                .replace("{{base_package}}", safe(request.getBasePackage()))
                .replace("{{language}}", safe(request.getLanguage()))
                .replace("{{framework}}", safe(request.getFramework()))
                .replace("{{framework_version}}", safe(request.getFrameworkVersion()))
                .replace("{{java_version}}", safe(request.getJavaVersion()))
                .replace("{{build_tool}}", safe(request.getBuildTool()))
                .replace("{{packaging}}", safe(request.getPackaging()))
                .replace("{{database}}", safe(request.getDatabase()))

                .replace("{{generate_unit_tests}}",
                        String.valueOf(request.getGenerateUnitTests()))

                .replace("{{generate_integration_tests}}",
                        String.valueOf(request.getGenerateIntegrationTests()))

                .replace("{{generate_api_documentation}}",
                        String.valueOf(request.getGenerateApiDocumentation()))

                .replace("{{generate_database_scripts}}",
                        String.valueOf(request.getGenerateDatabaseScripts()))

                .replace("{{generate_docker_files}}",
                        String.valueOf(request.getGenerateDockerFiles()))

                .replace("{{generate_kubernetes_files}}",
                        String.valueOf(request.getGenerateKubernetesFiles()))

                .replace("{{coding_standards}}",
                        toBulletList(request.getCodingStandards()))

                .replace("{{constraints}}",
                        toBulletList(request.getConstraints()))

                // RAG
                .replace("{{rag_context}}",
                        buildRagContext(request.getRetrievedContext()));

        return systemPrompt
                + System.lineSeparator()
                + System.lineSeparator()
                + prompt;
    }

    /**
     * Builds the retrieved RAG context.
     */
    private String buildRagContext(List<SearchResult> results) {

        if (results == null || results.isEmpty()) {
            return "No relevant project documentation was retrieved.";
        }

        StringJoiner joiner = new StringJoiner(
                System.lineSeparator()
                        + "------------------------------------------------------------"
                        + System.lineSeparator());

        int index = 1;

        for (SearchResult result : results) {

            StringBuilder builder = new StringBuilder();

            builder.append("Context ")
                    .append(index++)
                    .append(System.lineSeparator());

            if (result.getDocumentName() != null) {
                builder.append("Document : ")
                        .append(result.getDocumentName())
                        .append(System.lineSeparator());
            }

            if (result.getHeading() != null) {
                builder.append("Heading : ")
                        .append(result.getHeading())
                        .append(System.lineSeparator());
            }

            if (result.getScore() != null) {
                builder.append("Similarity Score : ")
                        .append(result.getScore())
                        .append(System.lineSeparator());
            }

            builder.append(System.lineSeparator());

            if (result.getContent() != null) {
                builder.append(result.getContent());
            }

            joiner.add(builder.toString());
        }

        return joiner.toString();
    }

    /**
     * Converts list into markdown bullet list.
     */
    private String toBulletList(List<String> values) {

        if (values == null || values.isEmpty()) {
            return "Not Provided";
        }

        StringBuilder builder = new StringBuilder();

        for (String value : values) {
            builder.append("- ")
                    .append(value)
                    .append(System.lineSeparator());
        }

        return builder.toString();
    }

    /**
     * Returns safe string.
     */
    private String safe(String value) {
        return value == null ? "" : value.trim();
    }

    /*
     * =========================================================================
     * Helper methods to safely extract architecture information.
     * These can be updated if ArchitectureDesignResult evolves.
     * =========================================================================
     */

    private String extractArchitectureStyle(ArchitectureDesignResult architecture) {
        if (architecture == null) {
            return "";
        }

        try {
            return architecture.getArchitectureStyle();
        } catch (Exception ex) {
            return "";
        }
    }

    private List<String> extractComponents(ArchitectureDesignResult architecture) {
        if (architecture == null) {
            return List.of();
        }

        try {
            return architecture.getComponents();
        } catch (Exception ex) {
            return List.of();
        }
    }

    private List<String> extractPackageStructure(ArchitectureDesignResult architecture) {
        if (architecture == null) {
            return List.of();
        }

        try {
            return architecture.getPackageStructure();
        } catch (Exception ex) {
            return List.of();
        }
    }

    private List<String> extractDesignPatterns(ArchitectureDesignResult architecture) {
        if (architecture == null) {
            return List.of();
        }

        try {
            return architecture.getDesignPatterns();
        } catch (Exception ex) {
            return List.of();
        }
    }
}