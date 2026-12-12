![CI](https://github.com/longnight-a11y/E-commerce-order-API-SpringBoot/actions/workflows/ci.yml/badge.svg)

# E-commerce Order API (Under development 2026/11/29)

## Overview

This is a RESTful API that simulates real-world e-commerce platform,
where:
- All users can buy products 
- Only sellers and admin users can sell and manage products
- All users can manage their orders and cart items safely

This application is developed with **Sping Boot 4.x**, 
**Java25**, and **PostgreSQL**.

During the development of this project, I focused on:
- Safety and scalability
- Open-Closed Principle
- Proper exception handling
- Bean validation
- Layered architecture
- Docker compose
- JWT authentication
- JPA relationships
- Spring Security
- Pagination
- Prevention of race condition using pessimistic lock
- Prevention of N + 1 problem by optimizing JPA repositories

---
## Features

### Authentication
- Role-based authentication regulates which features users can use based on their roles
- JWT authentication ensures only authenticated users can access to specific endpoints

### Product Management
- Sell new products (seller and admin only)
- View all/only specific seller's/category's products using pagination
- View a single product found by product ID
- Update my product (by using PATCH, users can modify only the fields they want)(seller and admin only)
- Delete my own product (seller and admin only)

### Cart Management
- Add products in my cart
- View all items in my cart using pagination
- Update quantity of cart item
- Remove an item from my cart

### Order Management
- Create orders (checkout all cart items / buy a product now)
- View all/specific orders
- Cancel orders

### User Interface
- OpenAPI/SwaggerUI documentation

### Exception Handling

- Exceptions are handled centrally using `@RestControllerAdvice` 
(GlobalExceptionHandler) and appropriately returned as
`ProblemDetail` responses

For example:
- 401 Unauthorized — Authentication failed
- 403 Forbidden — User is not authorized
- 404 Not Found — Resource does not exist
- 409 Conflict — Data already exists
- 422 Unprocessable Entity — Validation error

### Asynchronous Operation
- Create and send a order notification in a separate thread

### Technical Highlights
- Using pagination to display lists of
products, category, cart items, and orders for scalability
---
## Spring Security

Architecture: 

```
Client
  │
  │ Authorization: Bearer <JWT>
  ↓
Spring Security
  │
  ├─ BearerTokenAuthenticationFilter
  │
  ├─ JwtAuthenticationProvider
  │
  ├─ JwtDecoder (validate JWT signiture and expiration)
  │
  ├─ JwtAuthenticationConverter (converts JWT claims into Spring Security Authorities)
  │       ↓
  │    ROLE_CUSTOMER
  │    ROLE_SELLER
  │    ROLE_ADMIN
  │
  ↓
SecurityContextHolder (SecurityContext stores authentication information)
  │
  ↓
AuthorizationFilter
  │
  │
  ↓
Controller
  ↓
Service
```

---
## API Endpoints

### Authentication
- Login | POST /auth/login

### User
- Create User | POST /users
- Get My Information | GET /users/me

### Product
- Sell New Product (SELLER or ADMIN only) | POST /products
- Get All Product List | GET /products
- Get a Single Product | GET /products/{productId}
- Get Product List of a Specific Seller | GET /products/seller/{sellerId}
- Get Product List of a Specific Category | GET /products/category/{categoryId}
- Update Product | PATCH /products/{productsId}
- Delete Product | DELETE /products/{productId}

### Cart
- Add Item to My Cart | POST /cart
- Get My Cart Items | GET /cart
- Update Quantity of Cart Item | PUT /cart/{productId}
- Remove Cart Item | DELETE /cart/{productId}

### Category
- Crate New Category (SELLER or ADMIN only) | POST /category
- Get All Categories | GET /category

### Order
- Checkout All Cart Items | POST /order/checkout
- Buy a Product Right Now | POST /order/buy-now
- Get My Orders | GET /order
- Get an Order | GET /order/{orderId}
- Cancel an Order | POST /order/{orderId}/cancel

### Admin (ADMIN only)
- Update Category | PATCH /admin/category/{categoryId}

---
## API Examples

---
## Databases

---
## Future Improvements

---
## Author 
- Mirai (longnight-a11y)
