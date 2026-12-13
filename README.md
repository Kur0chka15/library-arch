# library-arch

Small learning project: Spring Boot 3, Java 17, Maven. Books are kept in memory.

## Layers

- `controller` — HTTP endpoints
- `service` — business logic
- `repository` — in-memory storage

The ArchUnit test fails if a controller uses a repository class directly.

## Run

```bash
mvn -B verify
mvn spring-boot:run
```

## Endpoints

```bash
curl http://localhost:8080/api/v1/books
curl "http://localhost:8080/api/v1/books?title=clean"
```
