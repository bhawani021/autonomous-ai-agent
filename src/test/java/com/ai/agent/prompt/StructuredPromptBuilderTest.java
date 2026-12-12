package com.ai.agent.prompt;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StructuredPromptBuilderTest {

    private final StructuredPromptBuilder builder =
            new StructuredPromptBuilder();

    @Test
    void shouldIncludeUserGoal() {

        String prompt = builder.build(
                "Retrieve customer balance"
        );

        assertTrue(
                prompt.contains("Retrieve customer balance")
        );
    }

    @Test
    void shouldIncludeSupportedActions() {

        String prompt = builder.build("Analyze customer");

        assertAll(
                () -> assertTrue(
                        prompt.contains("CALL_TOOL")
                ),
                () -> assertTrue(
                        prompt.contains("FINAL_ANSWER")
                )
        );
    }

    @Test
    void shouldIncludeAvailableTools() {

        String prompt = builder.build("Analyze customer");

        assertAll(
                () -> assertTrue(
                        prompt.contains("get_account_balance")
                ),
                () -> assertTrue(
                        prompt.contains("get_recent_transactions")
                )
        );
    }
}