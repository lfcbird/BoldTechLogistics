# Bold Logistics Back-End MVP

**Bold Technology Solutions Inc. — Logistics Automation Platform**

Bold Logistics Back-End MVP is a Spring Boot REST API prototype for a logistics automation platform designed for small and mid-sized transportation businesses. It supports customer records, transportation orders, dispatch assignments, driver and vehicle records, document tracking, notifications, and dashboard metrics.

This repository is an early-stage MVP for technical validation and continued development. It is not production-ready without additional security, testing, deployment, monitoring, and compliance upgrades.

---

## Technology Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3 |
| API | REST APIs |
| Persistence | Spring Data JPA |
| Local Database | H2 in-memory database |
| Production Database Target | PostgreSQL |
| API Documentation | Swagger / OpenAPI |
| Build Tool | Maven |

---

## Core Modules

- Authentication demo endpoint
- Dashboard summary
- Customer management
- Transportation order management
- Dispatch assignment
- Driver management
- Vehicle management
- Document tracking
- Notification records

---

## Requirements

Install the following before running the project:

- Java 17 or higher
- Maven 3.9 or higher

Check versions:

```bash
java -version
mvn -version
```

---

## Run Locally

From the backend project root, run:

```bash
mvn spring-boot:run
```

The backend will start at:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

H2 Console:

```text
http://localhost:8080/h2-console
```

H2 JDBC URL:

```text
jdbc:h2:mem:logisticsdb
```

Username:

```text
sa
```

Password: leave blank.

---

## Demo Login

The MVP includes a simple demo login endpoint. This is not production authentication.

```text
Email: admin@boldtech.local
Password: admin123
```

Production security should replace this with Spring Security, password hashing, JWT authentication, and role-based authorization.

---

## Main API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health` | Health check |
| POST | `/api/auth/login` | Demo login |
| GET | `/api/dashboard/summary` | Dashboard metrics |
| GET | `/api/customers` | List customers |
| POST | `/api/customers` | Create customer |
| GET | `/api/orders` | List transportation orders |
| POST | `/api/orders` | Create transportation order |
| PATCH | `/api/orders/{id}/status?status=DELIVERED` | Update order status |
| GET | `/api/dispatches` | List dispatch records |
| POST | `/api/dispatches` | Create dispatch assignment |
| PATCH | `/api/dispatches/{id}/status?status=IN_PROGRESS` | Update dispatch status |
| GET | `/api/drivers` | List drivers |
| POST | `/api/drivers` | Create driver |
| GET | `/api/vehicles` | List vehicles |
| POST | `/api/vehicles` | Create vehicle |
| GET | `/api/documents` | List document records |
| POST | `/api/documents` | Create document record |
| GET | `/api/notifications` | List notifications |

---

## Example Requests

Create customer:

```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "companyName": "Demo Logistics Customer",
    "contactName": "Operations Manager",
    "phone": "(000) 000-0000",
    "email": "demo-logistics@example.com",
    "address": "Sample Address, IL"
  }'
```

Create order:

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "pickupAddress": "Chicago, IL",
    "deliveryAddress": "Dallas, TX"
  }'
```

---

## Project Structure

```text
src/main/java/com/boldtech/logistics
 ├── config
 ├── controller
 ├── dto
 ├── entity
 ├── repository
 └── service
```

| Package | Purpose |
|---|---|
| `controller` | REST API endpoints |
| `service` | Business logic |
| `repository` | JPA database access |
| `entity` | Database models |
| `dto` | Request and response objects |
| `config` | Application configuration and demo data |

---

## Production Upgrade Roadmap

- Replace demo login with Spring Security and JWT
- Add password hashing
- Add role-based permissions
- Switch H2 to PostgreSQL
- Add Flyway or Liquibase migrations
- Add file upload and cloud storage, such as AWS S3
- Add audit logs
- Add unit and integration tests
- Add Dockerfile and Docker Compose
- Add CI/CD pipeline
- Add monitoring and structured logging

---

## License

Copyright © 2026 Bold Technology Solutions Inc. All rights reserved.
