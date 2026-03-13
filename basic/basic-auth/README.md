# Product Microservice (Basic Authentication)

This project demonstrates a **Spring Boot microservice secured using HTTP Basic Authentication**.

The service exposes product APIs where:

* **Read operations are public**
* **Write operations require authentication**

This project is useful for learning **Spring Security basics** before implementing more advanced authentication methods.

---

# Architecture

```text
Client (Postman / Browser)
        │
        ▼
Product Service (8080)
        │
        ▼
Database
```

Authentication is handled directly by **Spring Security using HTTP Basic Authentication**.

---

# Technologies

* Spring Boot
* Spring Security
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

| Method | Endpoint                          | Description            |
| ------ | --------------------------------- | ---------------------- |
| GET    | `/api/products`                   | Get all products       |
| GET    | `/api/products/{id}`              | Get product by id      |
| GET    | `/api/products/barcode/{barcode}` | Get product by barcode |

These endpoints **do not require authentication**.

---

# Protected Endpoints

| Method | Endpoint             | Description    |
| ------ | -------------------- | -------------- |
| POST   | `/api/products`      | Create product |
| PUT    | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

These endpoints require **Basic Authentication**.

---

# Setup Instructions

## 1. Clone Repository

```
git clone <repository-url>
cd product-basic-auth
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

# Default Credentials

```
username: admin
password: password
```

---

# Access Public API

Example request:

```
GET http://localhost:8080/api/products
```

Response:

```
200 OK
```

---

# Access Protected API

Example request:

```
POST http://localhost:8080/api/products
```

Headers:

```
Authorization: Basic <base64(username:password)>
Content-Type: application/json
```

Example body:

```json
{
 "name": "Milk",
 "barcode": "MILK123",
 "expireDate": "2027-01-01"
}
```

---

# Example Request Flow

## Public Request

```
Client
   │
   ▼
Product Service
   │
   ▼
Database
```

---

## Protected Request

```
Client
   │
   ▼
Spring Security
   │
Basic Authentication Check
   │
   ▼
Product Service
   │
   ▼
Database
```

---

# Security Model

| Endpoint            | Authentication       |
| ------------------- | -------------------- |
| GET APIs            | Public               |
| POST / PUT / DELETE | Basic Authentication |

---

# Limitations of Basic Authentication

* Credentials sent on every request
* Not suitable for distributed microservices
* No token expiration or refresh mechanism

Because of these limitations, production systems typically use:

* JWT authentication
* OAuth2 authorization servers
* API gateways

---

