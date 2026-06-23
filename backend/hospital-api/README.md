# Hospital API Backend

## Handover

Read the repository [system overview](../../docs/SYSTEM_OVERVIEW.md), [backend developer guide](../../docs/BACKEND_DEVELOPER_GUIDE.md), [API guide](../../docs/API_DOCUMENTATION_GUIDE.md), [security/RBAC guide](../../docs/SECURITY_AND_RBAC_GUIDE.md), and [testing guide](../../docs/TESTING_GUIDE.md) before making changes.

Spring Boot backend foundation for the enterprise Hospital Management System.

## Stack

- Java 21.
- Spring Boot 3.
- Spring Security.
- JWT and refresh token foundation.
- RBAC foundation.
- Spring Data JPA and Hibernate.
- Oracle Database.
- Flyway migrations.
- Swagger / OpenAPI.

## Architecture

The project follows Clean Architecture and Layered Architecture inside a Modular Monolith:

- `api`: REST controllers, middleware, and response wrappers.
- `application`: services, DTOs, validators, and use cases.
- `domain`: entities, enums, repository ports, and domain exceptions.
- `infrastructure`: persistence, Spring Data repositories, security, configuration, SMS, and audit adapters.
- `shared`: constants and utilities.

## Profiles

- `dev`
- `test`
- `prod`

## Run

Configure Oracle connection environment variables, then run:

```bash
mvn spring-boot:run
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

Health endpoint:

```text
http://localhost:8080/api/v1/system/health
```

## Current Scope

The API is consumed by the React portal and Flutter clinic app in this repository. Their delivery does not change backend ownership: the API remains the source of authorization and business-rule enforcement.

## Security and Identity Endpoints

Implemented core security endpoints:

```text
POST /api/auth/login
POST /api/auth/refresh-token
POST /api/auth/logout
GET  /api/auth/me
```

The identity module includes:

- User account entity.
- Role entity.
- Permission entity.
- Explicit user-role relationship.
- Explicit role-permission relationship.
- Refresh token entity.
- BCrypt password verification.
- JWT access token generation and validation.
- Refresh token hashing and rotation.
- RBAC authority mapping.
- Current authenticated user service.

Raw refresh tokens are returned only once to clients. The database stores SHA-256 refresh token hashes.

## Patient Management Endpoints

Implemented Patient Management only:

```text
POST   /api/patients
PUT    /api/patients/{id}
GET    /api/patients/{id}
GET    /api/patients
DELETE /api/patients/{id}
```

The module includes patient demographics, contacts, emergency contacts, insurance records, documents, medical identifiers, duplicate National ID/passport validation, soft delete, audit fields, and RBAC permissions.

## Department, Staff, Doctor, and Nurse Endpoints

Implemented foundation modules only:

```text
/api/departments
/api/staff
/api/doctors
/api/nurses
```

Each module supports create, update, view, search/list, soft delete, audit logging, validation, repository/service/controller layering, and RBAC permissions.

Duplicate protections:

- Staff National ID/passport number.
- Doctor medical license number.
- Nurse license number.
- One doctor profile per staff member.
- One nurse profile per staff member.

## Appointment Management and Internal Clinics Endpoints

Implemented appointment and internal clinic foundation modules only:

```text
/api/clinics
/api/clinic-rooms
/api/doctor-schedules
/api/appointments
/api/appointments/{id}/cancel
/api/appointments/{id}/confirm
/api/appointments/{id}/complete
```

The appointment module prevents doctor and clinic room double booking, stores appointment status history, and creates pending reminder records for future SMS processing. No real SMS sending is performed.

## Medical Records / EMR Endpoints

Implemented Medical Records / EMR module only:

```text
/api/medical-records
/api/visits
/api/diagnoses
/api/prescriptions
/api/vital-signs
/api/allergies
/api/doctor-notes
```

The EMR module supports patient medical records, visits, diagnoses, doctor notes, vital signs, allergies, patient medical history, prescriptions, and prescription items. Clinical endpoints are RBAC-protected, all create operations publish audit events, and doctor-authored notes/prescriptions must match the visit's assigned doctor. No pharmacy stock deduction or billing is performed.

## Pharmacy Endpoints

Implemented Pharmacy module only:

```text
/api/medicines
/api/medicine-categories
/api/medicine-units
/api/pharmacy-stock
/api/pharmacy-stock-movements
/api/dispense-orders
/api/suppliers
```

The pharmacy module supports medicine master data, categories, units, suppliers, batch/expiry stock, stock movements, low-stock alert records, and dispensing from EMR prescriptions. Dispensing is transactional and prevents stock from going negative. No billing/payment logic is performed.

## Laboratory and Radiology Endpoints

Implemented Laboratory and Radiology modules only:

```text
/api/lab-tests
/api/lab-orders
/api/lab-results
/api/lab-samples
/api/radiology-exams
/api/radiology-orders
/api/radiology-results
```

The diagnostic modules support lab test catalogs, lab orders, lab samples, lab result recording/approval, radiology exam catalogs, radiology orders, radiology reports, and external image/PACS/file references. Medical image binaries are not stored in Oracle tables.

## Emergency, Inpatient, Surgery, Maternity, and Endoscopy Endpoints

Implemented care-operation modules only:

```text
/api/emergency-visits
/api/triage-records
/api/admissions
/api/wards
/api/rooms
/api/beds
/api/bed-assignments
/api/surgeries
/api/surgery-teams
/api/maternity-cases
/api/delivery-records
/api/endoscopy-procedures
```

The care modules support emergency registration, triage priority recording, admissions, ward/room/bed management, transactional bed assignment, patient transfer, patient discharge, surgery case/team/detail recording, maternity cases, delivery records, and endoscopy result recording. Active bed double-assignment is prevented in both service logic and the Oracle migration.
