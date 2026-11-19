# department-service

Independent Spring Boot 2.7.18 application on port 8083. Uses Java 8, Eureka service discovery, Actuator health, and (for business services) its own MySQL database and Flyway migrations.

Run with Java 8 and Maven: `mvn clean test`. Set `DB_USERNAME` and `DB_PASSWORD` for MySQL, then start the Eureka server before the business services. Health: `http://localhost:8083/actuator/health`.
