---
name: integration-testing
description: Test notification service behavior involving Spring MVC, Kafka listener/producer integration, MongoDB, Thymeleaf, or mail delivery.
---

# Notification integration testing

1. Follow existing JUnit 5/Spring Boot tests and `spring-kafka-test` setup. Use unit tests for service logic and framework tests for listener/controller wiring.
2. Use controlled Kafka and Mongo test infrastructure where configured; do not depend on live external brokers, MongoDB, or mail servers in ordinary tests.
3. Cover valid/malformed event payloads, persistence, duplicate/failure behavior specified by the code, template rendering, and mail errors.
4. Avoid real recipient data and credentials. Keep tests deterministic and assert observable outcomes rather than timing.
5. Run targeted tests and `./mvnw clean verify` (Windows: `./mvnw.cmd clean verify`); report unavailable infrastructure separately.
