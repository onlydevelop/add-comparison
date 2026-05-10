# Product Service

A skeleton CRUD REST API for a `Product` resource.
Built with Java 21, Spring Boot 3.4, Gradle 9, and H2 in-memory database.

## Run locally (Docker)

**Prerequisite:** [Docker Desktop](https://www.docker.com/products/docker-desktop/) or [Rancher Desktop](https://rancherdesktop.io/)

```bash
cd product-service
docker compose up --build
```

Service starts on **http://localhost:8080**.

## Run tests locally

**Prerequisite:** Java 21

```bash
cd product-service
./gradlew test
```

## API

| Method | Path | Status |
|--------|------|--------|
| GET | `/api/products` | 200 |
| GET | `/api/products/{id}` | 200 / 404 |
| POST | `/api/products` | 201 |
| PUT | `/api/products/{id}` | 200 / 404 |
| DELETE | `/api/products/{id}` | 204 / 404 |

## Example

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Widget","price":9.99,"description":"A useful widget"}'

curl http://localhost:8080/api/products
```
