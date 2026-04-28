# Bold Logistics MVP

**Bold Technology Solutions Inc. — Logistics Automation Platform**

Bold Logistics MVP is a Spring Boot-based logistics automation prototype designed to help small and mid-sized transportation businesses manage daily operations more efficiently. The platform supports customer management, order tracking, dispatch coordination, driver and vehicle records, document tracking, notifications, and dashboard-level business visibility.

This project is an early-stage MVP that demonstrates the technical foundation for a secure, scalable logistics automation system.

---

## Overview

The platform is designed for transportation and logistics businesses that need a practical digital system to replace manual workflows, spreadsheets, disconnected communication, and paper-based tracking.

The current MVP includes:

- Spring Boot backend
- H2 in-memory database for local testing
- Static web frontend served by Spring Boot
- Dashboard UI
- Customer management
- Order management
- Dispatch management
- Driver and vehicle management
- Document tracking
- Notification records
- Swagger/OpenAPI documentation
- Demo data for HTL Auto Transport Inc. and Hi5 Nails & Spa

---

## Technology Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot |
| API | REST APIs |
| Database | H2 for local demo, PostgreSQL-ready |
| Documentation | Swagger / OpenAPI |
| Frontend | Static HTML, CSS, JavaScript served by Spring Boot |
| Build Tool | Maven |
| Architecture Style | Layered Spring Boot MVP |

---

## Core Features

### Dashboard

The dashboard provides a high-level view of operational activity, including customers, orders, dispatches, documents, and notifications.

### Customer Management

Users can manage customer records, including company name, contact information, email, phone number, and address.

### Order Management

Users can create and track transportation orders, including pickup location, delivery location, customer information, and order status.

### Dispatch Management

The dispatch module connects orders with drivers and vehicles. It supports dispatch status updates such as scheduled, in progress, and delivered.

### Driver and Vehicle Records

The system stores driver and vehicle information to support dispatch coordination and operational visibility.

### Document Tracking

The document module tracks transportation-related documents such as bill of lading, proof of delivery, and other business records.

### Notifications

The notification module stores customer or internal notification records for communication tracking.

---

## Requirements

Before running the project, make sure the following tools are installed:

- Java 17 or higher
- Maven 3.9 or higher

Check your versions:

```bash
java -version
mvn -version