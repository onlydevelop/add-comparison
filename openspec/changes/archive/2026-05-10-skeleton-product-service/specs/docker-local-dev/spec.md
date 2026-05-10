## ADDED Requirements

### Requirement: Build and run via Docker Compose
The service SHALL be buildable and runnable with a single `docker compose up --build` command from the `product-service/` directory.

#### Scenario: First-time startup
- **WHEN** a developer runs `docker compose up --build` from `product-service/`
- **THEN** Docker builds the image and starts the container, exposing the API on `localhost:8080`

#### Scenario: Subsequent startup
- **WHEN** a developer runs `docker compose up` (no `--build`) and the image is already built
- **THEN** the container starts and the API is reachable on `localhost:8080`

---

### Requirement: Multi-stage Docker image
The `Dockerfile` SHALL use a multi-stage build: a JDK stage to compile and package the JAR, and a JRE stage to run it.

#### Scenario: Image size
- **WHEN** the image is built
- **THEN** the final image contains only the JRE and the application JAR (no Gradle build tools)

---

### Requirement: Service accessible on standard port
The service SHALL listen on port `8080` inside the container, mapped to `8080` on the host.

#### Scenario: API reachable
- **WHEN** the container is running
- **THEN** `GET http://localhost:8080/api/products` returns HTTP 200
