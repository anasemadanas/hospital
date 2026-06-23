# Deployment guide

## Local development

1. Copy `.env.example` to `.env` and replace every secret.
2. Run `docker compose up --build` from the repository root.
3. The web portal is available at `http://localhost:3000`; the API health endpoint is `http://localhost:8080/actuator/health/readiness`.

The Compose Oracle service is for local development only. Persistent data is stored in the named `oracle-data` volume. Never reuse local passwords, secrets, or data volumes in production.

## Production deployment

Build immutable images through GitHub Actions and publish them to the registry selected by your release pipeline. Inject `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `ALLOWED_ORIGINS`, and SMS-provider configuration via the platform secret manager—not source control, image layers, or `.env` files.

Deploy the API behind TLS termination with at least two instances, use the `/actuator/health/readiness` probe for traffic admission, and configure horizontal scaling only after ensuring the Oracle connection pool capacity is sufficient. Serve the web image from a CDN or reverse proxy and route `/api` to the API service.

## Monitoring and logs

Actuator exposes `health`, `info`, and `metrics`. Scrape or bridge these to your monitoring system (Prometheus, OpenTelemetry collector, or cloud monitoring) through a protected internal endpoint. Keep application logs on stdout and collect them centrally; correlation IDs are included by the current Logback configuration. Alert on readiness failures, 5xx rate, SMS failures, queue backlog, Oracle availability, pool exhaustion, and migration failures.
