package com.company.aiengineering.agent.requirement;

import com.company.aiengineering.model.agent.requirement.RequirementAgentRequest;
import com.company.aiengineering.model.agent.requirement.RequirementAgentResponse;

public interface RequirementAnalysisAgent {

    RequirementAgentResponse execute(
            RequirementAgentRequest request);

}
