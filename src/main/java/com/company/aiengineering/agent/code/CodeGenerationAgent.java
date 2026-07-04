package com.company.aiengineering.agent.code;

import com.company.aiengineering.model.agent.code.CodeGenerationAgentRequest;
import com.company.aiengineering.model.agent.code.CodeGenerationAgentResponse;

/**
 * Agent responsible for generating production-ready source code,
 * unit tests, integration tests, configuration files, build files,
 * and documentation based on the outputs of the Requirement Analysis
 * and Architecture Design agents.
 *
 * This agent acts as the implementation engine of the AI Engineering
 * pipeline.
 */
public interface CodeGenerationAgent {

    /**
     * Generates a complete implementation for the supplied request.
     *
     * @param request Code generation request containing the outputs
     *                from the Requirement Analysis and Architecture
     *                agents along with generation preferences.
     * @return Generated project artifacts and execution details.
     */
    CodeGenerationAgentResponse generateCode(CodeGenerationAgentRequest request);

}