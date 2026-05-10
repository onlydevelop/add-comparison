## 1. Gradle & Spring Boot Project Setup

- [x] 1.1 Add Spring Boot plugin and `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `com.h2database:h2` dependencies to `product-service/build.gradle`
- [x] 1.2 Add `application.properties` with H2 datasource config and `server.port=8080`
- [x] 1.3 Create main application class `ProductServiceApplication.java` with `@SpringBootApplication`

## 2. Product Domain

- [x] 2.1 Create `Product.java` JPA entity with fields: `id` (Long, auto-generated), `name` (String), `price` (Double), `description` (String)
- [x] 2.2 Create `ProductRepository.java` extending `JpaRepository<Product, Long>`

## 3. CRUD REST API

- [x] 3.1 Create `ProductController.java` with `@RestController` and `@RequestMapping("/api/products")`
- [x] 3.2 Implement `GET /api/products` — return list of all products (HTTP 200)
- [x] 3.3 Implement `GET /api/products/{id}` — return product or HTTP 404
- [x] 3.4 Implement `POST /api/products` — create product, return HTTP 201 with created entity
- [x] 3.5 Implement `PUT /api/products/{id}` — update product or HTTP 404
- [x] 3.6 Implement `DELETE /api/products/{id}` — delete product (HTTP 204) or HTTP 404

## 4. Docker Setup

- [x] 4.1 Create `product-service/Dockerfile` with multi-stage build (JDK stage: `./gradlew bootJar`; JRE stage: copy and run the JAR)
- [x] 4.2 Create `product-service/docker-compose.yml` mapping container port 8080 to host port 8080
- [x] 4.3 Verify `docker compose up --build` builds successfully and `GET http://localhost:8080/api/products` returns HTTP 200

## 5. Documentation

- [x] 5.1 Update root `README.md` — add a "Product Service" section with: prerequisites (Docker), how to build and run (`docker compose up --build`), and the available API endpoints
