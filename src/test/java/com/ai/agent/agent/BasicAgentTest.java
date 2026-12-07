package com.ai.agent.agent;

import com.ai.agent.llm.LLMClient;
import com.ai.agent.prompt.PromptBuilder;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class BasicAgentTest {

    @Test
    void shouldReturnLLMResponse() throws Exception {

        LLMClient llmClient =
                prompt -> "Agent Response";

        Agent agent = new BasicAgent(
                "Banking Assistant",
                "Financial Analyst",
                "Analyze transactions",
                llmClient,
                new PromptBuilder()
        );

        String response = agent.execute(
                "Analyze customer transactions"
        );

        assertEquals("Agent Response", response);
    }

    @Test
    void shouldSendConstructedPromptToLLM()
            throws Exception {

        AtomicReference<String> capturedPrompt =
                new AtomicReference<>();

        LLMClient llmClient = prompt -> {

            capturedPrompt.set(prompt);

            return "Success";
        };

        Agent agent = new BasicAgent(
                "Banking Assistant",
                "Financial Analyst",
                "Analyze transactions",
                llmClient,
                new PromptBuilder()
        );

        agent.execute("Identify unusual spending");

        String prompt = capturedPrompt.get();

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
    void shouldPropagateLLMException() {

        LLMClient llmClient = prompt -> {

            throw new IllegalStateException(
                    "LLM unavailable"
            );
        };

        Agent agent = new BasicAgent(
                "Banking Assistant",
                "Financial Analyst",
                "Analyze transactions",
                llmClient,
                new PromptBuilder()
        );

        assertThrows(
                IllegalStateException.class,
                () -> agent.execute("Analyze transactions")
        );
    }
}