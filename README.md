# College Management System

Educational Java 8 microservices example with four independent Spring Boot 2.7.18 applications. Eureka provides service discovery; Student and Teacher call Department using logical service discovery and a Resilience4j circuit breaker. Each business application owns a separate MySQL database and Flyway migration.

| Application | Port | Database | Docs |
|---|---:|---|---|
| Eureka Server | 8761 | — | — |
| Department Service | 8083 | department_db | /swagger-ui.html |
| Student Service | 8081 | student_db | /swagger-ui.html |
| Teacher Service | 8082 | teacher_db | /swagger-ui.html |

Use Java 8, Maven, and MySQL 8. Create databases with `mysql -u <admin> -p < scripts/create-databases.sql`. Set `DB_USERNAME` and `DB_PASSWORD` in the shell launching each business service. Defaults are local root with an empty password; no secret is committed.

Start in four terminals: `cd eureka-server && mvn spring-boot:run`; then department-service, student-service, teacher-service similarly. Eureka dashboard is http://localhost:8761/. See `docs/` for setup, data design, API, and testing. The stack is legacy for education, not a recommendation for new production systems.

On this computer, the verified MySQL 8.0.46 test instance listens on port `3307` because a separate unsupported MySQL server already owns `3306`. Set `DB_PORT=3307` when starting the services here. On a standard MySQL 8 installation using port 3306, keep the default.

The formatted Word API reference is available at `docs/College Management System API Reference.docx`.
