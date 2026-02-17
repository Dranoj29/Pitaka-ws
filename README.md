# Pitaka Web Service 

"Pitaka-ws" is an api use for pitaka application.

## Table of Contents
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Build and Run](#build-and-run)
- [Testing](#testing)

## Prerequisites
  - Java 21
  - Gradle 9.3.0
  - Spring Boot 4.0.2

## Getting Started

  ### Clone the repository:
  ```bash
  git clone https://github.com/Dranoj29/Pitaka-ws.git
  cd Pitaka-ws
  ```

  ### Build the project:
  ```bash
  ./gradlew build
  ```

  ## Build and Run

  To run the application locally:
  ```bash
  ./gradlew bootRun
  ```

  - TO vissualize API using swagger visit visit http://localhost:8080/swagger-ui.html 
  - The service will start on the default port `8080`.
  - To change the port, update the `server.port` property in the `application.properties` file.

  ## Testing

  To run tests, use the following command:
  ```bash
  ./gradlew test
  ```









          
