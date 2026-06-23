# Architecture and scalability review

## Current assessment

The system is a modular Spring Boot monolith with clear API, application, domain, and infrastructure packages. React and Flutter consume the REST API through token-refresh clients. This is an appropriate architecture for the current scope and should be retained through early production.

## Strengths

- Oracle/Flyway ownership is explicit; domain entities use sequence-based mappings.
- Security, audit, SMS, integrations, web, and mobile have replaceable adapter boundaries.
- Containers, health endpoints, CI quality checks, and immutable build workflows are present.

## Required before scale-out

- Move scheduled SMS work to a clustered-safe queue/lock (Oracle `SKIP LOCKED`, Quartz, or a broker) before multiple API replicas.
- Add distributed caching and rate limiting only after load measurement.
- Isolate synchronous external integrations behind timeout/circuit-breaker/outbox patterns.
- Define SLOs, capacity tests, database connection budgets, and a production observability platform.

## Performance

Use indexed search filters only, keep default page sizes low (globally capped at 100), avoid entity graph serialization, and profile Oracle plans for patient/appointment/stock searches. Load-test concurrent login, appointment booking, dispense, and admission flows before go-live.
