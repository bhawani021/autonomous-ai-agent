
# Autonomous AI Agent from Scratch

A native Java implementation of an autonomous AI agent
using Ollama, Java HttpClient, structured decisions,
dynamic tool execution, working memory and guardrails.

## Project Information

| Property | Value |
|---|---|
| Project ID | P046 |
| Current milestone | V1.1 |
| Application version | 1.0.0 |
| Language | Java 21 |
| Build tool | Maven |
| IDE | IntelliJ IDEA |
| LLM runtime | Ollama |
| Model | llama3.2:3b |
| JSON processing | Jackson |
| Testing | JUnit 5 |

## Architecture

```mermaid
flowchart TD
    A["Step 1: Application"]
    B["Step 2: LLMClient Interface"]
    C["Step 3: OllamaClient"]
    D["Step 4: Jackson Serialization"]
    E["Step 5: Java HttpClient"]
    F["Step 6: Ollama API"]
    G["Step 7: Llama 3.2 Model"]
    H["Step 8: Deserialize Response"]
    I["Step 9: Return Generated Text"]

    A --> B --> C --> D --> E --> F --> G
    G --> F --> H --> I --> A

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,D,E,F,G,H tech
```

## V1.0 — Project Foundation

- Java 21 and Maven configuration
- IntelliJ IDEA project setup
- Application entry point
- JUnit 5 integration
- Application smoke tests

Status: Completed and verified.

## V1.1 — Ollama LLM Client

- Provider-independent LLMClient interface
- Native Java HttpClient implementation
- Ollama REST API integration
- JSON serialization and deserialization
- Java records for request and response models
- Connection and request timeouts
- HTTP status validation
- Local mock HTTP server testing

Status: Implementation provided; verification pending.

## Project Structure

```text
autonomous-ai-agent/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/com/ai/agent/
    │   │   ├── Application.java
    │   │   └── llm/
    │   │       ├── LLMClient.java
    │   │       ├── OllamaClient.java
    │   │       └── model/
    │   │           ├── OllamaRequest.java
    │   │           └── OllamaResponse.java
    │   └── resources/
    └── test/
        ├── java/com/ai/agent/
        │   ├── ApplicationTest.java
        │   └── llm/
        │       └── OllamaClientTest.java
        └── resources/
```

## Prerequisites

- Java 21
- Maven
- Git
- Ollama
- llama3.2:3b

## Model Setup

```bash
ollama pull llama3.2:3b
ollama list
```

Start Ollama if it is not already running.

```bash
ollama serve
```

## Build

```bash
mvn clean compile
```

## Unit Tests

```bash
mvn clean test
```

Expected:

```text
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Unit tests use a local mock HTTP server and do not
require Ollama to be running.

## Run Application

```bash
mvn clean compile exec:java \
  -Dexec.mainClass=com.ai.agent.Application \
  -Dexec.args="--llm"
```

## Package

```bash
mvn clean package
```

## Design Patterns

| Pattern | Implementation |
|---|---|
| Strategy | LLMClient interface |
| Adapter | OllamaClient |
| Dependency Inversion | Application uses LLMClient |
| Data Transfer Object | Java request and response records |

## Project Roadmap

| Version | Milestone | Status |
|---|---|---|
| V1.0 | Java Maven Foundation | Completed |
| V1.1 | Ollama LLM Client | In Progress |
| V1.2 | Basic AI Agent | Pending |
| V1.3 | Structured Agent Decisions | Pending |
| V1.4 | Tool Interface and Registry | Pending |
| V1.5 | Banking Tools | Pending |
| V1.6 | Tool Selection and Execution | Pending |
| V1.7 | Agent State and Working Memory | Pending |
| V1.8 | Autonomous Execution Loop | Pending |
| V1.9 | Termination and Guardrails | Pending |
| V1.10 | Execution Tracing and Metrics | Pending |
| V1.11 | Agent Evaluation | Pending |
| V2.0 | Spring Boot REST API and UI | Pending |

## Current Limitations

- Single LLM provider
- Synchronous HTTP requests
- Non-streaming responses
- No retries or fallback models
- No conversation memory
- No tool execution
- No autonomous execution loop
- Local learning implementation, not production-ready

## Git Commit

```bash
git add .
git commit -m "feat: implement Ollama LLM client using Java HttpClient"
```

## Next Milestone

V1.2 — Basic AI Agent
