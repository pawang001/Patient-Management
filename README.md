# 🏥 Patient Management System — Microservices Architecture

A scalable and resilient **Patient Management System** built with a **microservices** architecture. The system is fully containerized using Docker and leverages **event-driven** communication via Kafka, along with REST and gRPC for inter-service interaction.

---

## 📦 Microservices

Each service is independently deployable and communicates over a Docker network.

### 1. **API Gateway** (`api-gateway`)
- Entry point for all requests
- Handles routing and JWT validation
- Built with **Spring Cloud Gateway**

### 2. **Authentication Service** (`auth-service`)
- User registration and login
- Issues and validates **JWT tokens**
- Stores user credentials in **PostgreSQL**

### 3. **Patient Service** (`patient-service`)
- Manages patient data (CRUD)
- Publishes patient events to **Kafka**
- Exposes a **gRPC server** for other services

### 4. **Billing Service** (`billing-service`)
- Handles billing accounts
- Uses **gRPC** to communicate with the Patient Service

### 5. **Analytics Service** (`analytics-service`)
- Kafka consumer
- Processes patient events for analytics

---

## 🛠️ Tech Stack

| Category                | Technology                          |
|------------------------|--------------------------------------|
| Language               | Java 21                              |
| Framework              | Spring Boot 3                        |
| API Gateway            | Spring Cloud Gateway                 |
| Authentication         | Spring Security 6, JWT               |
| Databases              | PostgreSQL (2 instances)             |
| Messaging              | Apache Kafka, ZooKeeper              |
| Inter-Service Comm     | REST, gRPC                           |
| Containerization       | Docker, Docker Compose               |
| Build Tool             | Apache Maven                         |

---

## 🔌 API Endpoints

All APIs are routed through the **API Gateway**:  
`http://localhost:4004`

### 🧑‍💼 Auth Service

| Method | Endpoint         | Description          |
|--------|------------------|----------------------|
| POST   | `/auth/login`    | Login and get a JWT  |

### 🏥 Patient Service (Requires JWT)

> Header: `Authorization: Bearer <your_jwt>`

| Method | Endpoint         | Description             |
|--------|------------------|-------------------------|
| POST   | `/api/patients`  | Create a new patient    |
| GET    | `/api/patients`  | List all patients       |

---

## 📘 Swagger API Docs

Access OpenAPI (Swagger UI) documentation via API Gateway:

- **Auth Service**: [http://localhost:4004/api-docs/auth](http://localhost:4004/api-docs/auth)
- **Patient Service**: [http://localhost:4004/api-docs/patients](http://localhost:4004/api-docs/patients)

---
