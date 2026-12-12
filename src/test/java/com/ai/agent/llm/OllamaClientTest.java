package com.ai.agent.llm;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

import com.ai.agent.llm.model.OllamaRequest;


class OllamaClientTest {

    private HttpServer server;
    private LLMClient client;

    private final ObjectMapper objectMapper =
            new ObjectMapper();

    @BeforeEach
    void setUp() throws Exception {

        server = HttpServer.create(
                new InetSocketAddress("localhost", 0),
                0
        );

        server.start();

        client = new OllamaClient(
                "http://localhost:" +
                        server.getAddress().getPort(),
                "llama3.2:3b"
        );
    }

    @AfterEach
    void tearDown() {
        server.stop(0);
    }

    @Test
    void shouldGenerateResponseSuccessfully()
            throws Exception {

        server.createContext("/api/generate", exchange -> {

            String response = """
                    {
                      "model": "llama3.2:3b",
                      "created_at": "2026-12-06T06:30:00Z",
                      "response": "AI Agent Response",
                      "done": true,
                      "total_duration": 123456
                    }
                    """;

            byte[] bytes =
                    response.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, bytes.length);

            try (var output = exchange.getResponseBody()) {
                output.write(bytes);
            }
        });

        String response = client.generate("Explain AI agents");

        assertEquals("AI Agent Response", response);
    }

    @Test
    void shouldSendCorrectRequest() throws Exception {

        AtomicReference<JsonNode> capturedRequest =
                new AtomicReference<>();

        AtomicReference<String> capturedMethod =
                new AtomicReference<>();

        server.createContext("/api/generate", exchange -> {

            capturedMethod.set(exchange.getRequestMethod());

            capturedRequest.set(
                    objectMapper.readTree(exchange.getRequestBody())
            );

            byte[] bytes = """
                    {
                      "response": "Success",
                      "done": true
                    }
                    """.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, bytes.length);

            try (var output = exchange.getResponseBody()) {
                output.write(bytes);
            }
        });

        client.generate("Explain AI");

        assertEquals("POST", capturedMethod.get());

        assertEquals(
                "llama3.2:3b",
                capturedRequest.get().path("model").asText()
        );

        assertEquals(
                "Explain AI",
                capturedRequest.get().path("prompt").asText()
        );

        assertEquals(com.fasterxml.jackson.databind.node.BooleanNode.FALSE,
                capturedRequest.get().get("stream"));

        assertNull(capturedRequest.get().get("format"));    }

    @Test
    void shouldThrowExceptionForFailedRequest() {

        server.createContext("/api/generate", exchange -> {

            exchange.sendResponseHeaders(500, -1);
            exchange.close();
        });

        assertThrows(
                IllegalStateException.class,
                () -> client.generate("Explain AI")
        );
    }

    @Test
    void shouldSendJsonFormatRequest() throws Exception {

        AtomicReference<OllamaRequest> capturedRequest =
                new AtomicReference<>();

        server.createContext("/api/generate", exchange -> {

            capturedRequest.set(
                    objectMapper.readValue(
                            exchange.getRequestBody(),
                            OllamaRequest.class
                    )
            );

            byte[] bytes = """
                {
                    "response": "Success",
                    "done": true
                }
                """.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, bytes.length);

            try (var output = exchange.getResponseBody()) {
                output.write(bytes);
            }
        });

        LLMClient jsonClient = new OllamaClient(
                "http://localhost:" + server.getAddress().getPort(),
                "llama3.2:3b",
                "json"
        );

        jsonClient.generate("Return JSON");

        assertEquals(
                "json",
                capturedRequest.get().format()
        );
    }


}
