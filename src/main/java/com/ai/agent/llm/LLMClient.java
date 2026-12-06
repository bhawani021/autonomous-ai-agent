package com.ai.agent.llm;



public interface LLMClient {
    String generate(String prompt) throws Exception;
}
