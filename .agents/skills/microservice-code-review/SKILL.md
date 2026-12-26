---
name: microservice-code-review
description: Review notification changes for event compatibility, delivery and duplicate handling, privacy, persistence, and regressions.
---

# Notification service code review

Review the diff and report actionable findings by severity; do not rewrite code unless asked.

- Check Kafka topic/payload compatibility, listener error behavior, duplicate handling, and claims about retry or delivery guarantees.
- Check Mongo persistence and document/DTO boundaries.
- Check email rendering, recipient/content privacy, credential handling, and mail failure behavior.
- Check HTTP validation, errors, security, and response compatibility.
- Check tests cover malformed events and relevant delivery/persistence failures; state external systems not verified.
