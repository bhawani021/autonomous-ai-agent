package com.ai.agent.agent;

import com.ai.agent.llm.LLMClient;
import com.ai.agent.prompt.StructuredPromptBuilder;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class StructuredAgentTest {

    @Test
    void shouldReturnStructuredDecision() throws Exception {

        LLMClient llmClient = prompt -> """
                {
                    "action": "CALL_TOOL",
                    "toolName": "get_account_balance",
                    "toolInput": {
                        "customerId": "C1001"
                    },
                    "finalAnswer": null
                }
                """;

        StructuredAgent agent = new StructuredAgent(
                llmClient,
                new StructuredPromptBuilder(),
                new AgentDecisionParser()
        );

        AgentDecision decision = agent.execute(
                "Retrieve account balance for C1001"
        );

        assertEquals(
                AgentAction.CALL_TOOL,
                decision.action()
        );

        assertEquals(
                "get_account_balance",
                decision.toolName()
        );
    }

    @Test
    void shouldSendStructuredPrompt() throws Exception {

        AtomicReference<String> capturedPrompt =
                new AtomicReference<>();

        LLMClient llmClient = prompt -> {

            capturedPrompt.set(prompt);

            return """
                    {
                        "action": "FINAL_ANSWER",
                        "toolName": null,
                        "toolInput": null,
                        "finalAnswer": "Completed"
                    }
                    """;
        };

        StructuredAgent agent = new StructuredAgent(
                llmClient,
                new StructuredPromptBuilder(),
                new AgentDecisionParser()
        );

        agent.execute("Analyze customer C1001");

        assertAll(
                () -> assertTrue(
                        capturedPrompt.get().contains("CALL_TOOL")
                ),
                () -> assertTrue(
                        capturedPrompt.get().contains(
                                "Analyze customer C1001"
                        )
                )
        );
    }

    @Test
    void shouldRejectInvalidDecision() {

        LLMClient llmClient = prompt -> """
                {
                    "action": "CALL_TOOL"
                }
                """;

        StructuredAgent agent = new StructuredAgent(
                llmClient,
                new StructuredPromptBuilder(),
                new AgentDecisionParser()
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> agent.execute("Analyze customer")
        );
    }
}