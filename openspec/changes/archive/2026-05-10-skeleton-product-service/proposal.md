## Why

The repository needs a working, runnable example of a service built under its engineering constitution. A skeleton CRUD product-service in Spring Boot gives developers a deployable reference that can run locally via Docker with zero extra tooling.

## What Changes

- Add a new `product-service` Java/Gradle/Spring Boot application with full CRUD endpoints for a `Product` resource
- Add a `Dockerfile` and `docker-compose.yml` so the service can be started with a single command on any developer laptop
- Update the root `README.md` to document the service and how to run it locally

## Capabilities

### New Capabilities

- `product-crud`: REST API exposing Create, Read, Update, Delete operations for a Product resource (id, name, price, description). In-memory H2 database; no external dependencies required.
- `docker-local-dev`: Dockerfile and docker-compose configuration enabling `docker compose up` to build and start the service on a local machine.

### Modified Capabilities

<!-- none -->

## Impact

- New directory: `product-service/` (Gradle multi-project or standalone)
- New files: `Dockerfile`, `docker-compose.yml` inside `product-service/`
- Updated: root `README.md` — adds a "Running the Product Service" section
- No existing code is changed; fully additive
