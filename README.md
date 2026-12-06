
# Autonomous AI Agent from Scratch

## Project Overview

A Java-based autonomous AI agent built from scratch
to explore agent architecture, LLM integration,
tool execution, decision-making, working memory,
autonomous execution loops, guardrails and evaluation.

The project implements the core agent runtime
without relying on existing agent frameworks.

## Project Information

| Attribute | Value |
|---|---|
| Project ID | P046 |
| Version | V1.0 |
| Language | Java 21 |
| Build Tool | Maven |
| IDE | IntelliJ IDEA |
| Duration | 10 Hours |
| Complexity | L5 |

## Technology Stack

- Java 21
- Maven
- IntelliJ IDEA
- JUnit 5
- Ollama (planned)
- llama3.2:3b (planned)
- Java HttpClient (planned)
- Jackson (planned)
- Spring Boot (planned)
- Git

## Target Architecture

```mermaid
flowchart TD
    A["Step 1: User Goal"] --> B["Step 2: Agent Runtime"]
    B --> C["Step 3: Build Context"]
    C --> D["Step 4: Invoke LLM"]
    D --> E["Step 5: Parse Decision"]
    E --> F{"Step 6: Evaluate Decision"}
    F -->|Tool Action| G["Step 7A: Tool Registry"]
    G --> H["Step 8A: Execute Tool"]
    H --> I["Step 9A: Capture Observation"]
    I --> J["Step 10A: Update Agent State"]
    J --> K{"Step 11A: Check Iteration Limit"}
    K -->|Continue| C
    K -->|Limit Reached| L["Step 12A: Return Incomplete Result"]
    F -->|Final Answer| M["Step 7B: Return Final Response"]
    M --> N["Step 8B: Terminate Agent"]

    classDef technology fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,D,E,G,H,J technology
```

## V1.0 Architecture

```mermaid
flowchart TD
    A["Step 1: Developer"]
    B["Step 2: IntelliJ IDEA"]
    C["Step 3: Maven Build"]
    D["Step 4: Java 21 Runtime"]
    E["Step 5: Application.java"]
    F["Step 6: Console Output"]

    A --> B --> C --> D --> E --> F

    classDef technology fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,D technology
```

## Build and Testing Flow

```mermaid
flowchart TD
    A["Step 1: Source Code"]
    B["Step 2: Maven Compile"]
    C["Step 3: JUnit 5 Tests"]
    D{"Step 4: Tests Passed?"}
    E["Step 5A: Package JAR"]
    F["Step 5B: Build Failure"]
    G["Step 6A: Execute Application"]
    H["Step 6B: Fix Implementation"]

    A --> B --> C --> D
    D -->|Yes| E --> G
    D -->|No| F --> H --> A

    classDef technology fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,E technology
```

## V1.0 Scope

- Initialize Java 21 project.
- Configure Maven.
- Implement application entry point.
- Configure JUnit 5.
- Verify application execution.
- Verify Maven packaging.
- Initialize Git repository.

## Project Structure

```text
autonomous-ai-agent/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   └── java/com/ai/agent/
    │       └── Application.java
    └── test/
        └── java/com/ai/agent/
            └── ApplicationTest.java
```

## Prerequisites

- Java 21
- Maven
- IntelliJ IDEA
- Git

Ollama will be required from V1.1.

## Environment Verification

```bash
java -version
mvn -version
git --version
```

## Build

```bash
mvn clean compile
```

## Run Application

```bash
java -cp target/classes com.ai.agent.Application
```

## Run Unit Tests

```bash
mvn test
```

## Package Application

```bash
mvn clean package
```

## Run Packaged Application

```bash
java -cp target/autonomous-ai-agent-1.0.0.jar com.ai.agent.Application
```

## Expected Application Output

```text
Autonomous AI Agent
Version: 1.0.0
Java Version: 21.0.x
Architecture: aarch64
Status: Initialized
```

## Expected Test Results

```text
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Implementation Roadmap

| Version | Implementation | Minutes |
|---|---|---:|
| V1.0 | Project Foundation | 30 |
| V1.1 | Ollama LLM Client | 45 |
| V1.2 | Basic AI Agent | 45 |
| V1.3 | Structured Agent Decisions | 45 |
| V1.4 | Tool Interface and Registry | 45 |
| V1.5 | Banking Tools | 45 |
| V1.6 | Tool Selection and Execution | 60 |
| V1.7 | Agent State and Working Memory | 45 |
| V1.8 | Autonomous Agent Execution Loop | 60 |
| V1.9 | Termination and Guardrails | 45 |
| V1.10 | Execution Tracing and Metrics | 30 |
| V1.11 | Agent Evaluation | 45 |
| V2.0 | Spring Boot REST API and Integrated UI | 60 |
| | Total | 600 |

## Project Boundaries

- Single autonomous agent.
- Local LLM inference.
- Synthetic banking data.
- Read-only banking tools.
- Native Java agent execution loop.
- No external agent orchestration framework.
- No production financial transactions.

## Current Status

V1.0 implementation provided.

Local execution and unit test verification pending.

## Next Version

V1.1 — Ollama LLM Client using Java HttpClient.
