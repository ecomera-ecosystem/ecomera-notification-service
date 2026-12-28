# AI-assisted development

`AGENTS.md` is the shared repository guide for Codex and other coding agents. Task-specific Skills live at `.agents/skills/<skill-name>/SKILL.md`; YAML `name` and `description` help Codex select matching workflows. Contributors may invoke a Skill explicitly when their Codex interface supports it.

Keep Skills focused on recurring notification workflows, self-contained, and free of duplicated repository-wide rules. Validate frontmatter when the Agent Skills validator is available. Keep event schemas, delivery semantics, Mongo and test guidance synchronized with implementation; do not claim external Kafka, Mongo, or mail infrastructure is running without verification.

State acceptance criteria and delivery assumptions in AI requests. Review the focused diff, privacy/security behavior, and actual test results. Commit, push, merge, and deploy only with explicit authorization.
