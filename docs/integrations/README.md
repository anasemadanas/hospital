# Healthcare integration foundation

All integration boundaries are provider interfaces with local/no-op adapters. Enable a real adapter only after security, legal, clinical safety, vendor certification, and retry/idempotency review. Credentials, client certificates, webhook secrets, and API keys belong in the environment/secret manager, never source control.

The common integration layer provides structured error logging and exponential-backoff retry policy. Concrete adapters must add idempotency keys, timeouts, circuit breakers, payload redaction, and auditable correlation IDs before use in production.
