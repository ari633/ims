# Inventory Management Service

A Spring Boot application for managing products and their variants (SKUs), featuring dynamic search, stock management, and unified API responses.

## 🚀 How to Run

### Prerequisites
- Java 17 or later
- Maven (wrapper included)

### Start the Application
Run the following command in the project root:

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`.

### Database
The application uses **H2 Database** in file-based mode.
- **Data Location**: `./data/inventory` (Created automatically)


---

## 🏗️ Design Decisions

### 1. Unified API Response Format
We implemented a generic `ApiResponseDTO<T>` wrapper to ensure a consistent JSON structure across all endpoints.
**Benefit**: Clients always know to check the `status` field and look for the payload in `data`, simplifying error handling and parsing.

```json
{
  "status": "ok",
  "data": { ... },
  "message": null
}
```

### 2. DTO Pattern & Validation
Instead of exposing Entity classes directly, we use Request DTOs (e.g., `ProductCreateRequestDTO`, `VariantCreateRequestDTO`) annotated with Jakarta Validation (`@NotNull`, `@Min`).
**Benefit**: Decouples the internal data model from the public API and ensures data integrity before it reaches the business logic layer.

### 3. Dynamic Filtering with JPQL
The `ProductRepository` uses a custom JPQL query with `IS NULL` checks to handle optional search parameters.
**Benefit**: Allows clients to filter by any combination of fields (Name, SKU, Price, etc.) without needing multiple specific endpoints or complex `CriteriaBuilder` logic.

### 4. Application Interceptor
A `RequestLoggingInterceptor` is registered to log incoming requests and their execution time.
**Benefit**: Provides visibility into application performance and helps debugging by tracing request flow.

---

## 📡 API Endpoint Examples

### Products

#### 1. Create a Product
**POST** `/api/v1/products`

**Body:**
```json
{
    "name": "Smartphone",
    "description": "Latest model with 5G"
}
```

**Response:**
```json
{
    "status": "ok",
    "data": {
        "id": 1,
        "name": "Smartphone",
        "description": "Latest model with 5G",
        "variants": []
    },
    "message": null
}
```

#### 2. Get All Products (Search)
**GET** `/api/v1/products?name=smart&price=999.00`
Supports pagination and filtering by: `name`, `description`, `variantName`, `price`, `sku`, `stockQuantity`.

**Response:**
```json
{
    "status": "ok",
    "data": {
        "result": [
            {
                "id": 1,
                "name": "Smartphone X",
                "variants": [...]
            }
        ],
        "pages": 1,
        "elements": 1
    },
    "message": null
}
```

#### 3. Get Single Product
**GET** `/api/v1/products/{id}`

**Response:**
```json
{
    "status": "ok",
    "data": {
        "id": 1,
        "name": "Smartphone X",
        ...
    },
    "message": null
}
```

#### 4. Update Product
**PUT** `/api/v1/products/{id}`

**Body:**
```json
{
    "name": "Smartphone X Pro",
    "description": "Updated description"
}
```

### Variants

#### 5. Add a Variant
**POST** `/api/v1/products/{productId}/variants`

**Body:**
```json
{
    "name": "Midnight Blue - 128GB",
    "sku": "PHONE-128-BLU",
    "price": 999.99,
    "stockQuantity": 50
}
```

#### 6. Update Variant
**PUT** `/api/v1/variants/{variantId}`

**Body:**
```json
{
    "name": "Midnight Blue - 256GB",
    "sku": "PHONE-256-BLU",
    "price": 1099.99,
    "stockQuantity": 20
}
```

#### 7. Get All Variants
**GET** `/api/v1/variants`


#### 8. Purchase Variant
**POST** `/api/v1/variants/purchase`

**Body:**
```json
{
    "variantId": 1,
    "quantity": 2
}
```

**Success Response:**
```json
{
    "status": "ok",
    "data": null,
    "message": "Purchase successful"
}
```

### Utility

#### 9. Ping
**GET** `/api/v1/ping`
**Response:** `{"status":"ok", "data":"pong", "message":null}`

---

## 📂 Folder Structure

The project follows a standard Spring Boot layered architecture:

```
src/main/java/com/ari/inventory
├── config          # Configuration classes (WebConfig, DataSeeder)
├── controller      # REST Controllers (InventoryController) - Handles HTTP requests
├── dto             # Data Transfer Objects - Defines API request/response structures
├── interceptor     # Request Interceptors (Logging, Authentication)
├── model           # JPA Entities (Product, Variant) - Database schema mapping
├── repository      # Spring Data JPA Repositories - Database access layer
└── service         # Business Logic Layer (InventoryService) - Connects Controller to Repository
```

- **config**: Contains application configuration, including `WebConfig` for registering interceptors and `DataSeeder` for initial data loading.
- **controller**: The entry point for API requests. Handles JSON parsing and invokes business logic.
- **dto**: separates the internal database model (`Entity`) from the external API contract. Includes Request DTOs (e.g., `ProductCreateRequestDTO`) and Response DTOs (e.g., `ApiResponseDTO`).
- **interceptor**: Middleware that runs before/after requests. `RequestLoggingInterceptor` logs execution time here.
- **model**: Represents the permanent data structure. `Product` and `Variant` are mapped to database tables.
- **repository**: Interfaces extending `JpaRepository` for CRUD operations and custom JPQL queries.
- **service**: Contains the core business rules, transactional logic, and orchestration between repositories.
