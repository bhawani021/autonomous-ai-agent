# Autonomous AI Agent from Scratch

A native Java implementation of an autonomous AI agent
using Ollama, Java HttpClient, structured decisions,
dynamic tool execution, working memory and guardrails.

The project incrementally introduces these capabilities
through independently testable implementation milestones.

## Project Information

| Property            | Value         |
|---------------------|---------------|
| Project ID          | P046          |
| Current milestone   | V1.3          |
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
    C["Step 3: StructuredAgent"]
    D["Step 4: StructuredPromptBuilder"]
    E["Step 5: LLMClient"]
    F["Step 6: OllamaClient"]
    G["Step 7: Java HttpClient"]
    H["Step 8: Ollama Runtime"]
    I["Step 9: JSON Response"]
    J["Step 10: AgentDecisionParser"]
    K{"Step 11: Validate Decision"}
    L["Step 12A: CALL_TOOL"]
    M["Step 12B: FINAL_ANSWER"]
    N["Step 12C: Reject Decision"]

    A --> B --> C --> D
    D -->|Structured Prompt| C
    C --> E --> F --> G --> H --> I --> J --> K
    K -->|Tool required| L
    K -->|Final response| M
    K -->|Invalid| N

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,D,E,F,G,H,J,K tech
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

Status: Completed and verified.

## V1.3 — Structured Agent Decisions

- StructuredAgent implementation
- StructuredPromptBuilder
- AgentAction enum
- AgentDecision record
- AgentDecisionParser
- Ollama JSON output mode
- JSON deserialization using Jackson
- Action-specific decision validation
- CALL_TOOL and FINAL_ANSWER decisions
- Fail-fast handling of invalid decisions
- Backward-compatible OllamaClient constructors
- Independent structured agent tests

Status: Implementation provided; verification pending.

## Structured Decision Model

The agent returns one of two supported actions.

| Action       | Purpose                                           |
|--------------|---------------------------------------------------|
| CALL_TOOL    | Propose a tool to retrieve additional information |
| FINAL_ANSWER | Return a final response                           |

### CALL_TOOL Example

```json
{
  "action": "CALL_TOOL",
  "toolName": "get_account_balance",
  "toolInput": {
    "customerId": "C1001"
  },
  "finalAnswer": null
}
```

### FINAL_ANSWER Example

```json
{
  "action": "FINAL_ANSWER",
  "toolName": null,
  "toolInput": null,
  "finalAnswer": "Analysis completed."
}
```

Tool decisions are proposed but not executed in V1.3.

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
    │   │   │   ├── BasicAgent.java
    │   │   │   ├── StructuredAgent.java
    │   │   │   ├── AgentAction.java
    │   │   │   ├── AgentDecision.java
    │   │   │   └── AgentDecisionParser.java
    │   │   ├── prompt/
    │   │   │   ├── PromptBuilder.java
    │   │   │   └── StructuredPromptBuilder.java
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
        │   │   ├── BasicAgentTest.java
        │   │   ├── StructuredAgentTest.java
        │   │   └── AgentDecisionParserTest.java
        │   ├── prompt/
        │   │   ├── PromptBuilderTest.java
        │   │   └── StructuredPromptBuilderTest.java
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

### Test Coverage Summary

| Test Class                  | Tests |
|-----------------------------|------:|
| ApplicationTest             |     3 |
| OllamaClientTest            |     4 |
| BasicAgentTest              |     3 |
| PromptBuilderTest           |     2 |
| AgentDecisionParserTest     |     9 |
| StructuredPromptBuilderTest |     3 |
| StructuredAgentTest         |     3 |
| Total                       |    27 |

Expected:

```text
Tests run: 27, Failures: 0, Errors: 0, Skipped: 0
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

## Run Structured Agent Demo

```bash
mvn clean compile exec:java \
  -Dexec.mainClass=com.ai.agent.Application \
  -Dexec.args="--structured-agent"
```

## Agent Execution Flow

```mermaid
sequenceDiagram
    participant A as Application
    participant S as StructuredAgent
    participant P as StructuredPromptBuilder
    participant L as OllamaClient
    participant O as Ollama
    participant D as AgentDecisionParser

    A->>S: Step 1: execute(goal)
    S->>P: Step 2: Construct structured prompt
    P-->>S: Step 3: Return prompt
    S->>L: Step 4: generate(prompt)
    L->>O: Step 5: HTTP request with JSON mode
    O-->>L: Step 6: JSON API response
    L-->>S: Step 7: Decision JSON string
    S->>D: Step 8: parse(response)
    D->>D: Step 9: Deserialize and validate
    alt Valid decision
        D-->>S: Step 10A: AgentDecision
        S-->>A: Step 11A: Structured decision
    else Invalid decision
        D-->>S: Step 10B: Exception
        S-->>A: Step 11B: Propagate exception
    end
```

## Business Use Case

Analyze synthetic banking transactions for customer
C1001 and identify potentially unusual spending.

The structured agent can also propose retrieving
customer account balances or recent transactions.

Example user goal:

Retrieve the current account balance for customer C1001.

The agent generates a structured CALL_TOOL decision
containing the proposed tool name and input parameters.

The agent does not execute the proposed tool in V1.3.

The agent provides informational analysis only.
It does not access real customer accounts or execute
financial transactions.

## Decision Validation

| Validation                | Expected Behavior   |
|---------------------------|---------------------|
| Invalid JSON              | Reject              |
| Unknown action            | Reject              |
| Missing action            | Reject              |
| Missing tool name         | Reject CALL_TOOL    |
| Missing tool input        | Reject CALL_TOOL    |
| Missing final answer      | Reject FINAL_ANSWER |
| Conflicting action fields | Reject              |
| Valid CALL_TOOL           | Accept decision     |
| Valid FINAL_ANSWER        | Accept decision     |

Tool registry validation, parameter schema validation
and execution authorization are not implemented yet.

## Design Patterns and Principles

The project applies established software design patterns
and SOLID principles to achieve loose coupling,
maintainability, extensibility, modularity and testability.

### Design Pattern Summary

| Pattern or Principle   | Classification            | Implementation                                       |
|------------------------|---------------------------|------------------------------------------------------|
| Strategy               | Behavioral Design Pattern | Agent and LLMClient abstractions                     |
| Adapter                | Structural Design Pattern | OllamaClient                                         |
| Dependency Injection   | Design Technique          | BasicAgent and StructuredAgent constructors          |
| Dependency Inversion   | SOLID Principle           | Dependency on LLMClient abstraction                  |
| DTO                    | Data Transfer Pattern     | OllamaRequest, OllamaResponse and AgentDecision      |
| Single Responsibility  | SOLID Principle           | Dedicated components                                 |
| Separation of Concerns | Design Principle          | Prompt generation, inference and decision processing |
| Fail-Fast              | Design Principle          | AgentDecisionParser validation                       |

### 1. Strategy Design Pattern

The Strategy pattern enables interchangeable implementations
of a behavior without modifying the consuming application.

The LLMClient interface defines a common contract for
different LLM provider implementations.

#### Implementation

- Strategy interface: LLMClient
- Concrete strategy: OllamaClient
- Alternative strategy: Lambda-based test LLMClient
- Consumers: BasicAgent and StructuredAgent

```java
public interface LLMClient {

    String generate(String prompt) throws Exception;
}
```

Both agent implementations depend on the common
LLMClient interface.

```java
private final LLMClient llmClient;
```

During unit testing, the actual LLM provider is replaced
with a lightweight test implementation.

```java
LLMClient llmClient = prompt -> "Agent Response";
```

A structured agent test implementation can return
a predefined JSON decision.

```java
LLMClient llmClient = prompt -> """
        {
            "action": "FINAL_ANSWER",
            "toolName": null,
            "toolInput": null,
            "finalAnswer": "Completed"
        }
        """;
```

#### Architecture

```mermaid
flowchart TD
    A["Step 1A: BasicAgent"]
    B["Step 1B: StructuredAgent"]
    C["Step 2: LLMClient Interface"]
    D["Step 3A: OllamaClient"]
    E["Step 3B: Test LLMClient"]
    F["Step 3C: Future LLM Providers"]

    A --> C
    B --> C
    C --> D
    C --> E
    C -.-> F

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D,E tech
```

#### Benefits

- Interchangeable LLM implementations.
- Reduced provider coupling.
- Easier unit testing.
- Extensibility for future LLM providers.
- No modification to agent logic when replacing
  providers that satisfy the same contract.

Currently, Ollama is the only implemented live LLM
provider.

The Agent interface supports string-returning agents.
StructuredAgent currently has a separate typed contract.

### 2. Adapter Design Pattern

The Adapter pattern enables communication between
components with incompatible interfaces.

OllamaClient adapts the external Ollama REST API
to the internal LLMClient interface.

#### Implementation

| Adapter Component | Project Implementation         |
|-------------------|--------------------------------|
| Client            | BasicAgent and StructuredAgent |
| Target Interface  | LLMClient                      |
| Adapter           | OllamaClient                   |
| Adaptee           | Ollama REST API                |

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
- Supporting optional JSON output mode.

V1.3 introduces a configurable output format.

```java
LLMClient llmClient = new OllamaClient(
        "http://localhost:11434",
        "llama3.2:3b",
        "json"
);
```

The adapter converts the configured format into
the corresponding Ollama API request field.

#### Architecture

```mermaid
flowchart TD
    A["Step 1: Agent"]
    B["Step 2: LLMClient"]
    C["Step 3: OllamaClient Adapter"]
    D["Step 4: Configure Output Format"]
    E["Step 5: Jackson Serialization"]
    F["Step 6: Java HttpClient"]
    G["Step 7: Ollama REST API"]
    H["Step 8: Jackson Deserialization"]
    I["Step 9: Generated Response"]

    A --> B --> C --> D --> E --> F --> G
    G --> H --> I

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D,E,F,G,H tech
```

#### Benefits

- Encapsulation of external API complexity.
- Separation of agent logic from HTTP communication.
- Provider-specific integration isolation.
- Simplified application interfaces.
- Backward-compatible API configuration.
- Improved maintainability.

### 3. Dependency Injection

Dependency Injection is a design technique in which
dependencies are supplied externally rather than
created internally by the consuming class.

The project uses manual constructor-based dependency
injection without requiring a dependency injection
framework.

#### BasicAgent Implementation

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

#### StructuredAgent Implementation

```java
public StructuredAgent(
        LLMClient llmClient,
        StructuredPromptBuilder promptBuilder,
        AgentDecisionParser decisionParser
) {
    this.llmClient = llmClient;
    this.promptBuilder = promptBuilder;
    this.decisionParser = decisionParser;
}
```

Application.java creates and injects the dependencies.

#### Architecture

```mermaid
flowchart TD
    A["Step 1: Application"]
    B["Step 2.1: Create LLMClient"]
    C["Step 2.2: Create StructuredPromptBuilder"]
    D["Step 2.3: Create AgentDecisionParser"]
    E["Step 3: StructuredAgent Constructor"]
    F["Step 4: Agent Execution"]

    A --> B
    A --> C
    A --> D
    B --> E
    C --> E
    D --> E
    E --> F

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D,E tech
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

| Component       | Responsibility                           |
|-----------------|------------------------------------------|
| BasicAgent      | High-level agent execution               |
| StructuredAgent | High-level structured decision execution |
| LLMClient       | Provider-independent abstraction         |
| OllamaClient    | Low-level provider integration           |

```java
private final LLMClient llmClient;
```

Both agents depend on LLMClient rather than directly
depending on OllamaClient.

OllamaClient implements the same abstraction.

#### Architecture

```mermaid
flowchart BT
    A["Step 1A: BasicAgent"]
    B["Step 1B: StructuredAgent"]
    C["Step 1C: OllamaClient"]
    D["Step 2: LLMClient Abstraction"]

    A -->|Depends on| D
    B -->|Depends on| D
    C -->|Implements| D

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D tech
```

#### Benefits

- Reduced dependency on concrete LLM implementations.
- Improved architectural flexibility.
- Easier provider substitution.
- Improved maintainability and testability.
- Separation of agent behavior from infrastructure.

Prompt builders and the decision parser are currently
concrete injected dependencies. The LLM boundary is
the primary implementation of Dependency Inversion.

### 5. Data Transfer Object (DTO)

The DTO pattern is used to transfer structured
data between application components and external
systems.

Java records are used to represent Ollama API
request and response data.

V1.3 extends this approach to agent decisions.

#### Request DTO

```java

@JsonInclude(JsonInclude.Include.NON_NULL)
public record OllamaRequest(
        String model,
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
```

The format field supports optional JSON output mode.

The overloaded constructor preserves compatibility
with previous milestones.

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

#### Agent Decision DTO

```java
public record AgentDecision(
        AgentAction action,
        String toolName,
        Map<String, Object> toolInput,
        String finalAnswer
) {
}
```

The AgentAction enum restricts the supported action
values.

```java
public enum AgentAction {
    CALL_TOOL,
    FINAL_ANSWER
}
```

#### Data Flow

```mermaid
flowchart TD
    A["Step 1: OllamaRequest DTO"]
    B["Step 2: Jackson Serialization"]
    C["Step 3: JSON Request"]
    D["Step 4: Ollama REST API"]
    E["Step 5: JSON API Response"]
    F["Step 6: Jackson Deserialization"]
    G["Step 7: OllamaResponse DTO"]
    H["Step 8: Extract Decision JSON"]
    I["Step 9: AgentDecisionParser"]
    J["Step 10: AgentDecision DTO"]
    K["Step 11: Validate Decision"]

    A --> B --> C --> D --> E --> F --> G
    G --> H --> I --> J --> K

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,D,F,G,I,J,K tech
```

#### Benefits

- Structured data representation.
- Reduced boilerplate through Java records.
- Strongly typed request and response fields.
- Simplified JSON serialization and deserialization.
- Separation of transport data from agent behavior.
- Programmatic processing of agent decisions.
- Improved API maintainability.

Java records provide shallow immutability.
The toolInput map is not inherently immutable.

### 6. Single Responsibility Principle

The Single Responsibility Principle states that
a class should have one reason to change.

The project separates responsibilities into
dedicated application components.

#### Implementation

| Class                       | Responsibility                         |
|-----------------------------|----------------------------------------|
| Application                 | Startup and dependency configuration   |
| Agent                       | String-based agent execution contract  |
| BasicAgent                  | Basic agent execution coordination     |
| StructuredAgent             | Structured decision coordination       |
| AgentAction                 | Supported action definitions           |
| AgentDecision               | Structured decision data               |
| AgentDecisionParser         | Decision decoding and validation       |
| PromptBuilder               | Basic prompt construction              |
| StructuredPromptBuilder     | Structured prompt construction         |
| LLMClient                   | LLM communication contract             |
| OllamaClient                | Ollama API integration                 |
| OllamaRequest               | Request data representation            |
| OllamaResponse              | Response data representation           |
| ApplicationTest             | Application verification               |
| BasicAgentTest              | Basic agent behavior verification      |
| StructuredAgentTest         | Structured agent behavior verification |
| AgentDecisionParserTest     | Decision parsing verification          |
| PromptBuilderTest           | Basic prompt verification              |
| StructuredPromptBuilderTest | Structured prompt verification         |
| OllamaClientTest            | HTTP integration verification          |

#### Architecture

```mermaid
flowchart TD
    A["Step 1: Application"]
    B["Step 2: StructuredAgent"]
    C["Step 3: StructuredPromptBuilder"]
    D["Step 4: LLMClient"]
    E["Step 5: OllamaClient"]
    F["Step 6.1: OllamaRequest"]
    G["Step 6.2: OllamaResponse"]
    H["Step 7: AgentDecisionParser"]
    I["Step 8: AgentDecision"]

    A --> B
    B --> C
    C -->|Constructed Prompt| B
    B --> D --> E
    E --> F
    E --> G
    E -->|Generated Text| B
    B --> H --> I

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D,E,F,G,H,I tech
```

#### Benefits

- Clear separation of responsibilities.
- Smaller and more focused classes.
- Improved code readability.
- Independent component testing.
- Reduced impact of implementation changes.
- Improved long-term maintainability.

Decision parsing and validation are currently grouped
as one cohesive responsibility. They may be separated
when validation rules become more complex.

### 7. Separation of Concerns

Separation of Concerns is a software design principle
that divides an application into distinct functional
concerns.

The structured agent separates prompt construction,
LLM communication, decision parsing and validation.

#### Implementation

```java
public AgentDecision execute(String goal)
        throws Exception {

    String prompt = promptBuilder.build(goal);

    String response = llmClient.generate(prompt);

    return decisionParser.parse(response);
}
```

StructuredAgent coordinates these operations without
implementing their internal details.

| Concern                         | Component               |
|---------------------------------|-------------------------|
| Prompt construction             | StructuredPromptBuilder |
| LLM communication               | LLMClient               |
| HTTP integration                | OllamaClient            |
| JSON processing                 | Jackson                 |
| Decision parsing and validation | AgentDecisionParser     |
| Decision representation         | AgentDecision           |
| Execution coordination          | StructuredAgent         |

#### Architecture

```mermaid
flowchart TD
    A["Step 1: User Goal"]
    B["Step 2: Prompt Construction"]
    C["Step 3: LLM Communication"]
    D["Step 4: JSON Response"]
    E["Step 5: Decision Parsing"]
    F["Step 6: Decision Validation"]
    G["Step 7: Structured Decision"]

    A --> B --> C --> D --> E --> F --> G

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,E,F,G tech
```

#### Benefits

- Independent component evolution.
- Simplified debugging.
- Improved modularity.
- Reduced implementation coupling.
- Independent testing of each concern.

### 8. Fail-Fast Principle

The Fail-Fast principle identifies invalid application
states immediately instead of allowing them to
propagate through the system.

AgentDecisionParser rejects malformed or inconsistent
decisions before downstream processing.

#### Implementation

```java
if(decision ==null||decision.

action() ==null){
        throw new

IllegalArgumentException(
            "Agent action is required"
);
}
```

Additional action-specific validation ensures that
CALL_TOOL and FINAL_ANSWER decisions contain the
required fields and do not contain conflicting fields.

#### Architecture

```mermaid
flowchart TD
    A["Step 1: Generated Decision JSON"]
    B["Step 2: Deserialize JSON"]
    C{"Step 3: Valid Decision?"}
    D["Step 4A: Return AgentDecision"]
    E["Step 4B: Throw Exception"]
    F["Step 5A: Continue Processing"]
    G["Step 5B: Stop Processing"]

    A --> B --> C
    C -->|Yes| D --> F
    C -->|No| E --> G

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class B,C,D,E tech
```

#### Benefits

- Early detection of invalid decisions.
- Prevention of malformed downstream requests.
- Improved debugging.
- Predictable error handling.
- Foundation for future tool execution guardrails.

Current validation checks structural consistency.
It does not establish tool authorization, tool existence
or business-level correctness.

### Integrated Design Pattern Architecture

```mermaid
flowchart TD
    A["Step 1: Application"]
    B["Step 2: Dependency Injection"]
    C["Step 3: StructuredAgent"]
    D["Step 4: StructuredPromptBuilder - SRP"]
    E["Step 5: LLMClient - DIP"]
    F["Step 6A: OllamaClient - Strategy and Adapter"]
    G["Step 7A: OllamaRequest - DTO"]
    H["Step 8A: Jackson and Java HttpClient"]
    I["Step 9A: Ollama REST API"]
    J["Step 10A: OllamaResponse - DTO"]
    T["Step 6B: Test LLMClient"]
    K["Step 11: AgentDecisionParser - SRP"]
    L["Step 12: AgentDecision - DTO"]
    M{"Step 13: Validate - Fail-Fast"}
    N["Step 14A: Return Decision"]
    O["Step 14B: Reject Decision"]

    A --> B --> C --> D
    D -->|Constructed Prompt| C
    C --> E
    E --> F --> G --> H --> I --> J
    J --> K
    E -.-> T
    T --> K
    K --> L --> M
    M -->|Valid| N
    M -->|Invalid| O

    classDef tech fill:#fff3e0,stroke:#f57c00,color:#9a3412
    class A,B,C,D,E,F,G,H,I,J,K,L,M,T tech
```

The test or live LLM implementation is selected through
constructor injection, not dynamic runtime routing.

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
| Modular execution           | Separation of Concerns            |
| Early decision validation   | Fail-Fast                         |
| Machine-readable decisions  | DTO and structured output         |

### Key Design Differences

| Concept                | Primary Purpose                   |
|------------------------|-----------------------------------|
| Strategy               | Change interchangeable behavior   |
| Adapter                | Connect incompatible interfaces   |
| Dependency Injection   | Supply dependencies externally    |
| Dependency Inversion   | Depend on abstractions            |
| DTO                    | Transfer structured data          |
| Single Responsibility  | Separate class responsibilities   |
| Separation of Concerns | Separate functional concerns      |
| Fail-Fast              | Reject invalid states immediately |

## Package

```bash
mvn clean package
```

## Project Roadmap

| Version | Milestone                      | Status      |
|---------|--------------------------------|-------------|
| V1.0    | Java Maven Foundation          | Completed   |
| V1.1    | Ollama LLM Client              | Completed   |
| V1.2    | Basic AI Agent                 | Completed   |
| V1.3    | Structured Agent Decisions     | In Progress |
| V1.4    | Tool Interface and Registry    | Pending     |
| V1.5    | Banking Tools                  | Pending     |
| V1.6    | Tool Selection and Execution   | Pending     |
| V1.7    | Agent State and Working Memory | Pending     |
| V1.8    | Autonomous Execution Loop      | Pending     |
| V1.9    | Termination and Guardrails     | Pending     |
| V1.10   | Execution Tracing and Metrics  | Pending     |
| V1.11   | Agent Evaluation               | Pending     |
| V2.0    | Spring Boot REST API and UI    | Pending     |

## Current Limitations

- Single implemented live LLM provider.
- Synchronous HTTP communication.
- Non-streaming responses.
- Single-turn agent execution.
- JSON mode does not guarantee semantic correctness.
- No JSON Schema constrained generation.
- No tool registry or tool execution.
- No tool parameter schema validation.
- No tool authorization.
- No deterministic financial calculations.
- No working memory.
- No autonomous execution loop.
- No automatic decision correction or retry.
- No enforced enterprise security controls.
- Prompt instructions are not security controls.
- Local learning implementation, not production-ready.

## Disclaimer

This project is developed exclusively for educational
and learning purposes.

It is not intended for commercial use or production
deployment.

The implementation is a proof of concept (POC) designed
to demonstrate technical concepts, architecture,
design patterns, and engineering practices.

All business data used in this project is synthetic.
