# Conceptual ERD

## 1. Purpose

This document describes the conceptual entity relationship model for the enterprise Hospital Management System. It is intentionally high-level and technology-aware, but it is not a physical Oracle schema.

## 2. Conceptual Entity Groups

The database model is organized around these enterprise domains:

- Organization and branch structure.
- Security and access control.
- Patients and medical records.
- Staff and HR.
- Scheduling and outpatient clinics.
- Emergency care.
- Inpatient admission and bed management.
- Orders and clinical services.
- Laboratory.
- Radiology.
- Pharmacy.
- Surgery, maternity, and endoscopy.
- Billing and insurance.
- Inventory and warehouses.
- Medical archive.
- IT and maintenance.
- Notifications and integrations.
- Reporting and audit.

## 3. High-Level Conceptual ERD

```mermaid
erDiagram
    HOSPITAL ||--o{ BRANCH : operates
    BRANCH ||--o{ DEPARTMENT : contains
    DEPARTMENT ||--o{ CLINIC : manages
    DEPARTMENT ||--o{ WARD : manages
    WARD ||--o{ ROOM : contains
    ROOM ||--o{ BED : contains

    USER_ACCOUNT ||--o{ USER_ROLE : has
    ROLE ||--o{ USER_ROLE : assigned
    ROLE ||--o{ ROLE_PERMISSION : grants
    PERMISSION ||--o{ ROLE_PERMISSION : included
    USER_ACCOUNT ||--o{ USER_ACCESS_SCOPE : scoped_by
    BRANCH ||--o{ USER_ACCESS_SCOPE : limits
    DEPARTMENT ||--o{ USER_ACCESS_SCOPE : limits

    PATIENT ||--o{ PATIENT_IDENTIFIER : has
    PATIENT ||--o{ PATIENT_CONTACT : has
    PATIENT ||--o{ PATIENT_ALLERGY : has
    PATIENT ||--o{ ENCOUNTER : receives
    ENCOUNTER ||--o{ CLINICAL_NOTE : contains
    ENCOUNTER ||--o{ DIAGNOSIS : records
    ENCOUNTER ||--o{ MEDICAL_ORDER : generates
    ENCOUNTER ||--o{ DOCUMENT_ATTACHMENT : stores

    EMPLOYEE ||--o| DOCTOR_PROFILE : may_be
    EMPLOYEE ||--o| NURSE_PROFILE : may_be
    EMPLOYEE ||--o{ STAFF_CREDENTIAL : holds
    DEPARTMENT ||--o{ EMPLOYEE : employs

    CLINIC ||--o{ APPOINTMENT : schedules
    DOCTOR_PROFILE ||--o{ APPOINTMENT : assigned
    PATIENT ||--o{ APPOINTMENT : books
    APPOINTMENT ||--o| ENCOUNTER : creates

    ENCOUNTER ||--o| EMERGENCY_CASE : may_create
    EMERGENCY_CASE ||--o{ TRIAGE_RECORD : has
    EMERGENCY_CASE ||--o{ OBSERVATION_RECORD : has

    ENCOUNTER ||--o| ADMISSION : may_create
    ADMISSION ||--o{ BED_ASSIGNMENT : has
    BED ||--o{ BED_ASSIGNMENT : assigned_to
    ADMISSION ||--o{ WARD_TRANSFER : has

    MEDICAL_ORDER ||--o| LAB_ORDER : may_be
    LAB_ORDER ||--o{ LAB_SAMPLE : requires
    LAB_SAMPLE ||--o{ LAB_RESULT : produces

    MEDICAL_ORDER ||--o| RADIOLOGY_ORDER : may_be
    RADIOLOGY_ORDER ||--o{ IMAGING_STUDY : produces
    IMAGING_STUDY ||--o{ RADIOLOGY_REPORT : has

    MEDICAL_ORDER ||--o| PRESCRIPTION : may_be
    PRESCRIPTION ||--o{ PRESCRIPTION_ITEM : contains
    PRESCRIPTION_ITEM ||--o{ DISPENSE_TRANSACTION : dispensed_by
    MEDICATION ||--o{ PRESCRIPTION_ITEM : ordered

    ENCOUNTER ||--o| SURGERY_REQUEST : may_create
    SURGERY_REQUEST ||--o{ OPERATION_SCHEDULE : scheduled_as
    OPERATION_SCHEDULE ||--o{ OPERATIVE_NOTE : documents

    ENCOUNTER ||--o| MATERNITY_ADMISSION : may_create
    MATERNITY_ADMISSION ||--o{ DELIVERY_RECORD : has
    DELIVERY_RECORD ||--o{ NEWBORN_RECORD : creates

    ENCOUNTER ||--o| ENDOSCOPY_REQUEST : may_create
    ENDOSCOPY_REQUEST ||--o{ ENDOSCOPY_PROCEDURE : scheduled_as
    ENDOSCOPY_PROCEDURE ||--o{ ENDOSCOPY_REPORT : documents

    PATIENT ||--o{ PATIENT_ACCOUNT : owns
    PATIENT_ACCOUNT ||--o{ CHARGE : accumulates
    PATIENT_ACCOUNT ||--o{ INVOICE : produces
    INVOICE ||--o{ PAYMENT : paid_by
    INSURANCE_COMPANY ||--o{ INSURANCE_POLICY : issues
    PATIENT ||--o{ INSURANCE_POLICY : covered_by
    INVOICE ||--o{ INSURANCE_CLAIM : claimed_by

    WAREHOUSE ||--o{ STOCK_MOVEMENT : records
    ITEM ||--o{ STOCK_MOVEMENT : moves
    ITEM ||--o{ STOCK_BATCH : stocked_as
    STOCK_BATCH ||--o{ DISPENSE_TRANSACTION : consumed_by

    PATIENT ||--o{ ARCHIVE_FILE : archived_as
    ARCHIVE_FILE ||--o{ ARCHIVE_REQUEST : requested

    EQUIPMENT_ASSET ||--o{ MAINTENANCE_REQUEST : needs
    MAINTENANCE_REQUEST ||--o{ WORK_ORDER : creates
    USER_ACCOUNT ||--o{ IT_TICKET : reports

    PATIENT ||--o{ SMS_MESSAGE : may_receive
    INTEGRATION_ENDPOINT ||--o{ INTEGRATION_EVENT : logs
    USER_ACCOUNT ||--o{ AUDIT_LOG : performs
    PATIENT ||--o{ AUDIT_LOG : subject_of
```

## 4. Cross-Module Relationship Principles

- Patient is the central clinical subject.
- Encounter is the central clinical activity anchor.
- Branch is the central operational location anchor.
- Employee is the central staff and HR anchor.
- User Account is the central security anchor.
- Medical Order is the bridge between clinical care and service departments such as lab, radiology, pharmacy, surgery, maternity, and endoscopy.
- Patient Account, Charge, Invoice, and Payment are the core financial anchors.
- Insurance Policy and Claim connect patient care to payer workflows.
- Item, Warehouse, Stock Batch, and Stock Movement support pharmacy, warehouses, surgery, maintenance, and department supply usage.
- Audit Log must be able to reference the actor, subject, module, action, and business record.

## 5. Future Microservices Readiness

Although the initial architecture is a Modular Monolith, conceptual boundaries must be preserved:

- Patient and medical record ownership should be explicit.
- Billing and insurance records should have clear financial ownership.
- Inventory stock movement should be owned by warehouse/inventory modules.
- Pharmacy should consume medication inventory through controlled stock transactions.
- Lab and radiology results should be published through explicit status transitions.
- Audit and notification records should be cross-cutting but independently queryable.

