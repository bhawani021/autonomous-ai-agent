# Autonomous AI Agent from Scratch

A native Java implementation of an autonomous AI agent
using Ollama, Java HttpClient, structured decisions,
dynamic tool execution, working memory and guardrails.

## Project Information

| Property            | Value         |
|---------------------|---------------|
| Project ID          | P046          |
| Current milestone   | V1.2          |
| Application version | 1.0.0         |
| Language            | Java 21       |
| Build tool          | Maven         |
| IDE                 | IntelliJ IDEA |
| LLM runtime         | Ollama        |
| Model               | llama3.2:3b   |
| JSON processing     | Jackson       |
| Testing             | JUnit 5       |
| Business domain     | Banking       |

## Architecture

```mermaid
flowchart TD
    A["Step 1: User Goal"]
    B["Step 2: Application"]
    C["Step 3: Agent Interface"]
    D["Step 4: BasicAgent"]
    E["Step 5: PromptBuilder"]
    F["Step 6: LLMClient"]
    G["Step 7: OllamaClient"]
    H["Step 8: Java HttpClient"]
    I["Step 9: Ollama Runtime"]
    J["Step 10: Generated Response"]
    K["Step 11: Display Response"]

    A --> B --> C --> D --> E
    E --> D
    D --> F --> G --> H --> I
    I --> J --> D --> K

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,D,E,F,G,H,I tech
```

## V1.0 — Project Foundation

- Java 21 and Maven configuration
- IntelliJ IDEA setup
- Application entry point
- JUnit 5 integration
- Application smoke tests

Status: Completed and verified.

## V1.1 — Ollama LLM Client

- Provider-independent LLMClient interface
- Native Java HttpClient
- Ollama REST API integration
- Jackson JSON processing
- Java request and response records
- Connection and request timeouts
- HTTP status validation
- Local mock HTTP server tests

Status: Completed and verified.

## V1.2 — Basic AI Agent

- Agent interface
- BasicAgent implementation
- Agent identity and role
- Behavioral instructions
- PromptBuilder
- Constructor-based dependency injection
- Banking transaction analysis example
- LLM response generation
- Independent agent and prompt tests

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
    │   │   ├── agent/
    │   │   │   ├── Agent.java
    │   │   │   └── BasicAgent.java
    │   │   ├── prompt/
    │   │   │   └── PromptBuilder.java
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
        │   ├── agent/
        │   │   └── BasicAgentTest.java
        │   ├── prompt/
        │   │   └── PromptBuilderTest.java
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

Start Ollama if not already running.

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
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Tests do not require a running Ollama instance.

## Run LLM Demo

```bash
mvn clean compile exec:java \
  -Dexec.mainClass=com.ai.agent.Application \
  -Dexec.args="--llm"
```

## Run Agent Demo

```bash
mvn clean compile exec:java \
  -Dexec.mainClass=com.ai.agent.Application \
  -Dexec.args="--agent"
```

## Agent Execution Flow

```mermaid
sequenceDiagram
    participant A as Application
    participant B as BasicAgent
    participant P as PromptBuilder
    participant L as LLMClient
    participant O as Ollama

    A->>B: Step 1: execute(goal)
    B->>P: Step 2: Construct prompt
    P-->>B: Step 3: Return prompt
    B->>L: Step 4: generate(prompt)
    L->>O: Step 5: HTTP request
    O-->>L: Step 6: JSON response
    L-->>B: Step 7: Generated text
    B-->>A: Step 8: Agent response
```

## Business Use Case

Analyze synthetic banking transactions for customer
C1001 and identify potentially unusual spending.

The agent provides informational analysis only.
It does not access real customer accounts or execute
financial transactions.

## Design Patterns and Principles

The project applies established software design patterns
and SOLID principles to achieve loose coupling,
maintainability, extensibility, modularity and testability.

### Design Pattern Summary

| Pattern or Principle  | Classification            | Implementation                           |
|-----------------------|---------------------------|------------------------------------------|
| Strategy              | Behavioral Design Pattern | Agent and LLMClient abstractions         |
| Adapter               | Structural Design Pattern | OllamaClient                             |
| Dependency Injection  | Design Technique          | BasicAgent constructor                   |
| Dependency Inversion  | SOLID Principle           | Dependency on LLMClient abstraction      |
| DTO                   | Data Transfer Pattern     | OllamaRequest and OllamaResponse records |
| Single Responsibility | SOLID Principle           | Separation of class responsibilities     |

### 1. Strategy Design Pattern

The Strategy pattern enables interchangeable implementations
of a behavior without modifying the consuming application.

The LLMClient interface defines a common contract for
different LLM provider implementations.

#### Implementation

- Strategy interface: LLMClient
- Concrete strategy: OllamaClient
- Alternative strategy: Lambda-based test LLMClient
- Consumer: BasicAgent

```java
public interface LLMClient {

    String generate(String prompt) throws Exception;
}
```

BasicAgent depends on the common interface.

```java
private final LLMClient llmClient;
```

During unit testing, the actual LLM provider is replaced
with a lightweight test implementation.

```java
LLMClient llmClient = prompt -> "Agent Response";
```

#### Architecture

```mermaid
flowchart TD
    A["Step 1: BasicAgent"]
    B["Step 2: LLMClient Interface"]
    C["Step 3A: OllamaClient"]
    D["Step 3B: Test LLMClient"]
    E["Step 3C: Future LLM Providers"]

    A --> B
    B --> C
    B --> D
    B -.-> E

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D tech
```

#### Benefits

- Interchangeable LLM implementations.
- Reduced provider coupling.
- Easier unit testing.
- Extensibility for future LLM providers.
- No modification to agent logic when replacing providers.

Currently, Ollama is the only implemented live LLM provider.

### 2. Adapter Design Pattern

The Adapter pattern enables communication between
components with incompatible interfaces.

OllamaClient adapts the external Ollama REST API
to the internal LLMClient interface.

#### Implementation

| Adapter Component | Project Implementation |
|-------------------|------------------------|
| Client            | BasicAgent             |
| Target Interface  | LLMClient              |
| Adapter           | OllamaClient           |
| Adaptee           | Ollama REST API        |

```java
public class OllamaClient implements LLMClient
```

The adapter is responsible for:

- Constructing Ollama request objects.
- Serializing Java objects into JSON.
- Sending HTTP requests.
- Validating HTTP response status.
- Deserializing JSON responses.
- Extracting generated response text.

#### Architecture

```mermaid
flowchart TD
    A["Step 1: BasicAgent"]
    B["Step 2: LLMClient"]
    C["Step 3: OllamaClient Adapter"]
    D["Step 4: Jackson Serialization"]
    E["Step 5: Java HttpClient"]
    F["Step 6: Ollama REST API"]
    G["Step 7: Jackson Deserialization"]
    H["Step 8: Generated Response"]

    A --> B --> C --> D --> E --> F
    F --> G --> H

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,D,E,F,G tech
```

#### Benefits

- Encapsulation of external API complexity.
- Separation of agent logic from HTTP communication.
- Provider-specific integration isolation.
- Simplified application interfaces.
- Improved maintainability.

### 3. Dependency Injection

Dependency Injection is a design technique in which
dependencies are supplied externally rather than
created internally by the consuming class.

The project uses manual constructor-based dependency
injection without requiring a dependency injection
framework.

#### Implementation

```java
public BasicAgent(
        String name,
        String role,
        String instructions,
        LLMClient llmClient,
        PromptBuilder promptBuilder
) {

    this.name = name;
    this.role = role;
    this.instructions = instructions;
    this.llmClient = llmClient;
    this.promptBuilder = promptBuilder;
}
```

Application.java creates and injects the dependencies.

#### Architecture

```mermaid
flowchart TD
    A["Step 1: Application"]
    B["Step 2.1: Create LLMClient"]
    C["Step 2.2: Create PromptBuilder"]
    D["Step 3: BasicAgent Constructor"]
    E["Step 4: Agent Execution"]

    A --> B
    A --> C
    B --> D
    C --> D
    D --> E

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D tech
```

#### Benefits

- Explicit dependency requirements.
- Loose coupling.
- Support for final dependency fields.
- Easy substitution of test implementations.
- Improved unit test isolation.
- No dependency injection framework required.

### 4. Dependency Inversion Principle

Dependency Inversion is one of the five SOLID
software design principles.

High-level modules and low-level modules should
depend on abstractions rather than concrete
implementation details.

#### Implementation

| Component    | Responsibility                   |
|--------------|----------------------------------|
| BasicAgent   | High-level agent execution       |
| LLMClient    | Provider-independent abstraction |
| OllamaClient | Low-level provider integration   |

```java
private final LLMClient llmClient;
```

BasicAgent depends on LLMClient rather than
directly depending on OllamaClient.

OllamaClient implements the same abstraction.

#### Architecture

```mermaid
flowchart BT
    A["Step 1A: BasicAgent - High-level Module"]
    B["Step 1B: OllamaClient - Low-level Module"]
    C["Step 2: LLMClient Abstraction"]

    A -->|Depends on| C
    B -->|Implements| C

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C tech
```

#### Benefits

- Reduced dependency on concrete implementations.
- Improved architectural flexibility.
- Easier provider substitution.
- Improved maintainability and testability.
- Separation of high-level agent behavior from
  low-level infrastructure.

### 5. Data Transfer Object (DTO)

The DTO pattern is used to transfer structured
data between application components and external
systems.

Java records are used to represent Ollama API
request and response data.

#### Request DTO

```java
public record OllamaRequest(
        String model,
        String prompt,
        boolean stream
) {
}
```

#### Response DTO

```java

@JsonIgnoreProperties(ignoreUnknown = true)
public record OllamaResponse(
        String model,
        String response,
        boolean done
) {
}
```

#### Data Flow

```mermaid
flowchart TD
    A["Step 1: OllamaRequest DTO"]
    B["Step 2: Jackson Serialization"]
    C["Step 3: JSON Request"]
    D["Step 4: Ollama REST API"]
    E["Step 5: JSON Response"]
    F["Step 6: Jackson Deserialization"]
    G["Step 7: OllamaResponse DTO"]
    H["Step 8: Extract Generated Text"]

    A --> B --> C --> D --> E --> F --> G --> H

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,D,F,G tech
```

#### Benefits

- Structured data representation.
- Reduced boilerplate code through Java records.
- Strongly typed request and response contracts.
- Simplified JSON serialization and deserialization.
- Separation of transport data from agent behavior.
- Improved API maintainability.

### 6. Single Responsibility Principle

The Single Responsibility Principle states that
a class should have one reason to change.

The project separates responsibilities into
dedicated application components.

#### Implementation

| Class             | Responsibility                                   |
|-------------------|--------------------------------------------------|
| Application       | Application startup and dependency configuration |
| Agent             | Agent execution contract                         |
| BasicAgent        | Agent execution coordination                     |
| PromptBuilder     | Prompt construction                              |
| LLMClient         | LLM communication contract                       |
| OllamaClient      | Ollama API integration                           |
| OllamaRequest     | Request data representation                      |
| OllamaResponse    | Response data representation                     |
| ApplicationTest   | Application verification                         |
| BasicAgentTest    | Agent behavior verification                      |
| PromptBuilderTest | Prompt construction verification                 |
| OllamaClientTest  | HTTP integration verification                    |

#### Architecture

```mermaid
flowchart TD
    A["Step 1: Application"]
    B["Step 2: BasicAgent"]
    C["Step 3: PromptBuilder"]
    D["Step 4: LLMClient"]
    E["Step 5: OllamaClient"]
    F["Step 6.1: OllamaRequest"]
    G["Step 6.2: OllamaResponse"]

    A --> B
    B --> C
    C -->|Constructed Prompt| B
    B --> D --> E
    E --> F
    E --> G

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D,E,F,G tech
```

#### Benefits

- Clear separation of responsibilities.
- Smaller and more focused classes.
- Improved code readability.
- Independent component testing.
- Reduced impact of implementation changes.
- Improved long-term maintainability.

### Integrated Design Pattern Architecture

```mermaid
flowchart TD
    A["Step 1: Application"]
    B["Step 2: Dependency Injection"]
    C["Step 3: BasicAgent"]
    D["Step 4: PromptBuilder - SRP"]
    E["Step 5: LLMClient - DIP"]
    F["Step 6: Implementation Selection - Strategy"]
    G["Step 7: OllamaClient - Adapter"]
    H["Step 8: OllamaRequest - DTO"]
    I["Step 9: Jackson and Java HttpClient"]
    J["Step 10: Ollama REST API"]
    K["Step 11: OllamaResponse - DTO"]
    L["Step 12: Agent Response"]
    M["Alternative: Test LLMClient"]

    A --> B --> C --> D
    D -->|Constructed Prompt| C
    C --> E --> F --> G --> H --> I --> J
    J --> K --> L
    F -.-> M
    M --> L

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D,E,F,G,H,I,J,K,M tech
```

### Enterprise Engineering Benefits

| Engineering Requirement     | Pattern or Principle              |
|-----------------------------|-----------------------------------|
| Provider independence       | Strategy and Dependency Inversion |
| External system integration | Adapter                           |
| Dependency management       | Dependency Injection              |
| Structured data exchange    | DTO                               |
| Component maintainability   | Single Responsibility             |
| Unit test isolation         | Dependency Injection and Strategy |
| Loose coupling              | Dependency Inversion              |
| Extensibility               | Strategy and Adapter              |
| Separation of concerns      | Single Responsibility             |

### Key Design Differences

| Concept               | Primary Purpose                 |
|-----------------------|---------------------------------|
| Strategy              | Change interchangeable behavior |
| Adapter               | Connect incompatible interfaces |
| Dependency Injection  | Supply dependencies externally  |
| Dependency Inversion  | Depend on abstractions          |
| DTO                   | Transfer structured data        |
| Single Responsibility | Separate class responsibilities |

## Package

```bash
mvn clean package
```

## Project Roadmap

| Version | Milestone                      | Status      |
|---------|--------------------------------|-------------|
| V1.0    | Java Maven Foundation          | Completed   |
| V1.1    | Ollama LLM Client              | Completed   |
| V1.2    | Basic AI Agent                 | In Progress |
| V1.3    | Structured Agent Decisions     | Pending     |
| V1.4    | Tool Interface and Registry    | Pending     |
| V1.5    | Banking Tools                  | Pending     |
| V1.6    | Tool Selection and Execution   | Pending     |
| V1.7    | Agent State and Working Memory | Pending     |
| V1.8    | Autonomous Execution Loop      | Pending     |
| V1.9    | Termination and Guardrails     | Pending     |
| V1.10   | Execution Tracing and Metrics  | Pending     |
| V1.11   | Agent Evaluation               | Pending     |
| V2.0    | Spring Boot REST API and UI    | Pending     |

## Disclaimer

This project is developed exclusively for educational
and learning purposes.

It is not intended for commercial use or production
deployment.

The implementation is a proof of concept (POC) designed
to demonstrate technical concepts, architecture,
design patterns, and engineering practices.

All business data used in this project is synthetic.

