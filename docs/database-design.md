# Database design

The services own `student_db.students`, `teacher_db.teachers`, and `department_db.departments`. Flyway V1 migrations create each table, timestamps, unique email or department-code constraints, and lookup indexes. Hibernate uses `ddl-auto=validate`, never schema creation. The student/teacher `departmentId` is a logical REST reference only.

See the V1 migrations under each service's `src/main/resources/db/migration/`. `scripts/create-databases.sql` creates the empty databases.
