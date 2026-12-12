package com.ai.agent.llm;

import com.ai.agent.llm.model.OllamaRequest;
import com.ai.agent.llm.model.OllamaResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class OllamaClient implements LLMClient {

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String baseUrl;
    private final String model;
    private final String format;

    public OllamaClient(String baseUrl, String model) {
        this(baseUrl, model, null);
    }

    public OllamaClient(
            String baseUrl,
            String model,
            String format) {

        this.baseUrl = baseUrl;
        this.model = model;
        this.format = format;

        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        this.objectMapper = new ObjectMapper();
    }

    @Override
    public String generate(String prompt) throws Exception {

        OllamaRequest ollamaRequest =
                new OllamaRequest(model, prompt, false, format);

        String requestBody =
                objectMapper.writeValueAsString(ollamaRequest);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/generate"))
                .header("Content-Type", "application/json")
                .timeout(Duration.ofSeconds(120))
                .POST(HttpRequest.BodyPublishers
                        .ofString(requestBody))
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IllegalStateException(
                    "Ollama request failed: "
                            + response.statusCode()
            );
        }

        OllamaResponse ollamaResponse =
                objectMapper.readValue(
                        response.body(),
                        OllamaResponse.class
                );

        return ollamaResponse.response();
    }
}