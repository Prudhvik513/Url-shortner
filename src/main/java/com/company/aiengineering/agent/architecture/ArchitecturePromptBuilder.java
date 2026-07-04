package com.company.aiengineering.agent.architecture;

import com.company.aiengineering.model.SearchResult;
import com.company.aiengineering.model.agent.architecture.ArchitectureAgentRequest;
import com.company.aiengineering.model.agent.requirement.RequirementAnalysisResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.StringJoiner;

/**
 * Builds the final prompt for the Architecture Agent.
 *
 * Responsibilities:
 * <ul>
 *     <li>Merge the system prompt and architecture prompt template.</li>
 *     <li>Inject validated requirement analysis.</li>
 *     <li>Inject project metadata.</li>
 *     <li>Inject retrieved RAG context.</li>
 * </ul>
 */
@Slf4j
@Component
public class ArchitecturePromptBuilder {

    /**
     * Builds the final prompt for the Architecture Agent.
     *
     * @param systemPrompt System prompt
     * @param template Architecture prompt template
     * @param request Architecture agent request
     * @return Final prompt
     */
    public String buildPrompt(
            String systemPrompt,
            String template,
            ArchitectureAgentRequest request) {

        RequirementAnalysisResult analysis = request.getRequirementAnalysis();

        String prompt = template

                .replace("{{project_name}}", safe(request.getProjectName()))
                .replace("{{module_name}}", safe(request.getModuleName()))
                .replace("{{feature_id}}", safe(request.getFeatureId()))
                .replace("{{domain}}", safe(request.getDomain()))

                .replace("{{architecture_style}}", safe(request.getArchitectureStyle()))
                .replace("{{current_architecture}}", safe(request.getCurrentArchitecture()))
                .replace("{{cloud_platform}}", safe(request.getCloudPlatform()))
                .replace("{{deployment_environment}}", safe(request.getDeploymentEnvironment()))
                .replace("{{design_level}}", safe(request.getDesignLevel()))

                .replace("{{requirement_summary}}", safe(analysis.getSummary()))
                .replace("{{business_goal}}", safe(analysis.getBusinessGoal()))
                .replace("{{request_type}}", safe(analysis.getRequestType()))
                .replace("{{implementation_scope}}", safe(analysis.getImplementationScope()))
                .replace("{{complexity}}", safe(analysis.getComplexity()))

                .replace("{{functional_requirements}}",
                        toBulletList(analysis.getFunctionalRequirements()))

                .replace("{{non_functional_requirements}}",
                        toBulletList(analysis.getNonFunctionalRequirements()))

                .replace("{{business_rules}}",
                        toBulletList(analysis.getBusinessRules()))

                .replace("{{constraints}}",
                        toBulletList(analysis.getConstraints()))

                .replace("{{assumptions}}",
                        toBulletList(analysis.getAssumptions()))

                .replace("{{dependencies}}",
                        toBulletList(analysis.getDependencies()))

                .replace("{{impacted_modules}}",
                        toBulletList(analysis.getImpactedModules()))

                .replace("{{impacted_services}}",
                        toBulletList(analysis.getImpactedServices()))

                .replace("{{related_features}}",
                        toBulletList(analysis.getRelatedFeatures()))

                .replace("{{database_changes}}",
                        toBulletList(analysis.getDatabaseChanges()))

                .replace("{{acceptance_criteria}}",
                        toBulletList(analysis.getAcceptanceCriteria()))

                .replace("{{recommendations}}",
                        toBulletList(analysis.getRecommendations()))

                .replace("{{preferred_technology_stack}}",
                        toBulletList(request.getPreferredTechnologyStack()))

                .replace("{{preferred_databases}}",
                        toBulletList(request.getPreferredDatabases()))

                .replace("{{preferred_messaging}}",
                        toBulletList(request.getPreferredMessagingTechnologies()))

                .replace("{{reusable_components}}",
                        toBulletList(request.getReusableComponents()))

                .replace("{{architecture_guidelines}}",
                        toBulletList(request.getArchitectureGuidelines()))

                .replace("{{coding_standards}}",
                        toBulletList(request.getCodingStandards()))

                .replace("{{preferences}}",
                        toBulletList(request.getPreferences()))

                .replace("{{rag_context}}",
                        buildRagContext(request.getRetrievedContext()));

        return systemPrompt
                + System.lineSeparator()
                + System.lineSeparator()
                + prompt;
    }

    /**
     * Builds RAG context section.
     */
    private String buildRagContext(List<SearchResult> searchResults) {

        if (searchResults == null || searchResults.isEmpty()) {
            return "No additional project documentation was retrieved.";
        }

        StringJoiner joiner = new StringJoiner(
                System.lineSeparator()
                        + "------------------------------------------------------------"
                        + System.lineSeparator());

        int index = 1;

        for (SearchResult result : searchResults) {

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
     * Converts a list into markdown bullet format.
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
     * Returns a safe string.
     */
    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}