# User roles guide

Roles aggregate permissions; permissions are the enforcement unit. `SUPER_ADMIN` has broad access, while operational users should receive only the permissions required for their department and workflow. Department-aware checks apply to selected support resources.

The current code contains role/permission entities and JWT authority mapping, but full role/permission administration APIs require completion. Maintain an approved RBAC matrix outside the application until those APIs and approval workflows are available.
