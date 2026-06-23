# Logical Data Model

## 1. Purpose

This document defines the logical data model for the enterprise Hospital Management System. It identifies main entities, primary keys, foreign keys, important attributes, relationships, and constraints at design level only.

This is not an Oracle DDL script and must not be treated as a physical schema.

## 2. Key Design Rules

- Use stable surrogate primary keys for major entities.
- Use business codes as unique alternate keys where needed.
- Include branch and department references on operational records.
- Include audit fields on all mutable business tables.
- Use soft delete for master data and operational records where deletion is allowed.
- Use cancellation, reversal, amendment, or correction records for clinical and financial records.
- Keep module boundaries clear for future microservices extraction.

## 3. Main Entities List

### 3.1 Organization

- Hospital.
- Branch.
- Department.
- Unit.
- Clinic.
- Ward.
- Room.
- Bed.
- Service.
- Service Category.

### 3.2 Security

- User Account.
- Refresh Token.
- Role.
- Permission.
- User Role.
- Role Permission.
- User Access Scope.
- Audit Log.
- Break-Glass Access Event.

### 3.3 Patient and Medical Record

- Patient.
- Patient Identifier.
- Patient Contact.
- Emergency Contact.
- Guardian.
- Patient Allergy.
- Patient Alert.
- Encounter.
- Medical Record.
- Clinical Note.
- Diagnosis.
- Procedure Record.
- Medical Order.
- Vital Sign.
- Document Attachment.
- Consent Record.
- Discharge Summary.

### 3.4 Staff and HR

- Employee.
- Doctor Profile.
- Nurse Profile.
- Specialty.
- Staff Credential.
- Job Title.
- Shift.
- Attendance Record.
- Leave Request.

### 3.5 Scheduling and Clinics

- Doctor Schedule.
- Appointment.
- Clinic Queue Entry.
- Referral.
- Follow-Up.

### 3.6 Emergency and Inpatient

- Emergency Case.
- Triage Record.
- Observation Record.
- Admission.
- Bed Assignment.
- Ward Transfer.
- Nursing Care Plan.
- Medication Administration Record.
- Discharge Clearance.

### 3.7 Diagnostic and Treatment Departments

- Lab Order.
- Lab Sample.
- Lab Result.
- Radiology Order.
- Imaging Study.
- Radiology Report.
- Prescription.
- Prescription Item.
- Dispense Transaction.
- Surgery Request.
- Operation Schedule.
- Operative Note.
- Anesthesia Record.
- Maternity Admission.
- Delivery Record.
- Newborn Record.
- Endoscopy Request.
- Endoscopy Procedure.
- Endoscopy Report.

### 3.8 Financial and Insurance

- Patient Account.
- Charge.
- Invoice.
- Invoice Line.
- Payment.
- Receipt.
- Deposit.
- Refund.
- Discount Approval.
- Insurance Company.
- Insurance Policy.
- Insurance Contract.
- Pre-Approval.
- Insurance Claim.
- Claim Line.
- Settlement.

### 3.9 Inventory, Archive, IT, and Maintenance

- Item.
- Item Category.
- Warehouse.
- Stock Location.
- Stock Batch.
- Stock Movement.
- Purchase Requisition.
- Goods Receipt.
- Department Stock Request.
- Inventory Adjustment.
- Archive File.
- Archive Request.
- IT Ticket.
- Equipment Asset.
- Maintenance Request.
- Work Order.
- Preventive Maintenance Schedule.

### 3.10 Notifications, Integrations, and Reporting

- SMS Template.
- SMS Message.
- Notification.
- Integration Endpoint.
- Integration Event.
- Integration Error.
- Report Definition.
- Dashboard Widget.
- Export Job.

## 4. Logical Entity Details

### 4.1 Organization Entities

| Entity | Primary Key | Important Foreign Keys | Notes |
| --- | --- | --- | --- |
| Hospital | hospital_id | None | Enterprise hospital group or main hospital entity |
| Branch | branch_id | hospital_id | Physical hospital branch or campus |
| Department | department_id | branch_id, parent_department_id | Clinical or administrative department |
| Unit | unit_id | department_id | Internal department unit |
| Clinic | clinic_id | department_id, branch_id | Internal or outpatient clinic |
| Ward | ward_id | department_id, branch_id | Inpatient ward |
| Room | room_id | ward_id | Patient room or operational room |
| Bed | bed_id | room_id | Bed with class, status, and availability |
| Service | service_id | department_id, service_category_id | Billable or orderable hospital service |
| Service Category | service_category_id | None | Consultation, lab, radiology, pharmacy, surgery, etc. |

### 4.2 Security Entities

| Entity | Primary Key | Important Foreign Keys | Notes |
| --- | --- | --- | --- |
| User Account | user_id | employee_id | Login identity for staff or system users |
| Refresh Token | refresh_token_id | user_id | Token lifecycle, revocation, expiry |
| Role | role_id | None | Role definition such as Doctor, Nurse, Cashier |
| Permission | permission_id | None | Atomic permission |
| User Role | user_role_id | user_id, role_id | User role assignment |
| Role Permission | role_permission_id | role_id, permission_id | Role permission assignment |
| User Access Scope | access_scope_id | user_id, branch_id, department_id, clinic_id, ward_id | Limits access by organization scope |
| Audit Log | audit_log_id | user_id, branch_id, patient_id | Cross-module audit event |
| Break-Glass Access Event | break_glass_id | user_id, patient_id, encounter_id | Emergency access with reason |

### 4.3 Patient and Medical Record Entities

| Entity | Primary Key | Important Foreign Keys | Notes |
| --- | --- | --- | --- |
| Patient | patient_id | primary_branch_id | Enterprise patient identity |
| Patient Identifier | patient_identifier_id | patient_id | National ID, passport, MRN, legacy ID |
| Patient Contact | patient_contact_id | patient_id | Phone, email, address |
| Emergency Contact | emergency_contact_id | patient_id | Emergency person and relationship |
| Guardian | guardian_id | patient_id | Required for minors or dependent patients |
| Patient Allergy | patient_allergy_id | patient_id | Allergy and severity |
| Patient Alert | patient_alert_id | patient_id | Clinical, operational, or privacy alert |
| Encounter | encounter_id | patient_id, branch_id, department_id, clinic_id, admission_id | Central care event |
| Medical Record | medical_record_id | patient_id | Longitudinal record container |
| Clinical Note | clinical_note_id | encounter_id, author_user_id | Consultation, progress, nursing, specialty notes |
| Diagnosis | diagnosis_id | encounter_id, author_user_id | Diagnosis coding and status |
| Procedure Record | procedure_record_id | encounter_id, service_id | Clinical procedure documentation |
| Medical Order | order_id | encounter_id, ordering_doctor_id, service_id | Lab, radiology, medication, surgery, admission, etc. |
| Vital Sign | vital_sign_id | encounter_id, recorded_by_user_id | Vitals by time |
| Document Attachment | document_id | patient_id, encounter_id, uploaded_by_user_id | Metadata for scanned or uploaded documents |
| Consent Record | consent_id | patient_id, encounter_id | Patient consent references |
| Discharge Summary | discharge_summary_id | admission_id, encounter_id, doctor_id | Final inpatient discharge documentation |

### 4.4 Scheduling, Emergency, and Inpatient Entities

| Entity | Primary Key | Important Foreign Keys | Notes |
| --- | --- | --- | --- |
| Doctor Schedule | schedule_id | doctor_id, clinic_id, branch_id | Doctor availability |
| Appointment | appointment_id | patient_id, doctor_id, clinic_id, branch_id | Booked clinical slot |
| Clinic Queue Entry | queue_entry_id | appointment_id, encounter_id, clinic_id | Queue status |
| Referral | referral_id | source_encounter_id, target_department_id, target_clinic_id | Internal referral |
| Follow-Up | follow_up_id | encounter_id, appointment_id | Planned follow-up |
| Emergency Case | emergency_case_id | encounter_id, branch_id | Emergency episode |
| Triage Record | triage_id | emergency_case_id, nurse_id | Priority and assessment |
| Observation Record | observation_id | emergency_case_id | Emergency observation |
| Admission | admission_id | patient_id, encounter_id, branch_id, ward_id | Inpatient admission |
| Bed Assignment | bed_assignment_id | admission_id, bed_id | Bed allocation history |
| Ward Transfer | ward_transfer_id | admission_id, from_ward_id, to_ward_id | Ward movement |
| Nursing Care Plan | care_plan_id | admission_id, nurse_id | Inpatient nursing plan |
| Medication Administration Record | mar_id | admission_id, prescription_item_id, nurse_id | Medication administration |
| Discharge Clearance | discharge_clearance_id | admission_id, department_id | Clearance by department |

### 4.5 Department Service Entities

| Entity | Primary Key | Important Foreign Keys | Notes |
| --- | --- | --- | --- |
| Lab Order | lab_order_id | order_id, encounter_id | Laboratory order header |
| Lab Sample | sample_id | lab_order_id | Sample collection and tracking |
| Lab Result | lab_result_id | sample_id, verified_by_user_id | Result and verification |
| Radiology Order | radiology_order_id | order_id, encounter_id | Imaging order header |
| Imaging Study | imaging_study_id | radiology_order_id | Imaging event and PACS reference |
| Radiology Report | radiology_report_id | imaging_study_id, radiologist_id | Report and verification |
| Prescription | prescription_id | encounter_id, doctor_id | Medication prescription |
| Prescription Item | prescription_item_id | prescription_id, medication_id | Ordered medication item |
| Dispense Transaction | dispense_id | prescription_item_id, pharmacist_id, stock_batch_id | Medication dispensing |
| Surgery Request | surgery_request_id | encounter_id, doctor_id | Surgery request |
| Operation Schedule | operation_schedule_id | surgery_request_id, operation_room_id | Theatre schedule |
| Operative Note | operative_note_id | operation_schedule_id, surgeon_id | Operation documentation |
| Anesthesia Record | anesthesia_record_id | operation_schedule_id, anesthesiologist_id | Anesthesia documentation |
| Maternity Admission | maternity_admission_id | admission_id, patient_id | Maternity episode |
| Delivery Record | delivery_record_id | maternity_admission_id | Delivery details |
| Newborn Record | newborn_id | delivery_record_id, mother_patient_id | Newborn linked to mother |
| Endoscopy Request | endoscopy_request_id | encounter_id, doctor_id | Endoscopy request |
| Endoscopy Procedure | endoscopy_procedure_id | endoscopy_request_id | Procedure event |
| Endoscopy Report | endoscopy_report_id | endoscopy_procedure_id, doctor_id | Endoscopy findings |

### 4.6 Financial, Insurance, and Inventory Entities

| Entity | Primary Key | Important Foreign Keys | Notes |
| --- | --- | --- | --- |
| Patient Account | account_id | patient_id, branch_id | Patient financial account |
| Charge | charge_id | account_id, encounter_id, service_id | Service charge |
| Invoice | invoice_id | account_id, branch_id | Invoice header |
| Invoice Line | invoice_line_id | invoice_id, charge_id | Invoice detail |
| Payment | payment_id | invoice_id, cashier_user_id | Payment transaction |
| Receipt | receipt_id | payment_id | Receipt record |
| Deposit | deposit_id | account_id | Advance payment |
| Refund | refund_id | payment_id, approved_by_user_id | Refund transaction |
| Discount Approval | discount_approval_id | invoice_id, approved_by_user_id | Discount approval |
| Insurance Company | insurance_company_id | None | Payer organization |
| Insurance Policy | policy_id | patient_id, insurance_company_id | Patient coverage |
| Insurance Contract | contract_id | insurance_company_id, branch_id | Pricing and coverage rules |
| Pre-Approval | pre_approval_id | policy_id, encounter_id | Insurance approval |
| Insurance Claim | claim_id | invoice_id, insurance_company_id | Claim header |
| Claim Line | claim_line_id | claim_id, invoice_line_id | Claim details |
| Settlement | settlement_id | claim_id | Payment by insurer |
| Item | item_id | item_category_id | Medication, supply, equipment, consumable |
| Warehouse | warehouse_id | branch_id | Store or warehouse |
| Stock Location | stock_location_id | warehouse_id | Bin, shelf, department store |
| Stock Batch | stock_batch_id | item_id, warehouse_id | Batch, expiry, quantity |
| Stock Movement | stock_movement_id | item_id, warehouse_id, stock_batch_id | Receive, issue, transfer, consume |

## 5. Relationship Standards

### 5.1 One-to-Many Relationships

- Hospital to Branch.
- Branch to Department.
- Department to Clinic.
- Department to Ward.
- Ward to Room.
- Room to Bed.
- Patient to Encounter.
- Encounter to Medical Order.
- Patient Account to Charge.
- Invoice to Invoice Line.
- Warehouse to Stock Movement.

### 5.2 Many-to-Many Relationships

Many-to-many relationships must use associative entities:

- User Account to Role through User Role.
- Role to Permission through Role Permission.
- Staff to Department Assignment if future multi-department employment is needed.
- Surgery Schedule to Surgical Team Member if detailed team tracking is required.
- Report to Role through Report Permission if dashboard authorization is needed.

### 5.3 Optional Relationships

- Encounter may be linked to an appointment, admission, emergency case, procedure, or external referral.
- User Account may link to Employee for staff users, but patient portal users may require a separate patient login model later.
- Medical Order may produce a lab order, radiology order, prescription, surgery request, admission request, endoscopy request, or other service-specific record.

## 6. Primary Key and Foreign Key Requirements

### 6.1 Primary Keys

- Every table must have a single-column surrogate primary key unless an architecture decision approves otherwise.
- Primary keys must be immutable.
- Primary keys must not contain business meaning.
- Oracle identity columns or sequence-backed identifiers may be considered during physical design.

### 6.2 Foreign Keys

- Core relationships must use foreign keys.
- Foreign keys must be indexed when used for frequent joins or filtering.
- Cross-module foreign keys are allowed inside the modular monolith when they protect integrity, but ownership boundaries must be documented.
- Physical design may use restricted FK enforcement for selected high-volume integration or audit tables if approved later.

## 7. Required Constraint Categories

- NOT NULL constraints for required business fields.
- UNIQUE constraints for stable business identifiers.
- CHECK constraints or lookup references for statuses and types.
- Foreign key constraints for core relationships.
- Date validity constraints where possible, such as end date after start date.
- Amount constraints for non-negative financial values where business rules require.
- Quantity constraints for non-negative stock balances and movement quantities where applicable.
- Status transition rules enforced through application services and, where appropriate, database constraints.

