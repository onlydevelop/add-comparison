# Product Service

A skeleton CRUD REST API for a `Product` resource, demonstrating the engineering framework in a runnable service.

### Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/) or [Rancher Desktop](https://rancherdesktop.io/)

### Run locally

```bash
cd product-service
docker compose up --build
```

The service starts on **http://localhost:8080**.

### API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/products` | List all products |
| GET | `/api/products/{id}` | Get product by ID |
| POST | `/api/products` | Create a product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

### Example

```bash
# Create
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Widget","price":9.99,"description":"A useful widget"}'

# List
curl http://localhost:8080/api/products
```
