package com.ai.agent.prompt;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PromptBuilderTest {

    @Test
    void shouldBuildPromptWithAllComponents() {

        PromptBuilder builder = new PromptBuilder();

        String prompt = builder.build(
                "Banking Assistant",
                "Financial Analyst",
                "Analyze transactions",
                "Identify unusual spending"
        );

        assertAll(
                () -> assertTrue(
                        prompt.contains("Banking Assistant")
                ),
                () -> assertTrue(
                        prompt.contains("Financial Analyst")
                ),
                () -> assertTrue(
                        prompt.contains("Analyze transactions")
                ),
                () -> assertTrue(
                        prompt.contains("Identify unusual spending")
                )
        );
    }

    @Test
    void shouldIncludePromptSections() {

        PromptBuilder builder = new PromptBuilder();

        String prompt = builder.build(
                "Agent",
                "Analyst",
                "Instructions",
                "Goal"
        );

        assertAll(
                () -> assertTrue(prompt.contains("Agent Name:")),
                () -> assertTrue(prompt.contains("Role:")),
                () -> assertTrue(prompt.contains("Instructions:")),
                () -> assertTrue(prompt.contains("User Goal:"))
        );
    }
}