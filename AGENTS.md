# Ecomera Notification Service

## Project context

This Java 17 / Spring Boot 3.5.11 MVC service consumes notification events from Kafka, exposes notification HTTP operations, persists notification records with Spring Data MongoDB, and uses Spring Mail/Thymeleaf for email rendering and delivery. It includes Spring Cloud Config, Eureka client, Vault, Actuator, Micrometer/Brave Zipkin, OpenFeign dependency, and Kafka test support. Code is under `src/main/java/com/ecomera/notification` (`consumer`, `controller`, `service`, `repository`, `entity`, `dto`, and `config`); the email template is in `src/main/resources/templates`. Tests are under `src/test`.

The repository contains Kafka, MongoDB, email, and discovery/config integration code; external brokers, database, mail service, and platform services are not guaranteed to be available.

## Engineering conventions

- Preserve the consumer/service/repository and controller boundaries. Keep event parsing and dispatch separate from notification persistence and delivery.
- Treat Kafka delivery, MongoDB, mail, and any downstream integration as failure-prone. Preserve event payload/topic behavior and define retry, duplicate, and error semantics from existing code rather than inventing guarantees.
- Keep API DTOs separate from Mongo documents and event DTOs. Validate HTTP input and map errors using existing conventions.
- Protect recipient details and message content; never log credentials, tokens, or unnecessary personal information.
- Use constructor injection, existing template and configuration conventions, and minimal dependencies. Do not add Liquibase guidance: no Liquibase dependency or changelog is present in this service.

## Testing and workflow

- Tests use JUnit 5/Spring Boot and `spring-kafka-test`. Follow current unit/controller test patterns; use embedded/test broker support only where it is configured and appropriate.
- Cover valid/invalid event payloads, duplicate or delivery failure behavior, Mongo persistence, rendering, and mail-provider errors as relevant.
- Inspect event contracts, configuration, tests, and security before editing. Run relevant tests and `./mvnw clean verify` (Windows: `./mvnw.cmd clean verify`); report actual results.
- Do not commit, push, merge, or deploy without explicit authorization.

## Definition of Done

- Notification behavior meets acceptance criteria without breaking event or HTTP contracts.
- Relevant event, persistence, delivery, and failure paths are tested; verification results are reported.
- Sensitive recipient/content data is protected and the diff is focused with no secrets.
