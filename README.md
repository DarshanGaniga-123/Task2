# Order Management — Java 17 DDD Example

A multi-module Maven project implementing the supplied Order aggregate brief.

## Modules
- `order-domain`: pure Java domain model, value objects, aggregate, commands' domain events, and domain tests.
- `order-application`: application service, command records, and ports for persistence, notifications, and time.
- `order-adapters-inmemory`: in-memory implementations and application-level tests.
- `docs/adr`: architecture decision records.

## Business rules implemented
1. An order needs at least one line before confirmation.
2. Quantity must be a positive integer.
3. A cancelled order cannot be paid.
4. A paid order cannot be cancelled or returned to draft.
5. Total is calculated from line quantity × immutable unit price.

## Run tests
Requires JDK 17+ and Maven 3.8+.

```bash
mvn clean test
```

## Architecture dependency direction
`order-domain` has no dependencies on the other modules or external frameworks.
`order-application` depends on `order-domain`.
`order-adapters-inmemory` depends on the application and domain modules.

The in-memory repository stores aggregate instances for demonstration/testing; replace it with a database adapter without changing the domain.
