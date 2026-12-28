---
name: spring-boot-feature
description: Implement or extend notification HTTP, event-consumer, persistence, email-rendering, or delivery behavior in this service.
---

# Notification feature workflow

1. Trace the change through event DTO/consumer, service, Mongo repository/document, controller, and Thymeleaf/mail integration as applicable.
2. Preserve event topic and payload compatibility and existing HTTP behavior. Keep event DTOs, API DTOs, and Mongo documents distinct.
3. Define behavior for malformed, duplicate, and failed deliveries from existing requirements; do not invent exactly-once or retry guarantees.
4. Protect recipient addresses and message content in logs and responses. Keep mail credentials externalized.
5. Add tests for valid and invalid inputs, persistence, rendering, and failure paths. Run targeted tests and `./mvnw clean verify` (Windows: `./mvnw.cmd clean verify`).
