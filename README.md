# Inventory Management System

A Spring Boot-based Inventory Management System that provides REST APIs for managing inventory items.

Repository: The-Inventory-Management (merged remote README)

## Features

- Add new inventory items with validation
- Update existing items
- Delete items
- View all items
- Search items by ID
- Real-time validation to prevent duplicate entries
- Audit trail with creation and modification timestamps

## Prerequisites

- Java 17
- Maven
- MySQL 8.0+

## Setup

1. Create a MySQL database named `inventory_db`

```sql
CREATE DATABASE inventory_db;
```

2. Configure database connection in `src/main/resources/application.properties`:
   - Update username and password as per your MySQL installation

3. Build the project:

```bash
mvn clean install
```

4. Run the application:

```bash
mvn spring-boot:run
```

The application will start on port 8080.

## API Endpoints

### Get All Items
```http
GET /api/inventory
```

### Get Item by ID
```http
GET /api/inventory/{id}
```

### Create New Item
```http
POST /api/inventory
Content-Type: application/json

{
    "productName": "Sample Product",
    "sku": "SKU123",
    "category": "Electronics",
    "quantity": 100,
    "supplier": "Sample Supplier",
    "price": 99.99,
    "location": "Warehouse A"
}
```

### Update Item
```http
PUT /api/inventory/{id}
Content-Type: application/json

{
    "productName": "Updated Product",
    "sku": "SKU123",
    "category": "Electronics",
    "quantity": 150,
    "supplier": "Sample Supplier",
    "price": 89.99,
    "location": "Warehouse B"
}
```

### Delete Item
```http
DELETE /api/inventory/{id}
```

## Data Validation

- Product name is required
- SKU is required and must be unique
- Category is required
- Quantity must be positive
- Supplier is required
- Price must be positive
- Location is required

## Error Handling

- 400 Bad Request: Invalid input data or duplicate SKU
- 404 Not Found: Item not found
- 201 Created: Item successfully created
- 200 OK: Item successfully updated/retrieved
- 204 No Content: Item successfully deleted
