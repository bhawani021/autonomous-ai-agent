package com.ai.agent.llm.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OllamaResponse (
        String model,
        String response,
        boolean done
) {
}
