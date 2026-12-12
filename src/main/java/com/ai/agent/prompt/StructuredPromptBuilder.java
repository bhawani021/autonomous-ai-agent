package com.ai.agent.prompt;

public class StructuredPromptBuilder {

    public String build(String goal) {
        return """
                You are a banking AI assistant.
                
                Select exactly one action:
                
                1. CALL_TOOL
                   Use when additional information is required.
                
                2. FINAL_ANSWER
                   Use when sufficient information is available.
                
                Available tools:
                
                get_account_balance
                Input: customerId
                
                get_recent_transactions
                Input: customerId
                
                Return only one valid JSON object.
                Do not include Markdown or explanations
                outside the JSON object.
                
                CALL_TOOL example:
                
                {
                    "action": "CALL_TOOL",
                    "toolName": "get_account_balance",
                    "toolInput": {
                        "customerId": "C1001"
                    },
                    "finalAnswer": null
                }
                
                FINAL_ANSWER example:
                
                {
                    "action": "FINAL_ANSWER",
                    "toolName": null,
                    "toolInput": null,
                    "finalAnswer": "Analysis completed."
                }
                
                Never invent account balances or transactions.
                
                User Goal:
                %s
                """.formatted(goal);

    }
}
