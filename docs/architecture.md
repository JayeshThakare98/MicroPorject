# Architecture

```mermaid
flowchart LR
 E[Eureka Server :8761]
 D[Department Service :8083<br/>department_db]
 S[Student Service :8081<br/>student_db]
 T[Teacher Service :8082<br/>teacher_db]
 S -->|REST via Eureka / LoadBalancer<br/>Resilience4j| D
 T -->|REST via Eureka / LoadBalancer<br/>Resilience4j| D
 E -. discovery .-> S
 E -. discovery .-> T
 E -. discovery .-> D
```

Each application can build and run independently. Eureka stores service instances; a `@LoadBalanced` RestTemplate resolves `department-service`. Student and Teacher store only a logical departmentId, and call Department for details. The circuit breaker falls back to an unavailable department indicator. Database transactions are local and do not wrap HTTP calls. There are no cross-service database foreign keys or shared JPA entities.
