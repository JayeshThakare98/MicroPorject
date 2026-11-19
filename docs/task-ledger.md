# Task ledger

- [x] Inspect destination, runtime versions, MySQL server, and ports.
- [x] Build four independent Maven applications with Java 8, Spring Boot 2.7.18, and Spring Cloud 2021.0.9.
- [x] Implement business entities, DTOs, mappers, repositories, validation, CRUD, search, pagination, safe sorting, logging, and exception handling.
- [x] Add three Flyway migrations and validate each schema against its entity mappings.
- [x] Add Eureka, load-balanced Department clients, timeouts, Resilience4j circuit breakers, fallback, Swagger/OpenAPI, and Actuator.
- [x] Add Mockito service tests and MockMvc controller tests.
- [x] Run `mvn clean package` on all applications under Java 8; all succeed.
- [x] Verify 30 automated tests pass (0 failed, 0 skipped).
- [x] Start the full system on isolated MySQL 8.0.46; verify all health endpoints, Swagger/OpenAPI, Eureka registration, CRUD, validation, error statuses, service-to-service details, circuit-breaker fallback, and recovery.
- [x] Delete live verification records; retain the migrated schemas.
- [x] Review source for forbidden Stream API, Jakarta imports, console logging, and hardcoded Department host.
- [x] Audit OpenAPI response codes and remove the unused Department `departmentId` query parameter.
- [ ] Add a repeatable automated MySQL/Eureka end-to-end and circuit-breaker recovery test suite; equivalent flows were verified manually against the running system.
