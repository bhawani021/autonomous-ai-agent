package com.ai.agent.llm.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record OllamaRequest (String model,
                             String prompt,
                             boolean stream,
                             String format
) {
    public OllamaRequest(
            String model,
            String prompt,
            boolean stream
    ) {
        this(model, prompt, stream, null);
    }
}
