# Product Service

Skeleton REST CRUD service for `Product` built with Java 21, Spring Boot, and Gradle. Uses H2 in-memory database.

## Run locally

```bash
cd product-service
./gradlew bootRun
```

Service starts on `http://localhost:8080`. H2 console at `http://localhost:8080/h2-console`.

## Run tests

```bash
cd product-service
./gradlew test

# single test class
./gradlew test --tests "com.anvil.product.ProductControllerTest"
```

## Run with Docker

```bash
cd product-service
docker compose up --build
```

## API

| Method | Path | Description |
|--------|------|-------------|
| GET | `/products` | List all products |
| GET | `/products/{id}` | Get product by id |
| POST | `/products` | Create product |
| PUT | `/products/{id}` | Update product |
| DELETE | `/products/{id}` | Delete product |

### Example

```bash
# Create
curl -s -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Widget","description":"A widget","price":9.99}'

# List
curl -s http://localhost:8080/products
```
