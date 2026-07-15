# Apache Camel Quarkus and LangChain4j with Ollama

This project demonstrates how to integrate **Apache Camel Quarkus** with **LangChain4j** to build a chat application powered by **Ollama**. It features a specialized assistant configured to respond concisely in Indonesian.

## Overview

The application provides a RESTful chat interface where users can send messages to a Large Language Model (LLM) hosted on an Ollama server. 

Key technologies used:
- **Quarkus 3.37.2**: The underlying Java framework.
- **Apache Camel Quarkus**: For routing and integration.
- **LangChain4j**: To interact with the LLM via the Camel LangChain4j component.
- **Ollama**: Local LLM runner using the `quarkus-langchain4j-ollama` extension.
- **Java 21**: The project's target runtime.

## Assistant Persona

The assistant is configured in `ChatRoute.java` with the following system prompt:
- Always answer in **Indonesian Language**.
- Always answer in a **concise** manner.

## Prerequisites

- **Java 21** or higher.
- **Maven 3.9.x** or higher.
- **Ollama** installed and running.
  - Download from [ollama.com](https://ollama.com/).
  - Pull the model used: `ollama pull qwen2.5:7b`.
  - Ensure the Ollama server is accessible at the configured URL.

## Configuration

Configuration is located in `src/main/resources/application.properties`.

| Property | Description | Default Value |
|----------|-------------|---------------|
| `quarkus.langchain4j.ollama.base-url` | Ollama instance URL | `http://192.168.8.140:11434` |
| `quarkus.langchain4j.ollama.chat-model.model-id` | LLM Model ID | `qwen2.5:7b` |
| `quarkus.langchain4j.ollama.log-requests` | Enable request logging | `true` |
| `quarkus.langchain4j.ollama.log-responses` | Enable response logging | `true` |

## Running the Application

### Development Mode

Start the application in dev mode:

```shell
mvn quarkus:dev
```

- **Chat UI**: [http://localhost:8080/index.html](http://localhost:8080/index.html)
- **Dev UI**: [http://localhost:8080/q/dev/](http://localhost:8080/q/dev/)

### REST API Usage

You can interact with the chat via `POST` request:

```shell
curl -X POST http://localhost:8080/chat \
     -H "Content-Type: application/json" \
     -d '{"message": "Apa itu Apache Camel?"}'
```

**Example Response:**
```json
{"message": "Apache Camel adalah framework integrasi open-source berbasis aturan."}
```

## Building

### JVM Bundle
```shell
mvn package
```

### Native Executable
```shell
mvn package -Dnative
```

## Project Structure

- `com.edw.model.ChatMessage`: Data model for messages.
- `com.edw.resource.ChatResource`: JAX-RS endpoint providing `/chat`.
- `com.edw.route.ChatRoute`: Camel route defining the LLM interaction logic and system prompt.
- `src/main/resources/META-INF/resources/index.html`: Web interface for the chat.
