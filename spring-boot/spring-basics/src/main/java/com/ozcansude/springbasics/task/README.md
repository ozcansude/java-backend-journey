# Task Management REST API

## Overview

This is a Task Management REST API that I developed using Java and Spring Boot as part of my backend development journey.

The main purpose of this project was to improve my understanding of Spring Boot, layered architecture, REST API development, and testing.

While developing this project, I reinforced my existing knowledge of Spring Boot and learned new concepts such as Mockito, MockMvc, and Global Exception Handling.

## Technologies Used

- Java
- Spring Boot
- Spring Web MVC
- Maven
- Jakarta Bean Validation
- JUnit 5
- Mockito
- MockMvc

## Features

- Create, retrieve, update, and delete tasks.
- Automatically generate unique task IDs within the running application.
- Update task status independently.
- Filter tasks by status.
- Validate incoming requests.
- Handle exceptions globally.
- Return structured JSON responses.
- Test repository, service, and controller layers separately.

## Project Architecture

The project follows a layered architecture to separate responsibilities and make the application easier to maintain and test.

### Controller Layer

Handles incoming HTTP requests, validates request bodies, communicates with the service layer, and returns appropriate HTTP responses using `ResponseEntity`.

### Service Layer

Contains the business logic of the application. It manages task operations, generates IDs, performs business rule validations, and converts Task objects into response DTOs.

### Repository Layer

Handles data storage and retrieval operations using an in-memory `HashMap`.

### Model Layer

Contains the `Task` class and the `TaskStatus` enum.

A task has four fields:

- ID
- Title
- Description
- Status

Available task statuses:

- `TODO`
- `IN_PROGRESS`
- `COMPLETED`

Every newly created task has the `TODO` status by default.

### DTO Layer

Java Records are used to create Data Transfer Objects.

- `TaskRequestDTO`: Represents incoming request data.
- `TaskResponseDTO`: Represents the data returned to the client.
- `ErrorResponseDTO`: Provides a consistent structure for error responses.

Using DTOs helps separate the internal model from the API request and response structures.

## Project Structure

```text
task/
├── controller/
│   └── TaskController.java
├── service/
│   └── TaskService.java
├── repository/
│   └── TaskRepository.java
├── model/
│   ├── Task.java
│   └── TaskStatus.java
├── dto/
│   ├── TaskRequestDTO.java
│   ├── TaskResponseDTO.java
│   └── ErrorResponseDTO.java
└── exception/
    ├── GlobalExceptionHandler.java
    └── TaskNotFoundException.java
```

## REST API Endpoints

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | `/tasks` | Get all tasks | 200 OK |
| GET | `/tasks/{id}` | Get a task by ID | 200 OK |
| POST | `/tasks` | Create a new task | 201 Created |
| PUT | `/tasks/{id}` | Update an existing task | 200 OK |
| DELETE | `/tasks/{id}` | Delete a task | 204 No Content |
| PATCH | `/tasks/{id}/status` | Update task status | 200 OK |
| GET | `/tasks/filter/status` | Filter tasks by status | 200 OK |

## Example Requests and Responses

### Create a Task

**Request**

```http
POST /tasks
Content-Type: application/json
```

```json
{
    "title": "Learn Spring Boot",
    "description": "Practice REST API development"
}
```

**Response — 201 Created**

```json
{
    "id": 1,
    "title": "Learn Spring Boot",
    "description": "Practice REST API development",
    "status": "TODO"
}
```

### Update Task Status

**Request**

```http
PATCH /tasks/1/status?status=IN_PROGRESS
```

**Response — 200 OK**

```json
{
    "id": 1,
    "title": "Learn Spring Boot",
    "description": "Practice REST API development",
    "status": "IN_PROGRESS"
}
```

### Filter Tasks by Status

```http
GET /tasks/filter/status?status=TODO
```

If no status parameter is provided, the endpoint returns all tasks.

## Validation

Jakarta Bean Validation is used to validate incoming request data.

- `@Valid` triggers validation in the controller layer.
- `@NotBlank` prevents null, empty, or whitespace-only titles.
- `@Size` limits the title to 100 characters and the description to 500 characters.

The service layer also checks whether the task title is valid to protect the business rule when the service is called directly.

Invalid request bodies return a `400 Bad Request` response.

## Global Exception Handling

One of the new concepts I learned in this project was Global Exception Handling.

I used `@RestControllerAdvice` and `@ExceptionHandler` to handle exceptions in a centralized way instead of handling them separately in each controller method.

The application uses a custom `TaskNotFoundException` to handle cases where a requested task does not exist.

### Example Error Response

```http
GET /tasks/99
```

**Response — 404 Not Found**

```json
{
    "status": 404,
    "message": "Task not found with ID: 99",
    "timestamp": "2026-12-07T21:00:00"
}
```

The `ErrorResponseDTO` provides a consistent error response format containing the HTTP status code, error message, and timestamp.

This makes errors easier to understand and allows clients to handle API errors more consistently.

## Data Storage

This project uses a `HashMap<Long, Task>` as an in-memory data storage solution.

⭐️`AtomicLong` is used to generate task IDs safely⭐ when multiple requests generate IDs at the same time.

Since this is a learning project, no database integration was implemented. All stored tasks are lost when the application restarts.

The repository itself is not thread-safe and is not designed for production use.

## Testing

Testing was one of the main learning objectives of this project.

I created separate test classes for the repository, service, and controller layers to understand how different parts of an application can be tested independently.

### Repository Tests

Repository tests were written using JUnit 5.

These tests cover scenarios such as:

- Adding and retrieving tasks.
- Preventing duplicate IDs.
- Updating and deleting tasks.
- Handling non-existing tasks.
- Returning empty and populated task lists.

I used `@BeforeEach` to create a fresh repository before each test and prevent tests from affecting each other.

### Service Tests

I learned Mockito while writing the service tests.

Instead of using the real repository, I created a mock repository to test the service layer independently.

Some of the Mockito concepts I practiced include:

- `@Mock`
- `@InjectMocks`
- `@ExtendWith(MockitoExtension.class)`
- `when()` and `thenReturn()`
- `thenAnswer()`
- `verify()`
- `never()`
- `any()`
- `eq()`

I also learned the difference between checking a method's return value and verifying its interactions with dependencies.

For example, I used `verify()` with `never()` to ensure that an invalid task is not sent to the repository for storage.

I practiced using `eq()` together with `any()` when matching multiple method arguments.

### Controller Tests

I learned how to test REST API endpoints using MockMvc.

I used `@WebMvcTest` to focus on the web layer and `@MockitoBean` to replace the real service with a mock service.

During controller testing, I practiced:

- Simulating HTTP requests.
- Sending JSON request bodies.
- Setting request content types.
- Verifying HTTP status codes.
- Checking JSON responses using `jsonPath()`.
- Testing request validation.
- Testing exception handling.

These tests helped me understand how to test controller behavior without executing the real business logic or starting an external HTTP server.

### Running the Tests

``````Navigate to the spring-basics directory before running the following command.``````

```bash
mvn test
```

## Getting Started

### Prerequisites

- Java Development Kit compatible with the project's Maven configuration
- Maven

### Running the Application

Navigate to the Spring Boot project directory and run:

```bash
mvn spring-boot:run
```

The application is available at the default Spring Boot address unless configured otherwise:

```text
http://localhost:8080
```

## What I Learned

During this project, I improved my understanding of:

- Layered architecture and separation of concerns.
- Dependency injection and constructor injection.
- REST API design and HTTP status codes.
- DTOs and model-to-DTO mapping.
- Java Records, Streams, and method references.
- Request validation using Jakarta Bean Validation.
- Custom exceptions and Global Exception Handling.
- Structured API error responses.
- Unit testing with JUnit 5.
- Mocking dependencies with Mockito.
- Stubbing, argument matching, and method verification.
- Controller testing with MockMvc.
- Testing different application layers independently.

This project helped me understand not only how to develop a REST API but also how to validate, maintain, and test its different layers.

---

This project is part of my Java Backend Development Journey and was developed for learning and practical experience.