# Employee Management Microservice

## 📌 Overview

This project is a RESTful microservice built using **Spring Boot** that manages employee information.  
It provides APIs to perform CRUD (Create, Read, Update, Delete) and partial update operations on employee records.

The application follows a layered architecture and uses Spring Data JPA with Hibernate for persistence.

---

## 🚀 Features

- Create a new employee
- Retrieve all employees
- Retrieve employee by ID
- Update employee (Full Update - PUT)
- Partially update employee (PATCH)
- Delete employee
- Input validation using Bean Validation
- Global exception handling
- Unique email constraint enforcement
- Auto-generated API documentation using Swagger
- In-memory H2 database
- Clean layered architecture

---

## 🏗 Architecture

The application follows a layered architecture:

Client → Controller → Service → Repository → Database

### Layers:

- **Controller Layer** – Handles HTTP requests
- **Service Layer** – Contains business logic
- **Repository Layer** – Handles database operations
- **Entity Layer** – Represents database model
- **Exception Layer** – Global error handling

---

## 🛠 Tech Stack

- Java 21
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database (In-Memory)
- Spring Validation
- Lombok
- SpringDoc OpenAPI (Swagger)
- Maven

---

## 📂 Project Structure

```
com.assignment.employeemanagement
│
├── controller
├── service
├── repository
├── entity
├── exception
└── EmployeemanagementApplication.java
```

---

## 📊 Employee Entity Structure

| Field        | Type        | Constraints                          |
|-------------|------------|--------------------------------------|
| id          | Long       | Auto-generated Primary Key           |
| firstName   | String     | Not Null                             |
| lastName    | String     | Not Null                             |
| email       | String     | Unique, Not Null, Valid Format       |
| department  | String     | Optional                             |
| salary      | Double     | Must be positive                     |
| joiningDate | LocalDate  | Date                                 |

---

## 🔗 API Endpoints

| Method | Endpoint | Description |
|--------|----------|------------|
| POST   | /api/employees | Create employee |
| GET    | /api/employees | Get all employees |
| GET    | /api/employees/{id} | Get employee by ID |
| PUT    | /api/employees/{id} | Full update employee |
| PATCH  | /api/employees/{id} | Partial update employee |
| DELETE | /api/employees/{id} | Delete employee |

---

## 🧪 Example Request (POST)

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "department": "IT",
  "salary": 50000,
  "joiningDate": "2024-01-01"
}
```

---

## ❗ Error Handling

The application implements global exception handling:

- 404 → Resource not found
- 400 → Validation errors
- 400 → Duplicate email
- 500 → Unexpected server errors

Example validation error response:

```json
{
  "firstName": "First name is required",
  "email": "must be a well-formed email address"
}
```

---

## 🗄 Database Configuration

The application uses an **H2 in-memory database**.

```properties
spring.datasource.url=jdbc:h2:mem:employeedb
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

### Access H2 Console:

http://localhost:8080/h2-console

JDBC URL:
```
jdbc:h2:mem:employeedb
```

---

## 📘 API Documentation (Swagger)

Swagger UI is available at:

http://localhost:8080/swagger-ui.html

This allows testing all APIs directly from the browser.

---

## ▶️ How to Run the Application

### Step 1: Clone Repository

```
git clone <repository-url>
cd employeemanagement
```

### Step 2: Build Project

```
mvn clean install
```

### Step 3: Run Application

```
mvn spring-boot:run
```

Application runs on:

http://localhost:8080

---

## 🧩 Design Decisions

- Used layered architecture for separation of concerns
- Used Spring Data JPA to reduce boilerplate code
- Implemented global exception handling for clean API responses
- Enforced unique email at database level
- Used Bean Validation for input validation
- Used Swagger for automatic API documentation

---

## 🔮 Future Improvements

- Add DTO layer for better API abstraction
- Add unit and integration tests
- Add MySQL production profile
- Add Docker containerization
- Add logging with SLF4J

---

## 📌 Microservice Readiness

- Standalone deployable application
- Own database
- Clean separation of layers
- RESTful API design
- Easily extensible for production setup

---
