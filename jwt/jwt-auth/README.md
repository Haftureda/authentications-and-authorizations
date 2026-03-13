# Product Microservice (JWT Authentication)

This project demonstrates a **Spring Boot microservice secured using JSON Web Tokens (JWT)**.

The service exposes product APIs where:

* **Read operations are public**
* **Write operations require a JWT token**

Authentication is performed through a **login endpoint**, which generates a signed JWT.

---

# Architecture

```text
Client (Postman / Browser)
        │
        ▼
Authentication Endpoint
        │
        ▼
JWT Token
        │
        ▼
Product Service
        │
        ▼
Database
```

---

# Technologies

* Spring Boot
* Spring Security
* JWT
* Spring Data JPA
* H2 Database
* Maven

---

# Product API

Base URL:

```
/api/products
```

---

# Public Endpoints

| Method | Endpoint                          | Description                        |
| ------ | --------------------------------- | ---------------------------------- |
| POST   | `/auth/login`                     | Authenticate user and generate JWT |
| GET    | `/api/products`                   | Get all products                   |
| GET    | `/api/products/{id}`              | Get product by id                  |
| GET    | `/api/products/barcode/{barcode}` | Get product by barcode             |

---

# Protected Endpoints

| Method | Endpoint             | Description    |
| ------ | -------------------- | -------------- |
| POST   | `/api/products`      | Create product |
| PUT    | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

These endpoints require a **JWT token**.

---

# Setup Instructions

## 1. Clone Repository

```
git clone <repository-url>
cd product-jwt-auth
```

---

## 2. Run Application

```
mvn spring-boot:run
```

Application starts on:

```
http://localhost:8080
```

---

# Authentication

Login to obtain a JWT.

### Request

```
POST http://localhost:8080/auth/login
```

Body:

```json
{
 "username": "admin",
 "password": "password"
}
```

---

# Example Response

```json
{
 "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

Copy the token value.

---

# Access Protected APIs

Example request:

```
POST http://localhost:8080/api/products
```

Headers:

```
Authorization: Bearer <token>
Content-Type: application/json
```

Body:

```json
{
 "name": "Milk",
 "barcode": "MILK123",
 "expireDate": "2027-01-01"
}
```

---

# Request Flow

## Step 1 — Login

```
Client
   │
   ▼
/auth/login
   │
   ▼
JWT Token Returned
```

---

## Step 2 — Call Protected API

```
Client
   │
Authorization: Bearer <JWT>
   │
   ▼
Spring Security Filter
   │
JWT Validation
   │
   ▼
Product Service
   │
   ▼
Database
```

---

# JWT Structure

A JWT contains three parts:

```
HEADER.PAYLOAD.SIGNATURE
```

Example:

```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9
.
eyJzdWIiOiJhZG1pbiIsImlhdCI6MTY5OTk5OTk5OX0
.
signature
```

---

# Security Model

| Endpoint    | Authentication    |
| ----------- | ----------------- |
| Public APIs | No authentication |
| Write APIs  | JWT required      |

---

# Advantages of JWT

* Stateless authentication
* No server-side sessions
* Suitable for microservices
* Works well with API gateways

---

# Limitations

* No built-in token revocation
* Token expiration must be managed
* Key management required

These limitations are addressed in more advanced architectures using **OAuth2 authorization servers**.

---
