package com.ai.agent.agent;

import com.ai.agent.llm.LLMClient;
import com.ai.agent.prompt.StructuredPromptBuilder;

public class StructuredAgent {

    private final LLMClient llmClient;

    private final StructuredPromptBuilder promptBuilder;

    private final AgentDecisionParser decisionParser;

    public StructuredAgent(
            LLMClient llmClient,
            StructuredPromptBuilder promptBuilder,
            AgentDecisionParser decisionParser
    ) {
        this.llmClient = llmClient;
        this.promptBuilder = promptBuilder;
        this.decisionParser = decisionParser;
    }

    public AgentDecision execute(String goal) throws Exception {
        String prompt = promptBuilder.build(goal);

        String response = llmClient.generate(prompt);

        return decisionParser.parse(response);
    }
}
