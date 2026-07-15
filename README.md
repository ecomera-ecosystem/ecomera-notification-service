# Ecomera Notification Service

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.11-brightgreen?logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.0.1-6DB33F?logo=spring&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-7-47A248?logo=mongodb&logoColor=white)
![Kafka](https://img.shields.io/badge/Kafka-Enabled-231F20?logo=apachekafka&logoColor=white)
![MailHog](https://img.shields.io/badge/Email-MailHog-CC0000?logo=maildotru&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow?logo=open-source-initiative&logoColor=white)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=ecomera-notification-service&metric=coverage)](https://sonarcloud.io/summary/new_code?id=ecomera-notification-service)
[![Quality Gate](https://sonarcloud.io/api/project_badges/measure?project=ecomera-notification-service&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=ecomera-notification-service)

Notification management microservice for the Ecomera ecosystem. Handles event-driven notification delivery via Kafka, email dispatch through Thylameaf templates, and a REST API for managing user notifications.

---

## Tech Stack

- **Spring Boot 3.5.11** — REST API, dependency injection
- **Spring Cloud** — Service registration (Eureka), Config client
- **MongoDB** — Notification persistence
- **Apache Kafka** — Event-driven message consumption
- **Thymeleaf** — Email template rendering
- **JavaMail** — Email delivery via MIME
- **MailHog** — Email testing (dev)

## Features

- Event-driven notification consumption from Kafka
- Email delivery with HTML templates (Thymeleaf)
- Full CRUD REST API for user notifications
- Mark-as-read lifecycle management
- Notification status tracking (PENDING, SENT, FAILED, READ)
- Multiple notification types (EMAIL, SMS, PUSH)
- Swagger / OpenAPI documentation

## API Endpoints

| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/v1/notifications` | Create a new notification |
| GET | `/api/v1/notifications` | Get all notifications for current user |
| GET | `/api/v1/notifications/{id}` | Get a single notification |
| PUT | `/api/v1/notifications/{id}` | Update a notification |
| PATCH | `/api/v1/notifications/{id}/read` | Mark as read |
| DELETE | `/api/v1/notifications/{id}` | Delete a notification |

## Architecture Flow

```
Order Service   --Kafka-->  Notification Consumer --> Notification Service --> MongoDB
Payment Service --Kafka-->  (same consumer)         (same)                    + Email (MailHog)
                            REST API <-----------  (same)
```

## Getting Started

### Prerequisites

- Java 17
- MongoDB (or Docker for MailHog)
- Kafka (or Docker)

### Run tests

```bash
./mvnw clean verify
```
