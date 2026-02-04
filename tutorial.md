# Microservices "Zero to Hero" Tutorial 🚀

This guide explains how to reproduce the entire architecture we have built so far.

## Phase 1: The Foundation (Service Registry) 📒
**Goal**: Allow services to find each other dynamically without hardcoding IPs.

1.  **Create `registry-service`**:
    *   **Dependencies**: `spring-cloud-starter-netflix-eureka-server`, `spring-boot-starter-actuator` (for health checks).
    *   **Annotation**: Add `@EnableEurekaServer` to main class.
    *   **Config**: `server.port=8761`, `eureka.client.register-with-eureka=false` (it's the server, not a client).

2.  **Make Clients (Student/Course)**:
    *   **Dependencies**: `spring-cloud-starter-netflix-eureka-client`.
    *   **Config**: `eureka.client.service-url.defaultZone=http://registry-service:8761/eureka`. (Use `localhost` for local dev).

## Phase 2: Communication (Feign) 📞
**Goal**: Call another service purely by its name.

1.  **Dependency**: Add `spring-cloud-starter-openfeign` to `course-service`.
2.  **Enable**: Add `@EnableFeignClients` to main class.
3.  **Client Interface**:
    ```java
    // NO URL! Just the service name.
    @FeignClient(name = "student-service")
    public interface StudentClient {
        @GetMapping("/student")
        String getAllStudents();
    }
    ```

## Phase 3: The Entry Point (API Gateway) 🚪
**Goal**: One URL to rule them all.

1.  **Create `gateway-service`**:
    *   **Critical**: Use `spring-cloud-starter-gateway`. **DO NOT** use `spring-boot-starter-web` (it will crash).
    *   **Config**: `spring.cloud.gateway.discovery.locator.enabled=true`. This magically creates routes for every service in Eureka.

2.  **Accessing**:
    *   URL: `http://localhost:8181/student-service/student`
    *   Structure: `Gateway:Port` + `/Service-Name` + `/Endpoint`

## Phase 4: Orchestration (Docker Compose) 🐳
**Goal**: Start everything in the right order.

1.  **The "Race Condition" Fix**:
    *   Services die if they try to call Eureka before it's ready.
    *   **Fix**: Add a `healthcheck` to `registry-service` (ping `/actuator/health`).
    *   **Fix**: Add `depends_on: condition: service_healthy` to all other services.

## Architecture Diagram

```mermaid
graph TD
    User((User))
    Gateway[Gateway Service :8181]
    Registry[Eureka Registry :8761]
    Student[Student Service :8888]
    Course[Course Service :8889]

    User -->|Calls /student-service/student| Gateway
    Gateway -->|1. Where is student-service?| Registry
    Registry -->|2. It's at 172.18.x.x| Gateway
    Gateway -->|3. Forwards Request| Student
    
    Course -.->|Feign Call| Student
    Course -->|Where is student-service?| Registry
```
