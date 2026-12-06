# ADR 0002: Order state transitions and domain events

- Status: Accepted
- Decision: The `Order` aggregate owns state changes and validates every transition.
- Rules: Draft orders may be confirmed only when at least one line exists; only confirmed orders may be paid; cancelled orders cannot be paid; paid orders cannot be cancelled or returned to draft.
- Events: `OrderConfirmed`, `PaymentRecorded`, and `OrderCancelled` are raised by aggregate methods and published by the application service.
- Consequences: Callers cannot change state directly; invalid transitions fail with `DomainException`.
