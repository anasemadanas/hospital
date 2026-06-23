# Gaps, technical debt, and production readiness

## Missing or incomplete features

- Billing/insurance and identity/RBAC administration APIs are not fully implemented.
- Several EMR, diagnostic, and care endpoints are command-only and lack list/detail/update lifecycle APIs.
- Real SMS/email, HL7/FHIR/PACS/LIS/payment/insurance/national-ID vendors are placeholders only.
- Reporting export/scheduling, dashboard KPIs, branch isolation enforcement, and file-download authorization require completion.
- Flutter production tests and real-device validation require a Flutter-capable CI/local runner.

## Technical debt

- Consolidate platform/support response entities into typed DTOs.
- Replace reflection-based platform response mapping with explicit mappers.
- Add integration/outbox tables and retry dead-letter handling.
- Expand automated Oracle integration tests and API contract tests.
- Standardize module endpoints that currently expose create-only resources.

## Go-live checklist

- [ ] Production Oracle backup/PITR restore tested.
- [ ] Vault-managed secrets, TLS, WAF/rate limiting, and internal Actuator access configured.
- [ ] RBAC matrix approved by security and clinical owners.
- [ ] Audit retention, PII redaction, consent, and data-retention policies approved.
- [ ] Load, security, failover, and disaster-recovery exercises passed.
- [ ] External providers certified in staging with idempotency/retry and monitoring.
- [ ] Flyway migration rehearsal and rollback plan approved.
- [ ] Alerts, on-call ownership, runbooks, and SLOs in place.
