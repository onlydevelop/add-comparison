## ADDED Requirements

### Requirement: List all products
The API SHALL return all products via `GET /api/products`.

#### Scenario: Empty catalogue
- **WHEN** no products exist
- **THEN** the endpoint returns HTTP 200 with an empty JSON array `[]`

#### Scenario: Products exist
- **WHEN** one or more products have been created
- **THEN** the endpoint returns HTTP 200 with a JSON array containing all products

---

### Requirement: Get a single product
The API SHALL return a specific product via `GET /api/products/{id}`.

#### Scenario: Product found
- **WHEN** a product with the given id exists
- **THEN** the endpoint returns HTTP 200 with the product JSON

#### Scenario: Product not found
- **WHEN** no product with the given id exists
- **THEN** the endpoint returns HTTP 404

---

### Requirement: Create a product
The API SHALL create a new product via `POST /api/products` with a JSON body containing `name`, `price`, and `description`.

#### Scenario: Successful creation
- **WHEN** a valid JSON body is posted
- **THEN** the endpoint returns HTTP 201 with the created product including its generated `id`

---

### Requirement: Update a product
The API SHALL replace an existing product via `PUT /api/products/{id}` with a JSON body.

#### Scenario: Product exists
- **WHEN** a product with the given id exists and a valid body is provided
- **THEN** the endpoint returns HTTP 200 with the updated product

#### Scenario: Product not found
- **WHEN** no product with the given id exists
- **THEN** the endpoint returns HTTP 404

---

### Requirement: Delete a product
The API SHALL remove a product via `DELETE /api/products/{id}`.

#### Scenario: Product exists
- **WHEN** a product with the given id exists
- **THEN** the endpoint returns HTTP 204 with no body

#### Scenario: Product not found
- **WHEN** no product with the given id exists
- **THEN** the endpoint returns HTTP 404
