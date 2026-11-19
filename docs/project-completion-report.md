# Project completion report

Status: **runnable system complete and live verified**. A repeatable automated integration suite remains a follow-up.

## Applications and build

Four independent Maven Spring Boot applications are present: Eureka Server (8761), Student Service (8081), Teacher Service (8082), and Department Service (8083). They use Azul Java 8 (`1.8.0_512`), Spring Boot 2.7.18, Spring Cloud BOM 2021.0.9, Springdoc 1.8.0, Resilience4j 1.7.1, and the Spring Boot managed Flyway version plus its MySQL support module. Each application passed `mvn clean package`.

## Database verification

The three independent MySQL databases were created on an isolated MySQL 8.0.46 instance at `127.0.0.1:3307`; the existing server on port 3306 was left untouched. Flyway V1 succeeded in all three databases, and Hibernate `ddl-auto=validate` allowed all business applications to start. Each database has only its service-owned table plus `flyway_schema_history`. Live CRUD test data was deleted after verification.

## Automated tests

| Application | Tests | Passed | Failed | Skipped |
|---|---:|---:|---:|---:|
| Eureka Server | 1 | 1 | 0 | 0 |
| Student Service | 10 | 10 | 0 | 0 |
| Teacher Service | 10 | 10 | 0 | 0 |
| Department Service | 9 | 9 | 0 | 0 |
| **Total** | **30** | **30** | **0** | **0** |

The suite includes Mockito service tests and MockMvc controller checks for create, read, list, update, delete, and invalid input. Runtime integration checks used real HTTP requests and MySQL persistence.

## Live verification

- Eureka health and dashboard returned HTTP 200. Eureka registry contained `STUDENT-SERVICE`, `TEACHER-SERVICE`, and `DEPARTMENT-SERVICE`.
- Health endpoints for all four applications returned HTTP 200 with status UP.
- Swagger UI and `/v3/api-docs` for all three business services returned HTTP 200.
- Department, Student, and Teacher create/read/update/delete requests returned expected statuses (201, 200, 204); records returned 404 after deletion.
- Invalid Student request and unsafe sort returned 400; duplicate email returned 409; missing department returned 404.
- Student and Teacher details APIs retrieved department name/code through Eureka and Spring Cloud LoadBalancer.
- When Department Service was stopped, both clients returned `departmentAvailable:false`. Logs confirmed the circuit breaker entered OPEN state. After Department Service restarted and Eureka refreshed, both clients recovered and returned department details again.

## Coding and limitations

The Swagger/OpenAPI contract was audited and corrected: create/delete now document 201/204, path and query parameters are described, request/response schemas have descriptions, and the unused `departmentId` parameter was removed from Department list. Source checks found no Java Stream API, `jakarta.*` imports, `System.out.println`, or hardcoded localhost URL for Department Service. The app services are currently running for review on ports 8761, 8081, 8082, and 8083. The isolated MySQL 8.0.46 test server is running on port 3307. The database, Eureka, CRUD, and circuit-breaker scenarios were exercised against live services, but those full-stack checks are not yet automated as repeatable integration tests in Maven. The committed 30 tests cover service unit behavior and MockMvc controllers. This is the one remaining gap if the project needs fully automated CI verification. The stack is legacy for classroom use; production deployments should use supported framework versions and protect management endpoints.
