# Product Microservice System (OAuth2 + API Gateway)

This project demonstrates a **secure microservice architecture** using:

* Spring Boot 3
* OAuth2 JWT Authentication
* API Gateway
* Resource Server
* Authorization Server

The system protects **write operations** while keeping **read operations public**.

---

# Architecture

```
Client (Postman / Browser)
        │
        ▼
API Gateway (8080)
        │
        ▼
Product Resource Server (8082)
        │
        ▼
Database
```

Authentication is handled by a separate service:

```
Authorization Server (9000)
```

The system uses:

* Spring Boot
* Spring Security
* OAuth2 JWT
* API Gateway routing

---

# Services

| Service                 | Port | Responsibility                    |
| ----------------------- | ---- | --------------------------------- |
| Authorization Server    | 9000 | Issues JWT access tokens          |
| API Gateway             | 8080 | Routes requests and validates JWT |
| Product Resource Server | 8082 | Business logic for products       |

---

# Product API

Base URL:

```
/api/products
```

## Public Endpoints

| Method | Endpoint                          | Description            |
| ------ | --------------------------------- | ---------------------- |
| GET    | `/api/products`                   | Get all products       |
| GET    | `/api/products/{id}`              | Get product by id      |
| GET    | `/api/products/barcode/{barcode}` | Get product by barcode |

These endpoints **do not require authentication**.

---

## Protected Endpoints

| Method | Endpoint             | Description    |
| ------ | -------------------- | -------------- |
| POST   | `/api/products`      | Create product |
| PUT    | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

These endpoints **require an OAuth2 access token**.

---

# Project Structure

```
product-microservices/

 ├── auth-server
 │      OAuth2 Authorization Server
 │
 ├── api-gateway
 │      Routes requests and validates JWT
 │
 ├── product-service
 │      Product resource server
 │
 └── README.md
```

---

# Setup Instructions

## 1. Clone Repository

```
git clone <repository-url>
cd product-microservices
```

---

## 2. Start Services

Start services **in this order**:

```
1. Authorization Server
2. Product Resource Server
3. API Gateway
```

Example:

```
cd auth-server
mvn spring-boot:run
```

```
cd product-service
mvn spring-boot:run
```

```
cd api-gateway
mvn spring-boot:run
```

---

# Verify Authorization Server

Open in browser:

```
http://localhost:9000/.well-known/openid-configuration
```

You should see OAuth metadata.

---

# Obtain Access Token

Request a token from the authorization server.

### Request

```
POST http://localhost:9000/oauth2/token
```

Authorization:

```
Basic Auth
username: product-client
password: secret
```

Body (x-www-form-urlencoded):

```
grant_type=client_credentials
scope=product.write
```

### Response

```
{
 "access_token": "eyJhbGciOiJSUzI1NiIs...",
 "token_type": "Bearer",
 "expires_in": 300
}
```

Copy the **access_token**.

---

# Access Public APIs

Example:

```
GET http://localhost:8080/api/products
```

Expected result:

```
200 OK
```

---

# Access Protected APIs

Example:

```
POST http://localhost:8080/api/products
```

Headers:

```
Authorization: Bearer <access_token>
Content-Type: application/json
```

Body:

```
{
 "name": "Milk",
 "barcode": "MILK123",
 "expireDate": "2027-01-01"
}
```

Expected result:

```
200 OK
```

---

# Complete Request Flow

## 1. Client Requests Token

```
Client
   │
   ▼
Authorization Server (9000)
```

The authorization server authenticates the client and returns a **JWT access token**.

---

## 2. Client Calls API Gateway

```
Client
   │
   ▼
API Gateway (8080)
```

The client includes:

```
Authorization: Bearer <JWT>
```

---

## 3. Gateway Validates Token

The gateway:

1. Retrieves public keys from the authorization server
2. Verifies JWT signature
3. Extracts scopes and authorities
4. Forwards request to the product service

---

## 4. Resource Server Handles Request

```
API Gateway
   │
   ▼
Product Service (8082)
```

The product service performs business logic and returns the response.

---

# Security Model

| Endpoint Type | Access              |
| ------------- | ------------------- |
| Public APIs   | No authentication   |
| Write APIs    | OAuth2 JWT required |

Scopes used:

```
product.read
product.write
```

---

# Example Test Flow (Postman)

1. Request Token
2. Copy access token
3. Call protected endpoints with

```
Authorization: Bearer <token>
```

---

# Technologies Used

* Spring Boot
* Spring Security
* OAuth2
* JWT
* API Gateway
* Maven

---

# Future Improvements

Possible production improvements:

* Database-backed client registration
* User authentication
* Role-based access control
* Token relay in gateway
* Refresh tokens
* Service discovery
* Distributed tracing

---



