# E-Commerce Backend API

This project is a simple **E-Commerce Backend API** built using **Spring Boot** and **MongoDB**.  
It provides APIs for managing products, cart, orders, and payments using a **mock payment service**.

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data MongoDB
- MongoDB
- Postman

---

## Features

- Create and list products
- Add items to cart
- View and clear cart
- Create orders from cart
- Initiate payment (mock)
- Webhook-based order status update
- Order history by user
- Product search by name

---

## Project Structure

com.srujan.e_commerce<br>
│<br>
├── controller<br>
├── service<br>
├── repository<br>
├── model<br>
├── dto<br>
├── webhook<br>
├── client<br>
├── config<br>
└── ECommerceApplication.java<br>


---

## Prerequisites

- Java 17
- MongoDB running locally
- Postman for API testing

---

## How to Run

1. Clone the repository
2. Start MongoDB
3. Run `ECommerceApplication.java`
4. Server runs on:

http://localhost:8080


---

## API Endpoints

### Product APIs

POST /api/products <br> 
GET /api/products<br>
GET /api/products/search?q=laptop<br>


---

### Cart APIs

POST /api/cart/add<br>
GET /api/cart/{userId}<br>
DELETE /api/cart/{userId}/clear<br>


---

### Order APIs

POST /api/cart/add<br>
GET /api/cart/{userId}<br>
DELETE /api/cart/{userId}/clear<br>


---

### Payment APIs

POST /api/payments/create<br>
POST /api/webhooks/payment<br>


---

## Payment Handling

- Uses a mock payment service
- No external payment gateway or API keys
- Webhook updates payment and order status

---

## Notes

- MongoDB uses reference-based relationships
- `userId` is used directly without authentication
- Focus is on backend API flow and business logic

---
