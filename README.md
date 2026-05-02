# Spring Boot Microservices - M9 & M10

This project demonstrates a **complete microservices architecture** using:

- Service Discovery using Eureka (M9)
- Inter-service communication using Feign Client
- API Gateway using Spring Cloud Gateway (M10)
- Global Filter for request validation (basic security)

---

# Project Structure
m9-eureka-server
m9a (Client Service)
m9b (Client Service)
m9-api-gateway

m10-api-gateway (with Global Filter)

---

# M9 - Service Discovery using Eureka

## Concept

- Services register themselves to Eureka Server
- Other services discover them using **service name**
- No need to hardcode URLs

---

## Components

### 1️ Eureka Server
- Runs on port **8761**
- Acts as **Service Registry**

---

### 2️ M9a (Client Service)
- Uses **Feign Client**
- Calls M9b using service name (`m9b`)

---

### 3️ M9b (Client Service)
- Provides REST endpoints:
  - `/info`
  - `/tnc`

---

###  Flow
User → M9a → Feign Client → Eureka → M9b → Response

---

# M10 - API Gateway + Global Filter

##  Concept

- Single entry point for all services
- Routes requests dynamically using service names
- Applies filters for security/logging

---

##  API Gateway Config

```yaml
routes:
  - id: api-1
    uri: lb://m9a
    predicates:
      - Path=/pro

  - id: api-2
    uri: lb://m9b
    predicates:
      - Path=/info,/tnc
```

---

## Global Filter (Security Layer)

## Purpose:
Allows only requests with valid secret header

## Logic:
if(!headers.containsHeader("secret"))
    reject request

if(header value != "29c47f2")
    reject request

---

## Gateway Flow
User → API Gateway → Global Filter → Route → Service → Response

---

## API Testing

### Valid Request

- **Endpoint:** `GET http://localhost:7777/pro`  
- **Header:** `secret = 29c47f2`

---

## Screenshots

### M10 API Gateway

![M10 API Gateway](./snapshots/m10-api-gateway.png)

---

### Eureka Server Dashboard

![Eureka Server](./snapshots/eureka-server.png)

---

### Invalid Request

- Missing header → Rejected  
- Wrong value → Rejected  

---

## Key Features

1. Service Discovery (Eureka)  
2. Load Balancing (lb://)  
3. Feign Client Communication  
4. API Gateway Routing  
5. Global Filter (Basic Authentication)

---

## Run Order

- Start Eureka Server  
- Start M9b  
- Start M9a  
- Start API Gateway (M10)

---

## Tech Stack

- Java  
- Spring Boot  
- Spring Cloud  
- Eureka Server  
- OpenFeign  
- Spring Cloud Gateway  
- WebFlux  

---

## Learning Outcome

- Implement service discovery  
- Enable inter-service communication  
- Configure API Gateway  
- Apply Global Filters for security  

---

## Author

**Nayan**  
B.Tech CSE | Backend Developer (Java + Spring Boot)
