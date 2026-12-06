package com.ai.agent;

import com.ai.agent.llm.LLMClient;
import com.ai.agent.llm.OllamaClient;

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

}
