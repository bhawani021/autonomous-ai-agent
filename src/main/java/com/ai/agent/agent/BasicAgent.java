package com.ai.agent.agent;

import com.ai.agent.llm.LLMClient;
import com.ai.agent.prompt.PromptBuilder;

public class BasicAgent implements Agent{

    private final String name;
    private final String role;
    private final String instructions;

    private final LLMClient llmClient;
    private final PromptBuilder promptBuilder;

    public BasicAgent(String name,
                      String role,
                      String instructions,
                      LLMClient llmClient,
                      PromptBuilder promptBuilder
                      ) {
        this.name = name;
        this.role = role;
        this.instructions = instructions;
        this.llmClient = llmClient;
        this.promptBuilder = promptBuilder;
    }

    @Override
    public String execute(String goal) throws Exception {
        String prompt = promptBuilder.build(
                name,
                role,
                instructions,
                goal
        );

        return llmClient.generate(prompt);
    }
}
