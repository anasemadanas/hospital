# Backup and disaster recovery

## Backup policy

Use Oracle RMAN or the managed Oracle provider’s native backup service. Take daily encrypted full backups, archive logs at least every 15 minutes, retain point-in-time recovery coverage for the agreed RPO, and replicate backups to a separate account/region. Test restores quarterly. Database backups must include the schemas managed by Flyway; file-storage data requires its own versioned backup policy.

Back up deployment manifests, non-secret configuration templates, migration history, and report definitions. Do not back up JWT secrets into application repositories; retain them in the secret manager with audited rotation.

## Recovery runbook

1. Declare the incident and freeze non-essential writes.
2. Restore Oracle to the approved recovery point and validate Flyway schema history.
3. Restore external file storage and verify metadata references.
4. Deploy the last approved immutable API/web images with secrets from the vault.
5. Run readiness checks, a smoke login, database migration validation, and SMS provider test.
6. Re-enable traffic gradually, monitor errors and queue behavior, then document the recovery.

Define and rehearse target RPO/RTO with hospital leadership; a typical starting point is RPO 15 minutes and RTO 4 hours, subject to regulatory and clinical requirements.
