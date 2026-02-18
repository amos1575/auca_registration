# RESTful API Assignment - E-commerce Product Management

## Project Overview
A complete Spring Boot REST API for managing products in an e-commerce system with full CRUD operations.

## Prerequisites
- Java 21
- Maven
- PostgreSQL (running on localhost:5432)

## Setup Instructions

### 1. Database Setup
Make sure PostgreSQL is running, then create the database:
```sql
CREATE DATABASE ecommerce_db;
```

Or run: `psql -U postgres -f setup-database.sql`

Update `src/main/resources/application.properties` with your PostgreSQL credentials if different.

### 2. Build the Project
```bash
mvn clean compile
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8084`

## API Endpoints

### POST - Create a Product
- **URL**: `POST http://localhost:8084/api/products`
- **Content-Type**: `application/json`
- **Purpose**: Add a new product to the database (ID will be auto-generated)
- **Request Body**:
```json
{
  "name": "Laptop",
  "description": "Gaming laptop with high specs",
  "price": 1200.00,
  "category": "Electronics",
  "stockQuantity": 10
}
```

### GET - Retrieve Products
- **URL**: `GET http://localhost:8084/api/products`
- **Purpose**: Get all products from the database

- **URL**: `GET http://localhost:8084/api/products/{id}`
- **Purpose**: Get a specific product by ID

### PUT - Update a Product
- **URL**: `PUT http://localhost:8084/api/products/{id}`
- **Content-Type**: `application/json`
- **Purpose**: Update an existing product
- **Request Body**:
```json
{
  "name": "Updated Laptop",
  "description": "Updated gaming laptop with higher specs",
  "price": 1300.00,
  "category": "Electronics",
  "stockQuantity": 5
}
```

### DELETE - Delete a Product
- **URL**: `DELETE http://localhost:8084/api/products/{id}`
- **Purpose**: Delete a product by ID

## Test with cURL

### Create a Product
```bash
curl -X POST http://localhost:8084/api/products -H "Content-Type: application/json" -d '{"name":"Laptop","description":"Gaming laptop with high specs","price":1200.00,"category":"Electronics","stockQuantity":10}'
```

### Get All Products
```bash
curl -X GET http://localhost:8084/api/products
```

### Get Product by ID
```bash
curl -X GET http://localhost:8084/api/products/1
```

### Update a Product
```bash
curl -X PUT http://localhost:8084/api/products/1 -H "Content-Type: application/json" -d '{"name":"Updated Laptop","description":"Updated gaming laptop","price":1300.00,"category":"Electronics","stockQuantity":5}'
```

### Delete a Product
```bash
curl -X DELETE http://localhost:8084/api/products/1
```

## Troubleshooting

### Common Issues Resolved
1. **Port Conflicts**: The application was configured to use ports 8081, 8082, 8083, and finally 8084 to avoid conflicts
2. **Null ID Exception**: Fixed the ProductService to handle null IDs when creating new products
3. **Data Type Mismatches**: Corrected Integer/Long type mismatches in service methods
4. **Missing Product Fields**: Updated service methods to use correct field names (stockQuantity instead of quantity)

### Current Configuration
- **Port**: 8084
- **Database**: ecommerce_db
- **Entity ID Type**: Long (auto-generated)
- **Product Fields**: name, description, price, category, stockQuantity

## Development Notes
- The application uses Spring Boot 4.0.2 with Java 21
- PostgreSQL is used as the database with HikariCP connection pooling
- JPA/Hibernate is used for ORM
- All endpoints return appropriate HTTP status codes
- The application includes proper error handling for common scenarios
