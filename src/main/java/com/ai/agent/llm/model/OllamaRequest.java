package com.ai.agent.llm.model;

public record OllamaRequest (String model,
                             String prompt,
                             boolean stream
) {
}
