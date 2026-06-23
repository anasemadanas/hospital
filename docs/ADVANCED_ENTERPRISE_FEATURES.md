# Advanced enterprise features

## Implemented foundations

- Insurance claims now support controlled `DRAFT → SUBMITTED → UNDER_REVIEW → APPROVED/REJECTED` transitions, with rejected claims explicitly resubmitted before a fresh submission. Revenue transactions record claim charges, approved insurance amounts, and patient/insurer payments. The finance dashboard exposes billed, approved, received, outstanding, and claim-status figures.
- RFID tags and scans are stored as tag/value metadata and scan logs only; no images are stored.
- Barcode scans are audit records with optional target type/id. Medicine, inventory, and patient wristband barcode columns are present in the schema for subsequent module DTO upgrades.
- Tenant, backup, restore, branch/user tenant references, and branch data-model columns are established through migration V13.
- PDF/Excel, payment, insurance, email/SMS, backup, CI/CD, and multi-branch foundations use existing platform/integration contracts and operational documentation.

## Boundaries before production activation

Tenant context must be propagated through every legacy repository query and JWT/user provisioning flow before enabling multi-tenant traffic. Branch filtering likewise must be extended to every clinical and inventory query. Report exports require approved PDF/Excel rendering adapters and RBAC/branch/tenant filters before exposing protected data. Database backup/restore remains an operations workflow; `BACKUP_LOG` and `RESTORE_LOG` must never contain credentials.

The traceability API currently exposes `/api/rfid/tags`, `/api/rfid/scan`, `/api/barcodes/scan`, and `/api/barcodes/scans`. Target ownership validation should be expanded by each source module as its RFID/barcode workflow is enabled.

Revenue-cycle endpoints are `/api/insurance-claims`, `/api/revenue-cycle/transactions`, and `/api/revenue-cycle/dashboard`. All write operations require `FINANCE_MANAGE`; read operations require `FINANCE_VIEW`. The current dashboard is a transaction-ledger aggregate, not a replacement for statutory accounting or an external payer remittance integration.

Patient and doctor portal APIs use a one-to-one account link to enforce record ownership at the backend. Patient portal results are limited to approved lab/radiology results and their own clinical/billing records. Doctor portal worklists are limited to the doctor’s schedules, appointments, visits, orders, prescriptions, and record references.
