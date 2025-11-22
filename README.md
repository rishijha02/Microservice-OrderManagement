# 🚀 Microservices Order Management System

A production-ready **Microservices Architecture** built using **Spring Boot**, enabling a full event-driven Order → Payment → Notification workflow using **Apache Kafka**, with **Spring Cloud Gateway** routing and **Eureka** service discovery.

---

## ✨ Features

- 📌 Distributed Microservices using Spring Boot 3.x
- 🔗 REST + Event-Driven Architecture using **Kafka**
- 🌍 API Gateway (single entry point for external clients)
- 🔎 Eureka Service Discovery for dynamic routing
- 💳 Order → Payment workflow using Kafka topics
- 🗄️ MySQL Database for persistence
- ⚙️ Load-balanced routing with `lb://` protocol
- ⛑️ Fault Tolerant, Scalable Design

---

## 🧩 Microservices Overview

| Service | Port | Responsibility |
|--------|------|----------------|
| 📦 Product Service | 8080 | Manages product data |
| 👤 Customer Service | 8081 | Manages customer info |
| 🧾 Order Service | 8082 | Creates orders + sends Kafka event |
| 💳 Payment Service | 8083 | Processes payments via Kafka |
| 🌐 API Gateway | 8084 | Routes all client requests |
| 📡 Eureka Server | 8761 | Service registry |
| 🔔 Notification Service | 8085 | Listens to payment result |

---

## 🧠 Architecture Flow

Client
↓
API Gateway (Routing)
↓
Order Service → Kafka Topic: order_created
↓
Payment Service → Kafka Topic: payment_done
↓
Notification Service → Alert Customer

Steps to Start Project
1. Start Eureka Server
2. start Gateway service
3. start rest of services 
