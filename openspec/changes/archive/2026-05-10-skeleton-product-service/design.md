## Context

The project currently contains only documentation (constitution/policy files). A runnable service is needed to demonstrate the engineering framework in practice. The `product-service` directory already exists as a Gradle project stub; it will be built out as a standalone Spring Boot application.

## Goals / Non-Goals

**Goals:**
- Standard Spring Boot 3 + Gradle CRUD service for a `Product` resource
- In-memory H2 database — no external database dependency
- Single `Dockerfile` (multi-stage: build + runtime) and a `docker-compose.yml`
- Developer can run `docker compose up --build` from `product-service/` and reach the API

**Non-Goals:**
- Production database, authentication, or security hardening
- CI/CD pipeline changes
- Multi-module Gradle setup or shared libraries
- Pagination, filtering, or search beyond basic CRUD

## Decisions

**Spring Boot 3 / Java 21**
Using the current LTS runtime and latest Spring Boot major version. Gradle wrapper is already present in `product-service/`.

**H2 in-memory persistence**
No external process needed — keeps "docker compose up" as the only requirement for local dev. A real database can be swapped in by changing a single application property.

**Multi-stage Dockerfile**
Stage 1: Gradle build image (`eclipse-temurin:21-jdk`) runs `./gradlew bootJar`. Stage 2: slim JRE image (`eclipse-temurin:21-jre`) copies only the fat JAR. Keeps the final image small and avoids shipping build tools.

**Package structure**: `com.example.productservice` — flat, no sub-packages for a skeleton this small.

## Risks / Trade-offs

- **H2 resets on restart** → acceptable for a skeleton; data is not meant to survive restarts at this stage
- **No input validation** → the skeleton intentionally omits `@Valid` / Bean Validation to stay minimal; add when real requirements land
- **Docker build downloads Gradle dependencies** → first build will be slow without a layer-cached Gradle home; acceptable for a dev laptop setup

## Migration Plan

Fully additive; no existing code changes. Steps:
1. Implement source code in `product-service/src/`
2. Add `Dockerfile` and `docker-compose.yml` in `product-service/`
3. Update root `README.md`
4. Verify `docker compose up --build` succeeds and `/api/products` responds

Rollback: delete the `product-service/src/` additions and revert `README.md`.
