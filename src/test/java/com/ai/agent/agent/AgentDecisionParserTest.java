package com.ai.agent.agent;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AgentDecisionParserTest {

    private final AgentDecisionParser parser =
            new AgentDecisionParser();

    @Test
    void shouldParseCallToolDecision() throws Exception {

        String response = """
                {
                    "action": "CALL_TOOL",
                    "toolName": "get_account_balance",
                    "toolInput": {
                        "customerId": "C1001"
                    },
                    "finalAnswer": null
                }
                """;

        AgentDecision decision = parser.parse(response);

        assertAll(
                () -> assertEquals(
                        AgentAction.CALL_TOOL,
                        decision.action()
                ),
                () -> assertEquals(
                        "get_account_balance",
                        decision.toolName()
                ),
                () -> assertEquals(
                        "C1001",
                        decision.toolInput().get("customerId")
                ),
                () -> assertNull(decision.finalAnswer())
        );
    }

    @Test
    void shouldParseFinalAnswerDecision() throws Exception {

        String response = """
                {
                    "action": "FINAL_ANSWER",
                    "toolName": null,
                    "toolInput": null,
                    "finalAnswer": "Analysis completed."
                }
                """;

        AgentDecision decision = parser.parse(response);

        assertEquals(
                AgentAction.FINAL_ANSWER,
                decision.action()
        );

        assertEquals(
                "Analysis completed.",
                decision.finalAnswer()
        );
    }

    @Test
    void shouldRejectInvalidJson() {

        assertThrows(
                JsonProcessingException.class,
                () -> parser.parse("Invalid JSON")
        );
    }

    @Test
    void shouldRejectUnknownAction() {

        String response = """
                {
                    "action": "UNKNOWN_ACTION"
                }
                """;

        assertThrows(
                JsonProcessingException.class,
                () -> parser.parse(response)
        );
    }

    @Test
    void shouldRejectMissingAction() {

        assertThrows(
                IllegalArgumentException.class,
                () -> parser.parse("{}")
        );
    }

    @Test
    void shouldRejectMissingToolName() {

        String response = """
                {
                    "action": "CALL_TOOL",
                    "toolInput": {
                        "customerId": "C1001"
                    }
                }
                """;

        assertThrows(
                IllegalArgumentException.class,
                () -> parser.parse(response)
        );
    }

    @Test
    void shouldRejectMissingToolInput() {

        String response = """
                {
                    "action": "CALL_TOOL",
                    "toolName": "get_account_balance"
                }
                """;

        assertThrows(
                IllegalArgumentException.class,
                () -> parser.parse(response)
        );
    }

    @Test
    void shouldRejectMissingFinalAnswer() {

        String response = """
                {
                    "action": "FINAL_ANSWER"
                }
                """;

        assertThrows(
                IllegalArgumentException.class,
                () -> parser.parse(response)
        );
    }

    @Test
    void shouldRejectConflictingDecision() {

        String response = """
                {
                    "action": "FINAL_ANSWER",
                    "toolName": "get_account_balance",
                    "finalAnswer": "Completed"
                }
                """;

        assertThrows(
                IllegalArgumentException.class,
                () -> parser.parse(response)
        );
    }
}