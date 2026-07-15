# Apache Camel Quarkus and LangChain4j with Ollama

This project demonstrates how to integrate **Apache Camel Quarkus** with **LangChain4j** to build a chat application powered by **Ollama**.

## Overview

The application provides a simple chat interface where users can send messages to an LLM (Large Language Model) hosted on an Ollama server. It uses:
- **Quarkus** as the underlying Java framework.
- **Apache Camel** for routing and integration.
- **LangChain4j** (via the Camel LangChain4j component) to interact with Ollama.
- **Ollama** as the local LLM runner (via `quarkus-langchain4j-ollama`).

## Prerequisites

- **Java 21** or higher.
- **Maven 3.9.x** or higher.
- **Ollama** installed and running.
  - Download from [ollama.com](https://ollama.com/).
  - Pull the model used in this project: `ollama pull qwen2.5:7b` (or update `application.properties` to use your preferred model).
  - Ensure your Ollama server is accessible (see `base-url` in Configuration).

## Configuration

The configuration is located in `src/main/resources/application.properties`.

Key properties:
- `quarkus.langchain4j.ollama.base-url`: The URL where your Ollama instance is running (default: `http://192.168.8.140:11434`).
- `quarkus.langchain4j.ollama.chat-model.model-id`: The model ID to use (default: `qwen2.5:7b`).
- `quarkus.langchain4j.ollama.log-requests`: Enable request logging (default: `true`).
- `quarkus.langchain4j.ollama.log-responses`: Enable response logging (default: `true`).

## Running the Application

### Development Mode

Run the following command to start the application in dev mode:

```shell
mvn quarkus:dev
```

Once started, you can access:
- **Chat UI**: [http://localhost:8080/index.html](http://localhost:8080/index.html)
- **Dev UI**: [http://localhost:8080/q/dev/](http://localhost:8080/q/dev/)

### REST API

You can also interact with the chat via `POST` request:

```shell
curl -X POST http://localhost:8080/chat \
     -H "Content-Type: application/json" \
     -d '{"message": "What is Apache Camel?"}'
```

The response will be a JSON containing the LLM's answer:

```json
{"message": "Apache Camel is an open-source integration framework..."}
```

## Building

### JVM Bundle

To build a runnable JAR:

```shell
mvn package
```

### Native Executable

To build a native executable (requires GraalVM):

```shell
mvn package -Dnative
```

## Project Structure

- `ChatMessage.java`: POJO for the chat message.
- `ChatResource.java`: JAX-RS resource providing the `/chat` endpoint.
- `ChatRoute.java`: Camel RouteBuilder defining the integration logic and the `langchain4j-chat` component.
- `index.html`: A simple web-based chat interface.
- `application.properties`: Configuration for Ollama and Camel.
