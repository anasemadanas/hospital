# High availability, background jobs, and performance

The API is stateless and may scale horizontally behind a load balancer after external state is configured. Redis cache and RabbitMQ job publishing are opt-in through `REDIS_ENABLED` and `RABBITMQ_ENABLED`; neither should be enabled until managed services, credentials, TLS, monitoring, and failure handling are provisioned.

Redis is intended for short-lived, non-clinical derived data. Never cache authorization decisions, PHI without an approved policy, or mutable clinical facts without explicit invalidation. RabbitMQ is the boundary for non-interactive work such as notifications, report rendering, warehouse refreshes, and integration retries; consumers must be idempotent and support dead-letter handling.

For horizontal scale, use multiple API replicas, Oracle connection budgets per replica, a shared job queue, distributed locking for scheduled work, readiness probes, and centralized logs/metrics. Profile Oracle query plans, keep paginated APIs bounded, index real search paths, and load-test appointment, admission, dispensing, and login contention before production changes.
