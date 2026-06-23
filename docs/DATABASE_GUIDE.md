# Database guide

Oracle is the system of record. Flyway migrations in `backend/hospital-api/src/main/resources/db/migration` are append-only once released. JPA uses Oracle sequences, foreign keys, optimistic versions, and audit/soft-delete columns in core entities.

Use a migration rehearsal against Oracle before release. Do not store large files or medical images in Oracle; store metadata and authorized external references. See [database documentation](database/README.md) and [database review](reviews/DATABASE_REVIEW.md).
