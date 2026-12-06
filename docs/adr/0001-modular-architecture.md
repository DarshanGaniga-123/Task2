# ADR 0001: Modular architecture

- Status: Accepted
- Decision: Split the repository into `order-domain`, `order-application`, and `order-adapters-inmemory`.
- Context: The business rules must remain independent of infrastructure.
- Consequences: Domain contains only Java types and has no framework or database dependency. Application owns ports and command orchestration. Adapters implement ports.
