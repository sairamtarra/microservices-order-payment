# Microservices - Order & Payment Service

This project demonstrates a basic microservices architecture using Spring Boot.

## 📦 Services

### 1. Order Service
- Handles order creation
- Communicates with Payment Service using OpenFeign
- Uses DTOs to avoid exposing entities
- Global Exception Handling implemented

### 2. Payment Service
- Handles payment processing
- Provides APIs consumed by Order Service
- Structured with Controller, Service, Repository, DTO, Exception layers

---

## 🔗 Communication

- Inter-service communication is done using **OpenFeign Client**
- Feign is enabled using `@EnableFeignClients`

---

## 🧱 Architecture Features

- Microservices-based design
- REST APIs
- DTO pattern
- Global Exception Handling
- Service-to-service communication

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- OpenFeign
- Maven

---

## 📁 Project Structure
microservices-order-payment
│
├── orderservice
└── paymentservice

---

## 🚀 How to Run

1. Start Payment Service
2. Start Order Service
3. Use Postman to test APIs

---

## 👨‍💻 Author

Sairam Tarra