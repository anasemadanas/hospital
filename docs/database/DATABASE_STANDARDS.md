# Database Standards and Oracle Considerations

## 1. Purpose

This document defines database standards for audit fields, soft delete, constraints, privacy, multi-branch support, and high-level Oracle Database considerations for the enterprise Hospital Management System.

This is design documentation only and does not create physical database objects.

## 2. Standard Audit Fields

All mutable business tables should include a consistent audit field standard unless an exception is approved.

| Field | Purpose |
| --- | --- |
| CREATED_AT | Date and time the record was created |
| CREATED_BY | User that created the record |
| UPDATED_AT | Date and time the record was last updated |
| UPDATED_BY | User that last updated the record |
| VERSION | Optimistic locking field for JPA/Hibernate |
| IS_DELETED | Soft delete marker |
| DELETED_AT | Date and time of soft delete |
| DELETED_BY | User that performed soft delete |

Recommended additional fields for high-risk tables:

| Field | Purpose |
| --- | --- |
| STATUS | Current business lifecycle status |
| STATUS_CHANGED_AT | Timestamp of latest status change |
| STATUS_CHANGED_BY | User that changed status |
| APPROVED_AT | Approval timestamp |
| APPROVED_BY | Approver |
| CANCELLED_AT | Cancellation timestamp |
| CANCELLED_BY | Cancelling user |
| CANCEL_REASON | Business reason for cancellation |
| BRANCH_ID | Branch where the record belongs |
| DEPARTMENT_ID | Department ownership or origin |

## 3. Soft Delete Strategy

### 3.1 General Rule

Most master data and operational records should use soft delete instead of physical delete.

Soft delete fields:

- IS_DELETED.
- DELETED_AT.
- DELETED_BY.

### 3.2 Records That Should Not Be Soft-Deleted Casually

The following records should generally use cancellation, reversal, amendment, or correction instead of ordinary soft delete:

- Patient records.
- Encounters.
- Clinical notes.
- Diagnoses.
- Medical orders.
- Lab results.
- Radiology reports.
- Prescriptions and dispensing records.
- Medication administration records.
- Surgery records.
- Delivery and newborn records.
- Invoices.
- Payments.
- Receipts.
- Insurance claims.
- Stock movements.
- Audit logs.

### 3.3 Deletion Access Requirements

- Soft delete must require explicit permission.
- Soft delete must be audited.
- Restore behavior must be designed before implementation.
- Records referenced by clinical, financial, or audit workflows must not be removed if historical integrity would be harmed.

## 4. Required Constraints

### 4.1 Primary Key Constraints

- Every table must have a primary key.
- Primary keys must be stable and immutable.
- Surrogate keys are preferred for major business entities.

### 4.2 Foreign Key Constraints

- Core relationships must use foreign keys.
- All foreign keys used frequently in joins should be indexed during physical design.
- Cross-module foreign keys must be documented to preserve module ownership.

### 4.3 Unique Constraints

Unique constraints should protect:

- Branch code.
- Department code within branch.
- Clinic code within branch.
- Ward code within branch.
- Bed code within room or ward.
- Medical record number.
- Patient identifier type and value where applicable.
- Username.
- Role code.
- Permission code.
- Employee number.
- Doctor license number.
- Nurse license number.
- Service code.
- Item code.
- Medication code.
- Invoice number.
- Receipt number.
- Insurance claim number.
- Warehouse code.

### 4.4 Check Constraints and Controlled Values

Controlled values are required for:

- Gender.
- Patient status.
- Encounter type.
- Encounter status.
- Appointment status.
- Admission status.
- Bed status.
- Order type.
- Order status.
- Result status.
- Invoice status.
- Payment status.
- Claim status.
- Stock movement type.
- Ticket status.
- Maintenance priority.
- SMS delivery status.

During physical design, these may be implemented using check constraints, lookup tables, or both depending on volatility and reporting needs.

### 4.5 Date and Time Constraints

- End date must not precede start date.
- Discharge date must not precede admission date.
- Appointment end time must not precede start time.
- Token expiry must be after token issue time.
- Credential expiry must be after issue date.
- Batch expiry date must be tracked for expirable inventory.

### 4.6 Financial Constraints

- Financial amounts must use decimal precision suitable for Oracle NUMBER.
- Negative values must be disallowed unless representing approved reversal or adjustment patterns.
- Posted invoices and payments must be protected from destructive modification.
- Currency must be explicit if multi-currency is required later.

### 4.7 Inventory Constraints

- Stock quantities must not become negative unless a formal exception process is approved.
- Batch and expiry tracking is mandatory for medication and selected medical supplies.
- Controlled medication movement must be auditable.
- Stock adjustments must require approval.

## 5. Multi-Branch Data Standard

### 5.1 Branch-Aware Tables

Most operational tables should include BRANCH_ID either directly or through a required parent relationship.

Direct BRANCH_ID is recommended for:

- Department.
- Clinic.
- Ward.
- Warehouse.
- Employee.
- User Access Scope.
- Encounter.
- Appointment.
- Emergency Case.
- Admission.
- Patient Account.
- Invoice.
- Payment.
- Stock Movement.
- Archive File.
- IT Ticket.
- Equipment Asset.
- Maintenance Request.
- SMS Message where operational branch context is needed.

### 5.2 Reporting Scope

Reports must support filtering by:

- Hospital.
- Branch.
- Department.
- Unit.
- Clinic.
- Ward.
- Doctor.
- Service.
- Payer.
- Date range.

### 5.3 Access Scope

User access must be limitable by:

- Branch.
- Department.
- Clinic.
- Ward.
- Role.
- Permission.
- Encounter relationship.

## 6. Data Privacy Standards

### 6.1 Patient Privacy

- Patient demographic, clinical, financial, and archive data must be protected by authorization.
- Patient record access must be logged.
- Sensitive patient alerts must be visible only to authorized roles.
- Document attachment metadata must include classification.
- Exports must be permission-controlled and audited.

### 6.2 Clinical Privacy

- Clinical notes, results, diagnoses, procedures, and discharge summaries require clinical access permissions.
- Result visibility must respect verification status.
- Emergency access must be exceptional and auditable.

### 6.3 Financial Privacy

- Billing, payments, insurance, discounts, refunds, and settlements require finance-specific permissions.
- Cashier and accounting permissions must be separated.
- Refund and discount approval must be traceable.

### 6.4 HR Privacy

- HR records must be separated from general user profile data.
- Attendance, leave, credentials, and employee documents require HR-specific permissions.

### 6.5 Audit Privacy

- Audit logs must provide enough traceability without unnecessarily storing sensitive clinical free text.
- Audit log access must be restricted to compliance, IT security, and authorized management roles.

## 7. Oracle Database Considerations

### 7.1 Identifier Strategy

- Use Oracle-compatible primary key generation.
- Identity columns or sequences may be selected during physical design.
- Hibernate ID generation must be chosen carefully to avoid performance issues.

### 7.2 Data Types

Physical design should use Oracle-appropriate data types:

- NUMBER for numeric identifiers, counts, and monetary values.
- VARCHAR2 for bounded text.
- CLOB for long clinical text only where needed.
- DATE or TIMESTAMP for temporal data according to precision requirements.
- BLOB or external object storage references for binary content, based on final architecture decision.

### 7.3 Large Table Strategy

Large or fast-growing tables may need partitioning:

- AUDIT_LOG.
- ENCOUNTER.
- CLINICAL_NOTE.
- MEDICAL_ORDER.
- LAB_RESULT.
- RADIOLOGY_REPORT.
- STOCK_MOVEMENT.
- SMS_MESSAGE.
- INTEGRATION_EVENT.
- PAYMENT.
- CHARGE.

Partitioning candidates should be evaluated by date, branch, module, or business volume during physical design.

### 7.4 Indexing Strategy

Index planning should prioritize:

- Primary keys.
- Foreign keys.
- Branch and department filters.
- Patient identifiers.
- Medical record number.
- Encounter date.
- Appointment date and status.
- Admission status.
- Order status.
- Invoice number and status.
- Claim number and status.
- Stock item and warehouse.
- Audit event time and user.

Final index definitions must be based on query patterns and performance testing.

### 7.5 Transaction Strategy

Transactions must protect:

- Patient registration and identifier creation.
- Appointment booking and queue creation.
- Admission and bed assignment.
- Clinical order creation.
- Result verification.
- Pharmacy dispensing and stock movement.
- Invoice posting.
- Payment and receipt creation.
- Insurance claim submission.
- Inventory receiving, transfer, and adjustment.

### 7.6 JPA and Hibernate Compatibility

Database design should support:

- Clear aggregate boundaries.
- Avoiding excessive lazy-loading in high-volume screens.
- Optimistic locking through VERSION fields.
- Explicit transaction boundaries in application services.
- Avoiding database designs that force large object graphs for common workflows.
- Using projections or reporting queries for dashboards instead of loading full entity graphs.

### 7.7 Archiving and Retention

Retention policies must be defined for:

- Medical records.
- Financial records.
- Insurance claims.
- Audit logs.
- SMS messages.
- Integration events.
- HR records.
- Archive files and document metadata.

Archiving should preserve legal, clinical, and financial traceability.

### 7.8 Backup and Recovery

Before production, the database plan must define:

- Backup frequency.
- Recovery point objective.
- Recovery time objective.
- Point-in-time recovery requirements.
- Disaster recovery environment.
- Backup encryption.
- Backup restore testing.

## 8. Status and Lifecycle Standards

Major workflow tables must have status fields with controlled lifecycle transitions.

Examples:

- Appointment: scheduled, checked-in, in-progress, completed, cancelled, no-show.
- Encounter: open, active, closed, cancelled.
- Admission: requested, admitted, transferred, discharge-pending, discharged, cancelled.
- Medical Order: requested, accepted, in-progress, completed, cancelled, rejected.
- Lab Result: pending, entered, verified, released, corrected, cancelled.
- Invoice: draft, posted, partially-paid, paid, cancelled, reversed.
- Insurance Claim: prepared, submitted, rejected, resubmitted, approved, settled, closed.
- Stock Movement: draft, posted, cancelled, reversed.
- SMS Message: queued, sent, delivered, failed, expired.

## 9. Physical Design Deferred Items

The following decisions are intentionally deferred:

- Final table and column names.
- Oracle tablespace strategy.
- Identity versus sequence strategy.
- Physical indexes.
- Partitioning definitions.
- Materialized views.
- Database packages or stored procedures.
- DDL migrations.
- Data seed strategy.
- Archival jobs.
- Reporting warehouse design.

