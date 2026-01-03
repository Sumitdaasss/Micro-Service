# Micro-Service Project

## 📌 Overview
**Micro-Service Project** is a simple Spring Boot–based microservices application designed to demonstrate core microservices concepts such as service discovery, API gateway routing, inter-service communication, and distributed tracing.

The project follows a clean microservice architecture and uses **H2 Database** for simplicity and learning purposes.

---

## 🧩 Microservices Included

| Service Name | Description |
|--------------|------------|
| **service-registry** | Eureka Server for service discovery |
| **api-gateway** | Central entry point using Spring Cloud Gateway |
| **department-service** | Manages department-related APIs |
| **employee-service** | Manages employee-related APIs |

---

## 🏗️ Architecture Flow

Client  
⬇  
**API Gateway**  
⬇  
**Department Service / Employee Service**  
⬇  
**H2 Database**  

All services register themselves with **Eureka Server** and communicate using service names.

---

## ⚙️ Tech Stack

- Java 21  
- Spring Boot 3  
- Spring Cloud  
- Spring Cloud Gateway  
- Netflix Eureka  
- H2 Database  
- Spring Data JPA  
- Maven  

---

## 🔗 Important Dependencies Used

### 🔹 Service Registry (Eureka)
- `spring-cloud-starter-netflix-eureka-server`
- `spring-cloud-starter-netflix-eureka-client`

### 🔹 API Gateway
- `spring-cloud-starter-gateway`
- `spring-cloud-starter-netflix-eureka-client`

### 🔹 Microservices (Department & Employee)
- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `spring-cloud-starter-netflix-eureka-client`
- `com.h2database:h2`

### 🔹 Distributed Tracing
- **Zipkin** (for request tracing across microservices)

---

## 🗄️ Database
- **H2 In-Memory Database**
- Used for quick testing and development
- Accessible via H2 Console

---

## 🚀 How to Run the Project

### 1️⃣ Start Service Registry
```bash
service-registry
Eureka Dashboard:
👉 http://localhost:8761

2️⃣ Start API Gateway
bash
Copy code
api-gateway
3️⃣ Start Microservices
bash
Copy code
department-service
employee-service
🔍 Service Access
All requests go through API Gateway.

Example:

bash
Copy code
http://localhost:8080/api/departments
http://localhost:8080/api/employees
📊 Distributed Tracing (Zipkin)
Zipkin helps trace requests across microservices

Useful for debugging and monitoring

📁 Project Structure
Copy code
Micro-Service Project/
│
├── api-gateway/
├── department-service/
├── employee-service/
├── service-registry/
│
├── README.md
├── .gitignore
🎯 Purpose of This Project
Learn Microservices Architecture

Understand Eureka Service Discovery

Implement API Gateway routing

Practice inter-service communication

Gain hands-on experience with Zipkin tracing

Interview-ready microservices demo project

