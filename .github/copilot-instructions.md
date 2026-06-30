# Copilot Instructions for SubroAI

## Project context
- This repository is a miniature capstone PoC for a subrogation triage solution called SubroAI.
- The goal is to build a simple, demo-friendly prototype that demonstrates business value rather than a full-scale enterprise system.

## Technology choices
- Use Java 21.
- Use Spring Boot 3.5.15.
- Use Spring Data JPA for persistence.
- Use H2 in-memory database for the prototype.
- Keep the implementation lightweight and focused on the demo experience.

## Scope guidance
- Do not add full production-grade integrations unless explicitly requested.
- Do not introduce containerization, live LLM integration, or heavy enterprise infrastructure for this prototype.
- Prefer a simple architecture that is easy to explain in a presentation.

## Product direction
- Frame the solution as an AI-like decision support prototype.
- Use structured rules, heuristics, and polished outputs to create an AI-assisted feel.
- Keep the human-in-the-loop approach explicit: analysts review and decide, while the system helps prioritize and explain.

## Implementation preferences
- Favor clarity, demo value, and maintainability over complexity.
- Keep the UI simple and usable for a short live demo.
- Use sample claim data and realistic business scenarios.
- Make the workflow easy to understand for non-technical stakeholders.
- Use Indian rupees (₹) in the UI and documentation for any monetary values.

## Documentation expectations
- When adding new features, update the relevant documentation in the repository.
- Keep design notes and implementation decisions concise and aligned with the capstone story.
