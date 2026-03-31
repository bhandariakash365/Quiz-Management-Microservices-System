# Quiz-Management-Microservices-System
Distributed Quiz Management System built using Spring Boot Microservices architecture with Feign Client and Service Discovery.
🚀 Distributed Quiz Management System

A Microservices-based Quiz Management System developed using Spring Boot.
This project demonstrates real-world implementation of service-to-service communication, service discovery, and scalable architecture.

🧩 Architecture Overview

This system is divided into multiple microservices:

Quiz Service – Manages quiz creation and retrieval
Question Service – Handles question storage and fetching
Service Registry – Used for service discovery
⚙️ Tech Stack
Java
Spring Boot
Spring Cloud
Feign Client
Netflix Eureka
REST APIs
MySQL
Maven
🔗 Microservices Communication
Implemented Feign Client for inter-service communication
Used Eureka Server for dynamic service registration and discovery
📌 Features
Create and manage quizzes
Fetch questions based on quiz ID
RESTful API design
Scalable and modular architecture
Service-to-service communication using Feign
▶️ How to Run
Start Eureka Server (Port: 8761)
Run Question Service (Port: 8082)
Run Quiz Service (Port: 8081)
Access APIs using Postman
🧪 Sample API Endpoints
GET /quiz/get/{id} → Get quiz by ID
GET /question/quiz/{id} → Get questions by quiz ID
💡 Learning Outcomes
Hands-on experience with Microservices architecture
Understanding of service discovery using Eureka
Implementation of Feign Client for REST communication
Debugging real-world distributed system issues
📈 Future Enhancements
Add API Gateway (Spring Cloud Gateway)
Implement Circuit Breaker (Resilience4j)
Add Authentication (JWT / Spring Security)
