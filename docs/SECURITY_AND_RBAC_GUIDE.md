# Security and RBAC guide

Authentication uses short-lived JWT access tokens plus hashed/rotated refresh tokens. Clients refresh through `POST /api/auth/refresh-token`. Authorization is enforced with method-level permissions and department-aware checks where configured.

Secrets are environment/secret-manager values. Never log raw tokens, passwords, national IDs, or payment data. Follow the open security and RBAC actions in [the review](reviews/SECURITY_RBAC_ERROR_AUDIT_REVIEW.md).
