# 🚀 Spring Microservices Project

A microservices-based application built with **Spring Boot 3.5** and **Spring Cloud 2025**, featuring a centralized config server, API gateway, and backend services.

---

## 🏗️ Architecture

```
                          ┌──────────────────┐
                          │   Config Server  │
                          │  (port 8888)     │
                          │  ← GitHub Repo   │
                          └────────┬─────────┘
                                   │ provides config
                   ┌───────────────┼───────────────┐
                   │               │               │
           ┌───────▼──────┐ ┌──────▼──────┐        │
           │ product-svc  │ │  user-svc   │        │
           │  (port 8383) │ │ (port 8181) │        │
           └───────▲──────┘ └──────▲──────┘        │
                   │               │               │
           ┌───────┴───────────────┴───────┐       │
           │         API Gateway           │       │
           │         (port 8282)           │       │
           └───────────────────────────────┘       │
```

### Services

| Service          | Port | Description                                              |
|------------------|------|----------------------------------------------------------|
| `config-server`  | 8888 | Central configuration server (backed by GitHub repo)     |
| `api-gateway`    | 8282 | Spring Cloud Gateway — routes requests to microservices  |
| `product-service`| 8383 | Manages products, backed by PostgreSQL (`product_db`)    |
| `user-service`   | 8181 | Manages users, backed by PostgreSQL (`user_db`)          |

---

## ⚙️ Configuration

Centralized configuration is stored in a separate GitHub repo:  
📁 **[tochratana/config-server](https://github.com/tochratana/config-server)** (`/config` folder)

| File                          | Applies To        |
|-------------------------------|-------------------|
| `config/application.yml`      | All services      |
| `config/product-service.yaml` | product-service   |
| `config/user-service.yaml`    | user-service      |

The `config-server` clones this repo on startup and serves configs to client services via:  
`GET http://localhost:8888/{service-name}/{profile}`

---

## 🛣️ API Routes (via Gateway on port 8282)

| Method | Path                        | Routes To         |
|--------|-----------------------------|-------------------|
| ANY    | `/api/v1/products/**`       | product-service   |
| ANY    | `/users/**`                 | user-service (path rewritten to `/api/v1/users/**`) |

---

## 🧰 Tech Stack

- **Java 21**
- **Spring Boot 3.5**
- **Spring Cloud 2025.0.0**
  - Spring Cloud Config Server
  - Spring Cloud Gateway (WebFlux)
- **PostgreSQL** (product & user databases)
- **Gradle**
- **Docker / Docker Compose**

---

## 🚀 Running Locally

> ⚠️ **Startup order matters!** Always start `config-server` first.

### Prerequisites
- Java 21+
- PostgreSQL running locally
  - `product_db` on port `5434`
  - `user_db` on port `5433`

### Step 1 — Start Config Server
```bash
cd config-server
./gradlew bootRun
```
Verify it's working:
```bash
curl http://localhost:8888/product-service/default
curl http://localhost:8888/user-service/default
```

### Step 2 — Start Backend Services
```bash
# Terminal 1
cd product-service && ./gradlew bootRun

# Terminal 2
cd user-service && ./gradlew bootRun
```

### Step 3 — Start API Gateway
```bash
cd api-gateway
./gradlew bootRun
```

### Test the APIs
```bash
# Products
curl http://localhost:8282/api/v1/products/get-all

# Users
curl http://localhost:8282/users/get-all
```

---

## 🐳 Running with Docker Compose

```bash
docker-compose up --build
```

| Service          | Docker Port |
|------------------|-------------|
| `api-gateway`    | 8080        |
| `user-service`   | 8081        |
| `product-service`| 8082        |

Test via Docker:
```bash
curl http://localhost:8080/api/v1/products/get-all
curl http://localhost:8080/users/get-all
```

---

## 📁 Project Structure

```
spring-micro/
├── config-server/          # Spring Cloud Config Server
├── api-gateway/            # Spring Cloud Gateway
├── product-service/        # Product REST API + PostgreSQL
├── user-service/           # User REST API + PostgreSQL
└── docker-compose.yaml     # Multi-service Docker setup
```

---

## 🔗 Related Repositories

- **Config Repo**: [tochratana/config-server](https://github.com/tochratana/config-server) — stores all externalized YAML configurations
