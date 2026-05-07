# Scalable Microservice Architecture with Spring Boot, Eureka & Docker Swarm

## Overview

This project demonstrates the implementation of a scalable microservice architecture using:

- Spring Boot
- Eureka Service Discovery
- Spring Cloud API Gateway
- MySQL
- Docker
- Docker Compose
- Docker Swarm

The system supports:
- Service discovery
- API routing
- Containerization
- Horizontal scaling
- Load balancing

---

# Architecture

```text
                +-------------------+
                |      Client       |
                +-------------------+
                          |
                          v
                +-------------------+
                |    API Gateway    |
                |      :8080        |
                +-------------------+
                          |
                          v
                +-------------------+
                |   Eureka Server   |
                |      :8082        |
                +-------------------+
                          |
          -----------------------------------
          |                                 |
          v                                 v
+-------------------+         +-------------------+
| Backend Instance1 |         | Backend Instance2 |
|       :8081       |         |       :8081       |
+-------------------+         +-------------------+
                |
                v
        +----------------+
        |     MySQL      |
        |      :3307     |
        +----------------+
```

---

# Technologies Used

| Technology | Purpose |
|---|---|
| Spring Boot | Microservice development |
| Eureka Server | Service discovery |
| Spring Cloud Gateway | API Gateway & routing |
| MySQL | Database |
| Docker | Containerization |
| Docker Compose | Multi-container setup |
| Docker Swarm | Container orchestration & scaling |
| Swagger/OpenAPI | API testing & documentation |
| Gradle | Build tool |

---

# Features

- REST APIs using Spring Boot
- MySQL database integration
- Swagger UI integration
- Eureka Service Discovery
- API Gateway routing
- Docker containerization
- Docker Compose setup
- Docker Swarm orchestration
- Backend service scaling
- Load balancing verification

---

# API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/save` | Save student data |
| GET | `/api/fetch` | Fetch all student data |
| GET | `/api/instance` | Get responding backend instance |

---

# Swagger UI

Access Swagger UI using:

```bash
http://localhost:8080/webjars/swagger-ui/index.html
```

---

# What I Learned

Through this project, I learned:

- Microservice architecture design
- Service discovery using Eureka
- API Gateway routing
- Inter-service communication
- Docker containerization
- Docker networking
- Docker Compose orchestration
- Docker Swarm scaling
- Load balancing concepts
- Spring Cloud integration
- API documentation using Swagger
- Deploying scalable backend systems

---

# Project Setup

## 1. Clone Repository

```bash
git clone https://github.com/your-username/your-repository-name.git
cd your-repository-name
```

---

# Build Applications

Build all Spring Boot projects.

## Backend Service

```bash
cd BackendService
gradlew build -x test
cd ..
```

## Eureka Server

```bash
cd EurekaServer
gradlew build -x test
cd ..
```

## API Gateway

```bash
cd ApiGateway
gradlew build -x test
cd ..
```

---

# Build Docker Images

```bash
docker build -t eureka-server:latest ./EurekaServer

docker build -t backend-service:latest ./BackendService

docker build -t api-gateway:latest ./ApiGateway
```

---

# Docker Swarm Initialization

Initialize Docker Swarm:

```bash
docker swarm init
```

---

# Deploy Docker Stack

```bash
docker stack deploy -c docker-compose.yml micro-stack
```

---

# Verify Running Services

```bash
docker stack services micro-stack
```

---

# Scale Backend Service

Scale backend service from 1 to 2 instances:

```bash
docker service scale micro-stack_backend-service=2
```

---

# Verify Eureka Dashboard

Open:

```bash
http://localhost:8082
```

You should see:
- API-GATEWAY
- BACKENDSERVICE (2 instances)

---

# Verify Load Balancing

Open repeatedly:

```bash
http://localhost:8080/api/instance
```

Different container IDs confirm load balancing.

---

# Docker Compose

```yaml
version: '3.8'

services:

  mysql-db2:
    image: mysql:8
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: testdb
    ports:
      - "3307:3306"

  eureka-server:
    image: eureka-server:latest
    ports:
      - "8082:8082"

  backend-service:
    image: backend-service:latest
    depends_on:
      - mysql-db2
      - eureka-server

  api-gateway:
    image: api-gateway:latest
    ports:
      - "8080:8080"
    depends_on:
      - backend-service
      - eureka-server
```

---

# Screenshots

## Eureka Dashboard
- Backend service scaled to 2 instances

## Swagger API Testing
- `/api/save`
- `/api/fetch`

## Load Balancing Verification
- `/api/instance`

---

# Future Improvements

- Kubernetes deployment
- CI/CD pipeline integration
- JWT authentication
- Monitoring with Prometheus & Grafana
- Centralized logging
- Config Server integration

---

# Author

Hariharan S K

Spring Boot | Microservices | Docker | Java Developer