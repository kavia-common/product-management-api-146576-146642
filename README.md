# Product Management API — Ocean Professional

A modern Spring Boot REST API enabling CRUD operations on products (id, name, price, quantity). Backed by H2 in-memory database and fully documented via Swagger UI.

Quick start:
- Run: `./gradlew bootRun` (from product_api_backend)
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs (OpenAPI): http://localhost:8080/api-docs

Core endpoints:
- POST /api/products — create a product
- GET /api/products — list products
- GET /api/products/{id} — get product by id
- PUT /api/products/{id} — update product
- DELETE /api/products/{id} — delete product

Health and utilities:
- GET /health — application health
- GET /docs — redirect to Swagger UI

Notes:
- Uses H2 in-memory DB with schema managed by Hibernate (create-drop).
- CORS is open for development; restrict in production.
- All payloads default to JSON.