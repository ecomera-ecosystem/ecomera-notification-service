---
name: api-contract-review
description: Review notification HTTP endpoints or Kafka event payloads, including validation, status/error behavior, and consumer compatibility.
---

# Notification contract review

1. Inspect the controller/DTOs or Kafka topic, event DTO, and consumer code affected by the change.
2. Verify HTTP paths/methods, request and response fields, validation, status/error behavior, or event topic/schema and required fields.
3. Assess compatibility for event producers and API clients. Identify coordinated rollout needs for breaking payload changes.
4. Keep personal recipient information and message content out of logs and public error responses. Add contract-focused tests for valid and malformed cases.
