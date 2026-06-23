# Security, RBAC, error handling, and audit review

JWT access/refresh rotation, BCrypt, method-level permissions, correlation IDs, structured API errors, and security entry points are present. Web and Flutter refresh clients now call the correct `/api/auth/refresh-token` endpoint.

Before production: rotate JWT secrets using a vault, enforce TLS/HSTS at the edge, restrict Actuator to the internal network, add rate limiting/account lockout telemetry, review CORS per environment, protect PII in logs, and conduct penetration testing.

RBAC remains permission-based but needs a role/permission administration API and an approval process for privilege changes. Audit records should include before/after redacted summaries, branch/tenant identity, request correlation ID, and sensitive-data read events. Do not audit passwords, tokens, national IDs, or payment data in plaintext.

Global errors use `ApiResponse.failure(code,message,path,errors)`. New endpoints must preserve this wrapper, avoid stack traces in responses, and use validation annotations plus consistent business error codes.
