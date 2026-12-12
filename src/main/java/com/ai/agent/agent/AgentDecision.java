package com.ai.agent.agent;

import java.util.Map;

public record AgentDecision(
        AgentAction action,

        String toolName,

        Map<String, Object> toolInput,

        String finalAnswer
) {
}
