# anvil / add-comparison

AI governance system — structured policy documents (constitutions) that define how Claude Code should behave across software development sessions.

See [CLAUDE.md](CLAUDE.md) for full governance documentation.

---

## product-service

Minimal CRUD REST API for products. Java 21, Spring Boot 3.4, Gradle, H2 (local/tests) and PostgreSQL (Docker).

### Run locally — H2 in-memory, no Docker needed

```bash
cd product-service
./gradlew test        # run all 8 tests
./gradlew bootRun     # start on http://localhost:8080
```

### Run via Docker Compose — PostgreSQL backend

```bash
cd product-service
docker compose up --build
```

Wait for `Started ProductServiceApplication` in the logs, then:

```bash
curl http://localhost:8080/products    # []

docker compose down                   # teardown
```

### Endpoints

| Method | Path            | Status | Description       |
|--------|-----------------|--------|-------------------|
| GET    | /products       | 200    | List all products |
| GET    | /products/{id}  | 200/404| Get one product   |
| POST   | /products       | 201    | Create a product  |
| PUT    | /products/{id}  | 200/404| Update a product  |
| DELETE | /products/{id}  | 204/404| Delete a product  |

### Example

```bash
# create
curl -s -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Widget","price":9.99}' | jq .

# list
curl -s http://localhost:8080/products | jq .

# get by id
curl -s http://localhost:8080/products/1 | jq .

# update
curl -s -X PUT http://localhost:8080/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Widget Pro","price":19.99}' | jq .

# delete
curl -s -X DELETE http://localhost:8080/products/1 -o /dev/null -w "%{http_code}"
```
