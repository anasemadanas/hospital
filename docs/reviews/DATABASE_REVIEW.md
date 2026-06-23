# Database review

Oracle sequences, foreign keys, soft-delete audit fields, and Flyway migrations are consistently used in core modules. Migrations must be immutable after production release and applied through a dedicated deployment identity.

Open items: define retention/archival policy for audit, SMS, activity, and clinical records; review indexes using production query plans; configure Oracle backup/PITR; and run Flyway validation against a production-like Oracle instance in release CI. Never store medical images or large files in Oracle; retain only storage references and metadata.
