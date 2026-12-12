package com.ai.agent;

import com.ai.agent.agent.*;
import com.ai.agent.llm.LLMClient;
import com.ai.agent.llm.OllamaClient;

import com.ai.agent.prompt.PromptBuilder;

import com.ai.agent.prompt.StructuredPromptBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Application {

    public static String getApplicationName() {
        return "Autonomous AI Agent";
    }

    public static String getVersion() {
        return "1.0.0";
    }

    public static void main(String[] args) throws Exception {

        System.out.println(getApplicationName());
        System.out.println("Version:" + getVersion());
        System.out.println("Java Version: " +
                System.getProperty("java.version"));
        System.out.println("Architecture: " +
                System.getProperty("os.arch"));
        System.out.println("Status: Initialized");

        if (args.length > 0 && "--llm".equals(args[0])) {
            runLLMDemo();
        }

        if (args.length > 0 && "--agent".equals(args[0])) {
            runAgentDemo();
        }

        if (args.length > 0 && "--structured-agent".equals(args[0])) {
            runStructuredAgentDemo();
        }
    }

    public static void runLLMDemo() throws Exception {
        LLMClient llmClient = new OllamaClient(
                "http://localhost:11434",
                "llama3.2:3b"
        );

        String prompt = "Explain autonomous AI agents in three sentences";

        String response = llmClient.generate(prompt);

        System.out.println("\nPrompt: " + prompt);
        System.out.println("\nLLM Response: \n" + response);
    }

    public static void runAgentDemo() throws Exception {
        LLMClient llmClient = new OllamaClient(
                "http://localhost:11434",
                "llama3.2:3b"
        );

        Agent agent = new BasicAgent(
                "Banking assistant",
                "Financial transaction analyst",
                """
                        Analyze only the information provided.
                        Identify potentially unusual transactions.
                        Explain your findings clearly.
                        Do not invent customer information.
                        Do not classify a transaction as confirmed fraud.
                        """,
                llmClient,
                new PromptBuilder()
        );

        String goal = """
                Analyze the following synthetic transactions
                for customer C1001.
                
                Grocery: INR 2,500
                Restaurant: INR 1,200
                Fuel: INR 3,000
                Electronics: INR 85,000
                Subscription: INR 499
                
                Identify potentially unusual spending
                and summarize your findings.
                """;

        String response = agent.execute(goal);

        System.out.println("\nUser Goal:\n" + goal);

        System.out.println("\nAgent Response:\n" + response);
    }

    public static void runStructuredAgentDemo()
            throws Exception {

        LLMClient llmClient = new OllamaClient(
               "http://localhost:11434",
               "llama3.2:3b",
               "json"
        );

        StructuredAgent agent = new StructuredAgent(
                llmClient,
                new StructuredPromptBuilder(),
                new AgentDecisionParser()
        );

        String goal = """
                Retrieve the current balance 
                for customer C1001
                """;

        AgentDecision decision = agent.execute(goal);

        ObjectMapper objectMapper = new ObjectMapper();

        System.out.println("\nUser Goal: \n" + goal);

        System.out.println("\nAgent Decision: \n");

        System.out.println(
                objectMapper
                        .writerWithDefaultPrettyPrinter()
                        .writeValueAsString(decision)
        );


    }
}
