# Spring Boot Product Microservices – Security Approaches

This repository demonstrates **three different security approaches** for protecting a Spring Boot microservice that manages products.

Each project implements the **same Product API**, but with a **different authentication mechanism**:

1. **Basic Authentication**
2. **JWT Authentication**
3. **OAuth2 with API Gateway**

The goal of this repository is to show the **evolution of security architecture** from simple authentication to a **production-grade microservice security model**.

---

# Repository Structure

```text
product-security-examples/

├── product-basic-auth
│      Spring Boot service secured with HTTP Basic Authentication
│
├── product-jwt-auth
│      Spring Boot service secured with JWT tokens
│
├── oauth2-microservices
│      Full microservice architecture with OAuth2
│
│      ├── auth-server
│      ├── api-gateway
│      └── product-service
│
└── README.md
```

Each project includes its **own README.md** explaining setup and request flows.

---

# Product API (Common Across All Projects)

Base URL:

```text
/api/products
```

## Public Endpoints

| Method | Endpoint                          | Description            |
| ------ | --------------------------------- | ---------------------- |
| GET    | `/api/products`                   | Get all products       |
| GET    | `/api/products/{id}`              | Get product by id      |
| GET    | `/api/products/barcode/{barcode}` | Get product by barcode |

These endpoints are **public in all implementations**.

---

## Protected Endpoints

| Method | Endpoint             | Description    |
| ------ | -------------------- | -------------- |
| POST   | `/api/products`      | Create product |
| PUT    | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

These endpoints require **authentication** depending on the security model used.

---

# Security Implementations

## 1. Basic Authentication

Located in:

```text
product-basic-auth
```

Security is implemented using **HTTP Basic Authentication** provided by Spring Security.

### Request Flow

```text
Client
   │
Authorization: Basic base64(username:password)
   │
   ▼
Spring Security
   │
   ▼
Product Service
```

Characteristics:

* Simple to implement
* Credentials sent with every request
* Suitable for internal services or testing
* Not recommended for large distributed systems

Refer to:

```text
product-basic-auth/README.md
```

for full setup instructions.

---

## 2. JWT Authentication

Located in:

```text
product-jwt-auth
```

Authentication is performed through a **login endpoint** that generates a **JSON Web Token**.

### Request Flow

```text
Client
   │
   ▼
Login Endpoint
   │
   ▼
JWT Token Issued
   │
Authorization: Bearer <JWT>
   │
   ▼
Product Service
```

Characteristics:

* Stateless authentication
* No server-side sessions
* Common approach for REST APIs
* Token expiration handled by JWT

Refer to:

```text
product-jwt-auth/README.md
```

for setup instructions and authentication flow.

---

## 3. OAuth2 Microservice Architecture

Located in:

```text
oauth2-microservices
```

This project demonstrates a **production-style microservice security architecture** using:

* Spring Authorization Server
* Spring Cloud Gateway

### System Architecture

```text
Client
   │
   ▼
API Gateway
   │
   ▼
Product Service
   │
   ▼
Database
```

Authentication is handled by a separate service:

```text
Authorization Server
```

### Request Flow

```text
Client
   │
   │ Request Token
   ▼
Authorization Server
   │
   │ Returns JWT Access Token
   ▼
Client
   │
Authorization: Bearer <token>
   │
   ▼
API Gateway
   │
   │ Validate Token
   ▼
Product Service
```

Characteristics:

* Centralized authentication
* Token-based authorization
* Suitable for distributed microservices
* Gateway provides security boundary

Refer to:

```text
oauth2-microservices/README.md
```

for detailed setup instructions.

---

# Comparison of Security Approaches

| Feature                    | Basic Auth          | JWT    | OAuth2              |
| -------------------------- | ------------------- | ------ | ------------------- |
| Authentication Type        | Username / Password | Token  | Token               |
| Stateful                   | Yes                 | No     | No                  |
| Scalability                | Low                 | Medium | High                |
| Microservice Friendly      | No                  | Yes    | Yes                 |
| Centralized Authentication | No                  | No     | Yes                 |
| Production Use             | Limited             | Common | Enterprise Standard |

---

# How to Use This Repository

1. Choose the security model you want to explore.
2. Navigate to the corresponding project folder.
3. Follow the instructions in that project's **README.md**.

Example:

```text
cd product-jwt-auth
```

Then follow:

```text
product-jwt-auth/README.md
```

---

# Learning Path

This repository is designed to demonstrate a **progressive security architecture**:

```text
Basic Authentication
        │
        ▼
JWT Authentication
        │
        ▼
OAuth2 Microservice Security
```

Each step introduces more advanced concepts used in modern distributed systems.

---

# Technologies Used

* Java
* Spring Boot
* Spring Security
* Maven
* REST APIs

---

# Further details
Please consult the README files of each project for futher details. 

