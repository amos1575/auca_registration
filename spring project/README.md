# Spring Boot RESTful API Practical Questions - Module 1-3

This project contains comprehensive solutions for all Spring Boot REST API practical questions.

## Project Structure

```
spring project/
├── question1-library-api/
├── question2-student-api/
├── question3-menu-api/
├── question4-product-api/
├── question5-task-api/
└── bonus-user-profile-api/
```

## Quick Start

Each project is a standalone Spring Boot application. To run any project:

```bash
cd question1-library-api
mvn spring-boot:run
```

The application will start on **http://localhost:8080**

---

## Question 1: Library Book Management API

**Port:** 8080

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get book by ID |
| GET | `/api/books/search?title={title}` | Search books by title |
| POST | `/api/books` | Add new book |
| DELETE | `/api/books/{id}` | Delete book by ID |

### Sample Request/Response

**GET /api/books**
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert Martin",
    "isbn": "978-0132350884",
    "publicationYear": 2008
  }
]
```

**POST /api/books**
```json
{
  "id": 4,
  "title": "Design Patterns",
  "author": "Gang of Four",
  "isbn": "978-0201633610",
  "publicationYear": 1994
}
```

---

## Question 2: Student Registration API

**Port:** 8080 (change port in application.properties if running with Question 1)

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{studentId}` | Get student by ID |
| GET | `/api/students/major/{major}` | Get students by major |
| GET | `/api/students/filter?gpa={minGpa}` | Filter by GPA |
| POST | `/api/students` | Register new student |
| PUT | `/api/students/{studentId}` | Update student |

### Sample Request/Response

**GET /api/students**
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "major": "Computer Science",
    "gpa": 3.8
  }
]
```

---

## Question 3: Restaurant Menu API

**Port:** 8080

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/menu` | Get all menu items |
| GET | `/api/menu/{id}` | Get menu item by ID |
| GET | `/api/menu/category/{category}` | Get items by category |
| GET | `/api/menu/available?available=true` | Get available items |
| GET | `/api/menu/search?name={name}` | Search by name |
| POST | `/api/menu` | Add menu item |
| PUT | `/api/menu/{id}/availability` | Toggle availability |
| DELETE | `/api/menu/{id}` | Delete menu item |

### Sample Request/Response

**GET /api/menu**
```json
[
  {
    "id": 1,
    "name": "Spring Rolls",
    "description": "Crispy vegetable spring rolls",
    "price": 5.99,
    "category": "Appetizer",
    "available": true
  }
]
```
**question 3 screenshots**

**Get all menu Items**
<img width="1920" height="1007" alt="image" src="https://github.com/user-attachments/assets/56babdd8-42ca-4fda-94ba-1aa7494cddf4" />
**Get menu Item By ID**

<img width="1920" height="1015" alt="image" src="https://github.com/user-attachments/assets/2ed1e9e5-64bd-458c-a130-4776caa7b06b" />

**Get items by category**
<img width="1920" height="1010" alt="image" src="https://github.com/user-attachments/assets/64595499-08ab-4f6e-aa8e-05e882fca777" />

**Get available items**
<img width="1920" height="1015" alt="image" src="https://github.com/user-attachments/assets/582a9767-be24-4cd8-bc12-fe937b504b37" />

**search menu Items**
<img width="1914" height="1003" alt="image" src="https://github.com/user-attachments/assets/fec347c2-4f38-4e63-bb18-bd88df8e1a0e" />
**Add new Menu Items**
<img width="1919" height="1033" alt="image" src="https://github.com/user-attachments/assets/b0e45e51-43c2-46fb-8ed7-e9a3f8d03ded" />

**Toggle item Availability**
<img width="1920" height="1033" alt="image" src="https://github.com/user-attachments/assets/f7e81885-699c-4d15-8529-34c3b760056c" />

**Delete menu Item**
<img width="1919" height="1014" alt="image" src="https://github.com/user-attachments/assets/921a2901-7431-4034-b33a-134864229961" />





---

## Question 4: E-Commerce Product API

**Port:** 8080

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products?page=0&limit=10` | Get all products (paginated) |
| GET | `/api/products/{productId}` | Get product by ID |
| GET | `/api/products/category/{category}` | Get by category |
| GET | `/api/products/brand/{brand}` | Get by brand |
| GET | `/api/products/search?keyword={keyword}` | Search products |
| GET | `/api/products/price-range?min=100&max=500` | Get by price range |
| GET | `/api/products/in-stock` | Get in-stock products |
| POST | `/api/products` | Add product |
| PUT | `/api/products/{productId}` | Update product |
| PATCH | `/api/products/{productId}/stock?quantity=20` | Update stock |
| DELETE | `/api/products/{productId}` | Delete product |

### Sample Request/Response

**GET /api/products**
```json
[
  {
    "productId": 1,
    "name": "Laptop Pro",
    "description": "High performance laptop",
    "price": 1299.99,
    "category": "Electronics",
    "stockQuantity": 15,
    "brand": "Dell"
  }
]
```
**Get All Products**
<img width="1920" height="1036" alt="image" src="https://github.com/user-attachments/assets/736c6004-24f3-443d-aa7a-da15b00c2d98" />
**Get Products With Pagination**
<img width="1919" height="1037" alt="image" src="https://github.com/user-attachments/assets/945e8c06-6c6f-457b-bfc5-72783e76a0f8" />
**Get Product By ID**
<img width="1920" height="1037" alt="image" src="https://github.com/user-attachments/assets/d430977c-8333-4ca1-9825-7025c57db67f" />
**Get Products By Category**
<img width="1920" height="1041" alt="image" src="https://github.com/user-attachments/assets/8438099a-eac1-47c0-b78e-759333271239" />
**Get Products BY brand**
<img width="1916" height="1042" alt="image" src="https://github.com/user-attachments/assets/79df07c1-e502-4a95-9ac9-1e522811a74d" />
**Searc Products**
<img width="1919" height="1039" alt="image" src="https://github.com/user-attachments/assets/e0773d87-2507-4ce3-97d1-db31c979caf3" />
**Get Products by Price Range**
<img width="1920" height="1039" alt="image" src="https://github.com/user-attachments/assets/bcc86c37-39e7-40d7-8f44-d75709c3fd83" />
**Get In-Stock Products**
<img width="1913" height="1040" alt="image" src="https://github.com/user-attachments/assets/a039ff54-7abc-4bb5-96bb-8e183d14fd68" />
**Add New Product**
<img width="1889" height="1036" alt="image" src="https://github.com/user-attachments/assets/fbb16c76-5efe-4abc-9b3f-b44426c4c5b0" />
**Update Product**
<img width="1920" height="1037" alt="image" src="https://github.com/user-attachments/assets/3b802864-da10-4f75-8fa7-18bbf5fab10e" />
**Update Stock Quantity**
<img width="1918" height="1044" alt="image" src="https://github.com/user-attachments/assets/c53df8e5-1710-48c7-a04d-fb39935df942" />
**Delete Product**
<img width="1920" height="1038" alt="image" src="https://github.com/user-attachments/assets/0eee6f6a-4da3-445d-90ae-e542e90c34e3" />













---

## Question 5: Task Management API

**Port:** 8080

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{taskId}` | Get task by ID |
| GET | `/api/tasks/status?completed=false` | Get by status |
| GET | `/api/tasks/priority/{priority}` | Get by priority |
| POST | `/api/tasks` | Create task |
| PUT | `/api/tasks/{taskId}` | Update task |
| PATCH | `/api/tasks/{taskId}/complete` | Mark as completed |
| DELETE | `/api/tasks/{taskId}` | Delete task |

### Sample Request/Response

**GET /api/tasks**
```json
[
  {
    "taskId": 1,
    "title": "Complete project",
    "description": "Finish the Spring Boot project",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2026-02-15"
  }
]
```

---

## Bonus: User Profile API

**Port:** 8080

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users` | Get all users |
| GET | `/api/users/{userId}` | Get user by ID |
| GET | `/api/users/username/{username}` | Get by username |
| GET | `/api/users/country/{country}` | Get by country |
| GET | `/api/users/age-range?minAge=20&maxAge=30` | Filter by age |
| POST | `/api/users` | Create user |
| PUT | `/api/users/{userId}` | Update user |
| PATCH | `/api/users/{userId}/activate` | Activate user |
| PATCH | `/api/users/{userId}/deactivate` | Deactivate user |
| DELETE | `/api/users/{userId}` | Delete user |

### Sample Request/Response

**GET /api/users**
```json
{
  "success": true,
  "message": "Users retrieved successfully",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software developer",
      "active": true
    }
  ]
}
```

---

## Testing with Postman

1. Import the endpoints into Postman
2. Use the sample request/response examples above
3. Test each HTTP method for all endpoints
4. Verify appropriate status codes (200, 201, 204, 404)

## Code Quality

- ✅ Meaningful variable names
- ✅ Proper Java naming conventions
- ✅ Clean code structure
- ✅ Appropriate HTTP methods and status codes
- ✅ RESTful best practices

## Key Technologies

- Spring Boot 2.5.4
- Spring Web
- Java 17
- Maven

---

**Submission:** Create a git branch named `restFull_api_StudentId` and push all projects to that branch.
