# Product Service

A skeleton CRUD REST API built with Java 21 / Spring Boot 3.4.5 / Gradle.

## Stack

- Spring Boot 3.4.5, Spring Data JPA
- H2 in-memory database (dev/test)
- Java 21, Gradle 9.4.1

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | /products | List all products |
| GET | /products/{id} | Get product by id |
| POST | /products | Create product |
| PUT | /products/{id} | Update product |
| DELETE | /products/{id} | Delete product |

H2 console available at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:productdb`).

## Local development (Gradle)

```bash
cd product-service
./gradlew bootRun       # start the service on port 8080
./gradlew test          # run tests
```

## Local development (Docker)

```bash
cd product-service
docker compose up --build
```

The service will be available at `http://localhost:8080`.
