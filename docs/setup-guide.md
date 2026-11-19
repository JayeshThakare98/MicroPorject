# Setup guide

1. Install Java 8, Maven, and MySQL 8; check `java -version` reports 1.8.
2. Create the databases with `mysql -u <admin> -p < scripts/create-databases.sql`.
3. Set `DB_USERNAME` and `DB_PASSWORD` for the application shell. `DB_HOST` and `DB_PORT` can change the MySQL server; each service keeps its own fixed database name in its configuration.
4. Open each independent folder in STS as an existing Maven project, or run Maven in its folder.
5. Start eureka-server, department-service, student-service, then teacher-service. Flyway creates each table at first start.
6. Check Eureka at http://localhost:8761/ and `/actuator/health` on each app.

Only health and info Actuator endpoints are exposed. Secure management endpoints in any production deployment.

On the current development computer, MySQL 8.0.46 is running at port 3307 in an isolated data directory because port 3306 belongs to a different server version. Set `DB_PORT=3307` for this existing test instance. On a standard MySQL 8 server at port 3306, the application defaults work without this override.
