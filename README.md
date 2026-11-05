# spring-boot-3
Building web applications in Java with Spring Boot 3
<br><br>
spring initializer: https://start.spring.io/
<br>
see repo: https://github.com/danvega/fcc-spring-boot-3.git
<br>
see guide: https://www.youtube.com/watch?v=31KTdfRH6nY
<br><br>
connect to localhost h2 console: http://localhost:8080/h2-console/
<br>
connect to local host: http://localhost:8080/api/runs

## Module principles

### Module 2 — Build the REST API
- **Spring Boot app setup:** use the web MVC starter to build a Java web application.
- **Model the domain:** represent a run as a Java record, with an enum for its location.
- **Expose data through REST:** revisit the run model and controller code under [module-2/src/main/java/dev/tigjaw/runnerz/run](module-2/src/main/java/dev/tigjaw/runnerz/run).

### Module 3 — Spring MVC, CRUD, and validation
- **Spring MVC basics:** build REST APIs with Spring MVC and define endpoints using `@RestController`, `@GetMapping`, and related mapping annotations.
- **In-memory CRUD:** handle create, read, update, and delete operations through a repository backed by a temporary in-memory `List`.
- **HTTP communication:** receive request bodies and path variables, return appropriate HTTP statuses such as `201 Created` and `204 No Content`, and validate incoming data.
- **Validation and domain rules:** Bean Validation annotations check fields; the `Run` record constructor checks that completion follows start.
- **Handle missing records:** review `RunNotFoundException` and the controller's lookup path.
- **Revisit:** [RunController.java](module-3/src/main/java/dev/tigjaw/runnerz/run/RunController.java), [RunRepo.java](module-3/src/main/java/dev/tigjaw/runnerz/run/RunRepo.java), [Run.java](module-3/src/main/java/dev/tigjaw/runnerz/run/Run.java).

### Module 4 — Persist with JDBC
- **Move from in-memory storage to a database:** define the table in [schema.sql](module-4/src/main/resources/schema.sql) and configure the H2 datasource.
- **Use `JdbcClient` for SQL-backed CRUD:** queries map rows to `Run`; updates check affected-row counts.
- **Keep the repository boundary:** the controller still calls a repository, while the persistence implementation changes.
- **Revisit:** [RunRepo.java](module-4/src/main/java/dev/tigjaw/runnerz/run/RunRepo.java), [application.properties](module-4/src/main/resources/application.properties).

### Module 4.5 — Spring Data JDBC and Dockerized PostgreSQL
- **Replace hand-written repository operations with Spring Data:** extend `ListCrudRepository` for common CRUD methods.
- **Use convention-based queries:** `findAllByLocation` derives a query from the method name.
- **Mark persistence metadata:** `@Id` identifies the key; `@Version` supports optimistic locking.
- **Move from embedded H2 to an external database:** use Docker and Docker Compose to run PostgreSQL and manage the database service.
- **Configure PostgreSQL and schema initialization:** review [RunRepo.java](module-4.5/src/main/java/dev/tigjaw/runnerz/run/RunRepo.java), [Run.java](module-4.5/src/main/java/dev/tigjaw/runnerz/run/Run.java), [application.properties](module-4.5/src/main/resources/application.properties), and [compose.yaml](module-4.5/compose.yaml).
