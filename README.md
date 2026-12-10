# Task API (Java)

A minimal Task REST API built with Spring Boot. Tasks are kept in memory.

## Requirements

- Java 17+
- Maven 3.6+

## Run

```bash
mvn spring-boot:run
```

API runs at http://localhost:8080

## Test

```bash
mvn test
```

## Endpoints

| Method | Path    | Description    |
|--------|---------|----------------|
| GET    | /tasks  | List all tasks |
| POST   | /tasks  | Create a task  |

## Example

```bash
curl -X POST localhost:8080/tasks -H "Content-Type: application/json" -d '{"title":"Buy milk"}'
curl localhost:8080/tasks
```
