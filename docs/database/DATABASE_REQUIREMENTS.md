# Database Requirements Document

## 1. Purpose

This document defines database requirements for the enterprise Hospital Management System. The database must support a large real hospital with high transaction volume, many departments, many staff roles, sensitive medical records, financial transactions, audit trails, and long-term operational growth.

This document is requirements and design documentation only. It does not define executable DDL, migrations, backend code, frontend code, or mobile code.

## 2. Approved Database Context

- Database platform: Oracle Database.
- Backend persistence: Spring Data JPA and Hibernate.
- Architecture: Modular Monolith with clean module boundaries.
- Security model: JWT authentication, refresh tokens, RBAC, department-scoped permissions, and audit logging.
- Initial design target: enterprise modular monolith.
- Future design target: clear data ownership boundaries that can support microservices extraction later.

## 3. Database Design Goals

- Support enterprise hospital operations, not a small clinic workflow.
- Preserve clinical, financial, administrative, and audit data integrity.
- Support multiple branches, departments, clinics, wards, rooms, beds, and service locations.
- Support high-volume transactional workflows across emergency, outpatient, inpatient, pharmacy, lab, radiology, surgery, billing, insurance, HR, warehouses, archive, IT, and maintenance.
- Support strict data privacy and role-based access.
- Support full auditability of sensitive activity.
- Support historical records, corrections, reversals, and amendments without silent data loss.
- Support future analytics, dashboards, integrations, and possible microservice decomposition.

## 4. Supported Modules

The database must support these modules:

- Patient Management.
- Doctors.
- Nurses.
- Appointments.
- Internal Clinics.
- Emergency Department.
- Pharmacy.
- Accounting and Billing.
- Insurance.
- HR.
- IT Department.
- Maintenance.
- Warehouses and Inventory.
- Medical Archive.
- Radiology.
- Laboratory.
- Operations / Surgery.
- Maternity / Delivery.
- Endoscopy.
- Inpatient Admission.
- Outpatient Clinics.
- Medical Records.
- SMS Notifications.
- Reports and Dashboards.
- User Management.
- Roles and Permissions.
- Audit Logs.

## 5. Core Data Requirements

### 5.1 Patient Data

- Store unique patient identities and hospital medical record numbers.
- Support multiple identifiers such as national ID, passport, insurance number, and legacy hospital number.
- Support duplicate detection and controlled patient merge policies.
- Store demographics, contact details, emergency contacts, guardians, allergies, alerts, consent references, and privacy flags.
- Preserve patient encounter history across all modules.

### 5.2 Clinical Data

- Store outpatient, inpatient, emergency, surgery, maternity, endoscopy, laboratory, radiology, and pharmacy clinical records.
- Support diagnoses, procedures, orders, results, prescriptions, nursing notes, vital signs, care plans, operative notes, discharge summaries, and attachments.
- Support result verification and status transitions.
- Support clinical amendments and corrections while preserving history.

### 5.3 Financial Data

- Store patient accounts, charges, invoices, receipts, payments, refunds, deposits, discounts, payer responsibility, and insurance claims.
- Support accounting controls such as cashier sessions, reconciliation, approvals, and immutable posted transactions.
- Support reversal and adjustment records instead of destructive modification.

### 5.4 Operational Data

- Store appointment schedules, queues, admission records, bed assignments, ward transfers, stock movements, maintenance requests, IT tickets, archive requests, HR records, and warehouse transactions.
- Support status lifecycle tracking for operational workflows.

### 5.5 Security and Audit Data

- Store users, roles, permissions, refresh tokens, login history, access scopes, and audit logs.
- Record patient record access, financial actions, clinical updates, role changes, and integration events.
- Support emergency break-glass access with reason capture and review.

## 6. Multi-Branch Hospital Support

The database must support one or more hospital branches.

Required branch-aware concepts:

- Hospital group or tenant context if required in future.
- Branch.
- Department.
- Clinic.
- Ward.
- Room.
- Bed.
- Warehouse.
- Pharmacy location.
- Laboratory location.
- Radiology location.
- Operation room.
- User access scope by branch and department.
- Service availability and pricing by branch where required.

Branch support requirements:

- Most operational records must reference the branch where the activity occurred.
- Staff may belong to one primary branch and have authorized access to additional branches.
- Patients may receive care across multiple branches while retaining one enterprise medical record.
- Reports must support filtering by hospital, branch, department, unit, clinic, ward, and service location.
- Inventory stock must be tracked separately by branch and warehouse.
- Billing and accounting must support branch-level revenue and cashier reconciliation.

## 7. Data Privacy Requirements

- Patient medical data must be separated logically from general administrative data where practical.
- Access to patient records must be auditable.
- Sensitive patient fields must be protected by authorization policy.
- Clinical data must be visible only to authorized users with a care relationship or approved access.
- Financial records must be visible only to authorized billing, cashier, accounting, insurance, audit, or executive roles.
- HR data must be restricted to authorized HR and management roles.
- Audit logs must not expose sensitive content unnecessarily.
- Attachments and scanned documents must have access classification.
- Data exports must require explicit permission and audit logging.
- Emergency access must require reason capture, be time-limited where possible, and be reviewable.

## 8. Data Integrity Requirements

- Primary keys must be stable and non-reusable.
- Foreign keys must enforce referential integrity for core transactional relationships.
- Required fields must use NOT NULL constraints where business rules demand.
- Unique constraints must protect identifiers such as medical record number, username, role code, service code, item code, and branch code.
- Check constraints or controlled lookup tables must protect status, type, and category fields.
- Financial amounts must use appropriate precision and scale.
- Clinical status transitions must prevent invalid workflow states.
- Deletion of important business records must be replaced by soft delete, cancellation, reversal, or correction.

## 9. Performance and Volume Requirements

The database must be designed for:

- High patient count.
- High daily outpatient visits.
- Continuous emergency operations.
- High laboratory and radiology order volume.
- High pharmacy dispensing volume.
- Large audit log growth.
- Long-term medical record retention.
- Large document and attachment metadata volume.
- Dashboard and reporting workloads.

Planning requirements:

- Index frequently queried foreign keys, identifiers, status fields, date fields, and branch fields.
- Use query patterns compatible with Spring Data JPA and Hibernate.
- Avoid unbounded operational queries in application screens.
- Separate operational reporting concerns from transactional workflows where needed.
- Consider partitioning for very large tables such as audit logs, encounters, orders, results, stock movements, SMS messages, and integration events.

## 10. Integration Data Requirements

The database must store controlled integration records for:

- SMS provider messages and delivery status.
- Payment gateway transactions.
- Patient portal activity references.
- Clinic application activity references.
- Hospital public web system appointment requests.
- Lab analyzer or LIS messages.
- PACS/RIS references.
- Accounting or ERP posting references.
- HR attendance import references.
- Government or regulatory submission references.

Integration data must include:

- External system identifier.
- External reference number.
- Request and response status.
- Error details where safe.
- Retry count.
- Correlation ID.
- Created and processed timestamps.
- Audit fields.

## 11. Reporting Requirements

The database must support reports for:

- Executive dashboards.
- Department volumes.
- Emergency performance.
- Appointment utilization.
- Bed occupancy.
- Surgery utilization.
- Laboratory turnaround time.
- Radiology turnaround time.
- Pharmacy dispensing and stock.
- Revenue, payments, collections, and refunds.
- Insurance approvals, claims, rejections, and settlements.
- Inventory stock, movement, expiry, and valuation.
- HR attendance and staffing.
- IT support performance.
- Maintenance work orders and preventive maintenance.
- Medical archive requests.
- Security and audit activity.

## 12. Non-Functional Database Requirements

- Security: data must be protected from unauthorized read and write access.
- Availability: database design must support hospital-critical operations.
- Reliability: transactions must preserve clinical and financial consistency.
- Maintainability: database objects must follow consistent naming and ownership patterns.
- Scalability: large tables must be designed for future partitioning and archiving.
- Auditability: sensitive changes must be traceable.
- Interoperability: external references must be stored consistently.
- Recoverability: backup and restore strategy must be planned before production.

## 13. Out of Scope for This Phase

- Physical DDL scripts.
- Oracle schema creation.
- Index creation scripts.
- Database migrations.
- Stored procedure implementation.
- Backend repositories or entity classes.
- API contracts.
- Frontend or mobile implementation.

