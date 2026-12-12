package com.ai.agent.agent;

import com.fasterxml.jackson.databind.ObjectMapper;

public class AgentDecisionParser {

    private final ObjectMapper objectMapper =
            new ObjectMapper();

    public AgentDecision parse(String response)
            throws Exception{

        AgentDecision decision = objectMapper.readValue(
                response,
                AgentDecision.class
        );

        validate(decision);

        return decision;
    }

    private void validate(AgentDecision decision) {
        if (decision == null  || decision.action() == null) {
            throw new IllegalArgumentException(
                    "Agent action is required"
            );
        }

        switch(decision.action()) {

            case CALL_TOOL -> {
                if (decision.toolName() == null
                || decision.toolName().isBlank()
                || decision.toolInput() == null
                || decision.finalAnswer() != null) {
                    throw new IllegalArgumentException(
                            "Invalid CALL_TOOL decision"
                    );
                }
            }

            case FINAL_ANSWER -> {
                if (decision.finalAnswer() == null
                || decision.finalAnswer().isBlank()
                || decision.toolName() != null
                || decision.toolInput() != null) {
                    throw new IllegalArgumentException(
                            "Invalid FINAL_ANSWER decision"
                    );
                }
            }
        }
    }




}
