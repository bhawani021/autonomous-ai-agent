package com.ai.agent.prompt;

public class PromptBuilder {

    public String build(
            String name,
            String role,
            String instructions,
            String goal
    ) {
        return """
                Agent Name: %s
                
                Role:
                %s
                
                Instructions:
                %s
                
                User Goal:
                %s
                
                Provide your response:
                """.formatted(
                 name,
                role,
                instructions,
                goal
        );
    }

}
