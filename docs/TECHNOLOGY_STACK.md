# Hospital Management System - Technology Stack and Architecture Baseline

## 1. Purpose

This document defines the mandatory technology stack and architecture baseline for the enterprise Hospital Management System.

All future source code, database design, API design, requirements, documentation, testing strategy, deployment planning, and integration work must follow this baseline unless a formal architecture decision changes it.

## 2. Product Context

The system is for a large real hospital with many departments, internal clinics, doctors, nurses, emergency services, pharmacy, accounting, HR, IT, maintenance, warehouses, archive, radiology, operations, maternity, endoscopy, laboratory, inpatient services, and outpatient services.

The system must not be treated as:

- A small clinic application.
- An academic prototype.
- A simplified demo system.
- A single-department tool.

It must be planned and implemented as a company-level enterprise hospital platform.

## 3. Approved Technology Stack

### 3.1 Backend

- Java 21.
- Spring Boot 3.
- Spring Security.
- Spring Data JPA.
- Hibernate.

Backend implementation must follow enterprise Java practices, clear module boundaries, service-layer orchestration, transaction management, validation, auditability, and security-first design.

### 3.2 Database

- Oracle Database.

Database design must be planned for enterprise hospital scale, data integrity, transactional consistency, auditing, reporting workloads, and long-term medical, financial, and operational record retention.

No database tables, migrations, or physical schemas should be created until the design phase explicitly starts.

### 3.3 Frontend Web

- React.
- TypeScript.

The web application must support role-specific hospital workflows for administrative, clinical, financial, operational, and executive users.

### 3.4 Mobile Application

- Flutter.

Mobile applications may support patient-facing, staff-facing, clinic-facing, or operational workflows according to future requirements.

### 3.5 Authentication and Authorization

- JWT authentication.
- Refresh tokens.
- Role-Based Access Control.

The authorization model must support granular permissions, department scope, clinic scope, ward scope, encounter scope, emergency access, audit trails, and future integration with enterprise identity providers if required.

### 3.6 Notifications

- SMS integration.

SMS must support appointment reminders, result availability alerts, payment notifications, operational alerts, and other approved hospital communication workflows.

## 4. Architecture Baseline

### 4.1 Initial Architecture

The initial system architecture shall be a Modular Monolith.

This approach is selected to support enterprise complexity while keeping deployment, transactions, data consistency, and early delivery manageable during the first implementation phases.

### 4.2 Architectural Styles

The system shall follow:

- Clean Architecture.
- Layered Architecture.
- Domain-oriented module boundaries.
- API-first integration planning where external systems are involved.

### 4.3 Future Evolution

The system must be future-ready for microservices.

This means module boundaries, APIs, data ownership, integration events, and dependency direction must be designed carefully from the beginning. However, the initial implementation must not prematurely split the platform into distributed services unless a later architecture decision approves it.

## 5. Modular Monolith Planning Principles

Each major hospital domain should be treated as a module with clear ownership and boundaries, such as:

- Patient Management.
- Appointments and Outpatient Clinics.
- Emergency.
- Inpatient Admission and Bed Management.
- Medical Records.
- Pharmacy.
- Laboratory.
- Radiology.
- Operations / Surgery.
- Maternity / Delivery.
- Endoscopy.
- Accounting and Billing.
- Insurance.
- HR.
- IT.
- Maintenance.
- Warehouses and Inventory.
- Medical Archive.
- Notifications.
- Reports and Dashboards.
- User Management, Roles, Permissions, and Audit Logs.

Modules should communicate through explicit application services, domain services, events, or well-defined interfaces. Direct uncontrolled coupling between modules should be avoided.

## 6. Backend Layering Direction

Future backend code should be organized around clear layers:

- Domain layer: core business concepts, domain rules, and domain model behavior.
- Application layer: use cases, workflows, orchestration, authorization checks, and transaction boundaries.
- Infrastructure layer: persistence, Oracle integration, messaging, SMS provider integration, external systems, and technical adapters.
- Interface layer: REST APIs, request/response DTOs, controllers, authentication entry points, and integration endpoints.

Dependency direction should protect domain and application logic from framework and infrastructure concerns where practical.

## 7. Security Direction

Security must be designed as a foundation, not as a later add-on.

Future implementation must include:

- JWT access tokens.
- Refresh token lifecycle management.
- Role-based and permission-based authorization.
- Department, clinic, ward, and encounter-scoped access.
- Secure password handling.
- Audit logs for sensitive activity.
- Patient record access logging.
- Financial transaction logging.
- Role and permission change logging.
- Emergency access with reason capture.

## 8. Integration Direction

The system must be prepared for controlled integrations with:

- SMS provider.
- Payment gateway.
- Clinic application.
- Patient web portal.
- Hospital public web system.
- Laboratory analyzers or LIS.
- PACS/RIS.
- Accounting or ERP system.
- HR attendance devices.
- Government or regulatory platforms where required.

Each integration must include authentication, authorization, logging, error handling, retry strategy where appropriate, and operational monitoring.

## 9. Documentation Rule

All future documentation must reference this technology stack when discussing:

- Requirements.
- Architecture.
- API contracts.
- Database design.
- Module design.
- Security.
- Integrations.
- Testing.
- Deployment.

Any proposed deviation must be documented as a formal architecture decision before implementation.

