# Tables Grouped by Module

## 1. Purpose

This document lists planned logical tables grouped by hospital module. Names are proposed logical names for design discussion only and are not physical Oracle DDL.

## 2. Naming Convention Draft

Logical table names use uppercase snake case in this document for clarity. Final physical naming will be confirmed during Oracle schema design.

## 3. Organization and Multi-Branch Foundation

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| HOSPITAL | HOSPITAL_ID | None | Hospital group or main hospital |
| BRANCH | BRANCH_ID | HOSPITAL_ID | Hospital branch or campus |
| DEPARTMENT | DEPARTMENT_ID | BRANCH_ID, PARENT_DEPARTMENT_ID | Clinical and administrative departments |
| UNIT | UNIT_ID | DEPARTMENT_ID | Internal units |
| CLINIC | CLINIC_ID | BRANCH_ID, DEPARTMENT_ID | Internal and outpatient clinics |
| WARD | WARD_ID | BRANCH_ID, DEPARTMENT_ID | Inpatient wards |
| ROOM | ROOM_ID | WARD_ID | Rooms |
| BED | BED_ID | ROOM_ID | Beds |
| SERVICE_CATEGORY | SERVICE_CATEGORY_ID | None | Service classification |
| SERVICE | SERVICE_ID | SERVICE_CATEGORY_ID, DEPARTMENT_ID | Billable and orderable services |

## 4. User Management, Roles, Permissions, and Audit Logs

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| USER_ACCOUNT | USER_ID | EMPLOYEE_ID | System user login identity |
| REFRESH_TOKEN | REFRESH_TOKEN_ID | USER_ID | JWT refresh token lifecycle |
| ROLE | ROLE_ID | None | Role definition |
| PERMISSION | PERMISSION_ID | None | Atomic permission |
| USER_ROLE | USER_ROLE_ID | USER_ID, ROLE_ID | User to role assignment |
| ROLE_PERMISSION | ROLE_PERMISSION_ID | ROLE_ID, PERMISSION_ID | Role permission assignment |
| USER_ACCESS_SCOPE | ACCESS_SCOPE_ID | USER_ID, BRANCH_ID, DEPARTMENT_ID, CLINIC_ID, WARD_ID | Scope-limited access |
| LOGIN_HISTORY | LOGIN_HISTORY_ID | USER_ID | Login success and failure history |
| AUDIT_LOG | AUDIT_LOG_ID | USER_ID, PATIENT_ID, BRANCH_ID | Cross-module audit activity |
| BREAK_GLASS_ACCESS_EVENT | BREAK_GLASS_ID | USER_ID, PATIENT_ID, ENCOUNTER_ID | Emergency access |

## 5. Patient Management and Medical Records

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| PATIENT | PATIENT_ID | PRIMARY_BRANCH_ID | Enterprise patient profile |
| PATIENT_IDENTIFIER | PATIENT_IDENTIFIER_ID | PATIENT_ID | MRN, national ID, passport, legacy ID |
| PATIENT_CONTACT | PATIENT_CONTACT_ID | PATIENT_ID | Phone, email, address |
| EMERGENCY_CONTACT | EMERGENCY_CONTACT_ID | PATIENT_ID | Emergency contacts |
| GUARDIAN | GUARDIAN_ID | PATIENT_ID | Guardian records |
| PATIENT_ALLERGY | PATIENT_ALLERGY_ID | PATIENT_ID | Allergies |
| PATIENT_ALERT | PATIENT_ALERT_ID | PATIENT_ID | Clinical and administrative alerts |
| MEDICAL_RECORD | MEDICAL_RECORD_ID | PATIENT_ID | Longitudinal record |
| ENCOUNTER | ENCOUNTER_ID | PATIENT_ID, BRANCH_ID, DEPARTMENT_ID, CLINIC_ID | Visit or care episode |
| CLINICAL_NOTE | CLINICAL_NOTE_ID | ENCOUNTER_ID, AUTHOR_USER_ID | Clinical notes |
| DIAGNOSIS | DIAGNOSIS_ID | ENCOUNTER_ID, AUTHOR_USER_ID | Diagnoses |
| PROCEDURE_RECORD | PROCEDURE_RECORD_ID | ENCOUNTER_ID, SERVICE_ID | Procedure records |
| MEDICAL_ORDER | ORDER_ID | ENCOUNTER_ID, ORDERING_DOCTOR_ID, SERVICE_ID | Clinical orders |
| VITAL_SIGN | VITAL_SIGN_ID | ENCOUNTER_ID, RECORDED_BY_USER_ID | Vitals |
| CONSENT_RECORD | CONSENT_ID | PATIENT_ID, ENCOUNTER_ID | Consent metadata |
| DOCUMENT_ATTACHMENT | DOCUMENT_ID | PATIENT_ID, ENCOUNTER_ID, UPLOADED_BY_USER_ID | File metadata |
| DISCHARGE_SUMMARY | DISCHARGE_SUMMARY_ID | ADMISSION_ID, ENCOUNTER_ID, DOCTOR_ID | Discharge documentation |

## 6. Doctors, Nurses, and HR

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| EMPLOYEE | EMPLOYEE_ID | BRANCH_ID, DEPARTMENT_ID, JOB_TITLE_ID | Staff master record |
| DOCTOR_PROFILE | DOCTOR_ID | EMPLOYEE_ID, SPECIALTY_ID | Doctor-specific profile |
| NURSE_PROFILE | NURSE_ID | EMPLOYEE_ID | Nurse-specific profile |
| SPECIALTY | SPECIALTY_ID | None | Medical specialties |
| STAFF_CREDENTIAL | CREDENTIAL_ID | EMPLOYEE_ID | Licenses and credentials |
| JOB_TITLE | JOB_TITLE_ID | None | HR job titles |
| SHIFT | SHIFT_ID | BRANCH_ID, DEPARTMENT_ID | Shift definition |
| ATTENDANCE_RECORD | ATTENDANCE_ID | EMPLOYEE_ID, SHIFT_ID | Attendance data |
| LEAVE_REQUEST | LEAVE_REQUEST_ID | EMPLOYEE_ID, APPROVER_USER_ID | Leave workflow |

## 7. Appointments, Internal Clinics, and Outpatient Clinics

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| DOCTOR_SCHEDULE | SCHEDULE_ID | DOCTOR_ID, CLINIC_ID, BRANCH_ID | Doctor availability |
| APPOINTMENT | APPOINTMENT_ID | PATIENT_ID, DOCTOR_ID, CLINIC_ID, BRANCH_ID | Appointment booking |
| CLINIC_QUEUE_ENTRY | QUEUE_ENTRY_ID | APPOINTMENT_ID, ENCOUNTER_ID, CLINIC_ID | Queue management |
| REFERRAL | REFERRAL_ID | SOURCE_ENCOUNTER_ID, TARGET_DEPARTMENT_ID, TARGET_CLINIC_ID | Internal referral |
| FOLLOW_UP | FOLLOW_UP_ID | ENCOUNTER_ID, APPOINTMENT_ID | Follow-up planning |

## 8. Emergency Department

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| EMERGENCY_CASE | EMERGENCY_CASE_ID | ENCOUNTER_ID, BRANCH_ID | Emergency episode |
| TRIAGE_RECORD | TRIAGE_ID | EMERGENCY_CASE_ID, NURSE_ID | Triage assessment |
| OBSERVATION_RECORD | OBSERVATION_ID | EMERGENCY_CASE_ID | Observation tracking |
| EMERGENCY_DISPOSITION | DISPOSITION_ID | EMERGENCY_CASE_ID | Discharge, admission, transfer, death |

## 9. Inpatient Admission

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| ADMISSION | ADMISSION_ID | PATIENT_ID, ENCOUNTER_ID, BRANCH_ID, WARD_ID | Inpatient admission |
| BED_ASSIGNMENT | BED_ASSIGNMENT_ID | ADMISSION_ID, BED_ID | Bed assignment history |
| WARD_TRANSFER | WARD_TRANSFER_ID | ADMISSION_ID, FROM_WARD_ID, TO_WARD_ID | Ward transfers |
| NURSING_CARE_PLAN | CARE_PLAN_ID | ADMISSION_ID, NURSE_ID | Nursing plans |
| MEDICATION_ADMINISTRATION_RECORD | MAR_ID | ADMISSION_ID, PRESCRIPTION_ITEM_ID, NURSE_ID | Medication administration |
| DISCHARGE_CLEARANCE | DISCHARGE_CLEARANCE_ID | ADMISSION_ID, DEPARTMENT_ID | Clearance workflow |

## 10. Laboratory

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| LAB_ORDER | LAB_ORDER_ID | ORDER_ID, ENCOUNTER_ID | Lab order |
| LAB_SAMPLE | SAMPLE_ID | LAB_ORDER_ID | Sample collection |
| LAB_RESULT | LAB_RESULT_ID | SAMPLE_ID, VERIFIED_BY_USER_ID | Lab result |
| LAB_ANALYZER_MESSAGE | ANALYZER_MESSAGE_ID | LAB_ORDER_ID, SAMPLE_ID | Analyzer/LIS integration |
| LAB_CRITICAL_ALERT | LAB_CRITICAL_ALERT_ID | LAB_RESULT_ID, NOTIFIED_USER_ID | Critical result alert |

## 11. Radiology

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| RADIOLOGY_ORDER | RADIOLOGY_ORDER_ID | ORDER_ID, ENCOUNTER_ID | Radiology order |
| MODALITY | MODALITY_ID | BRANCH_ID | Imaging modality |
| IMAGING_STUDY | IMAGING_STUDY_ID | RADIOLOGY_ORDER_ID, MODALITY_ID | Imaging study |
| RADIOLOGY_REPORT | RADIOLOGY_REPORT_ID | IMAGING_STUDY_ID, RADIOLOGIST_ID | Radiology report |
| PACS_REFERENCE | PACS_REFERENCE_ID | IMAGING_STUDY_ID | PACS reference |
| RADIOLOGY_CRITICAL_ALERT | RADIOLOGY_CRITICAL_ALERT_ID | RADIOLOGY_REPORT_ID, NOTIFIED_USER_ID | Critical finding alert |

## 12. Pharmacy

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| MEDICATION | MEDICATION_ID | ITEM_ID | Medication master |
| PRESCRIPTION | PRESCRIPTION_ID | ENCOUNTER_ID, DOCTOR_ID | Prescription |
| PRESCRIPTION_ITEM | PRESCRIPTION_ITEM_ID | PRESCRIPTION_ID, MEDICATION_ID | Prescription item |
| DISPENSE_TRANSACTION | DISPENSE_ID | PRESCRIPTION_ITEM_ID, PHARMACIST_ID, STOCK_BATCH_ID | Dispensing |
| MEDICATION_RETURN | MEDICATION_RETURN_ID | DISPENSE_ID | Return |
| CONTROLLED_DRUG_LOG | CONTROLLED_DRUG_LOG_ID | MEDICATION_ID, DISPENSE_ID | Controlled medication audit |
| DRUG_INTERACTION_RULE | DRUG_INTERACTION_RULE_ID | MEDICATION_ID | Drug interaction rules |

## 13. Operations / Surgery

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| SURGERY_REQUEST | SURGERY_REQUEST_ID | ENCOUNTER_ID, DOCTOR_ID | Surgery request |
| OPERATION_ROOM | OPERATION_ROOM_ID | BRANCH_ID, DEPARTMENT_ID | Operation theatre |
| OPERATION_SCHEDULE | OPERATION_SCHEDULE_ID | SURGERY_REQUEST_ID, OPERATION_ROOM_ID | Theatre schedule |
| SURGICAL_TEAM_MEMBER | SURGICAL_TEAM_MEMBER_ID | OPERATION_SCHEDULE_ID, EMPLOYEE_ID | Surgery team |
| OPERATIVE_NOTE | OPERATIVE_NOTE_ID | OPERATION_SCHEDULE_ID, SURGEON_ID | Operative note |
| ANESTHESIA_RECORD | ANESTHESIA_RECORD_ID | OPERATION_SCHEDULE_ID, ANESTHESIOLOGIST_ID | Anesthesia record |
| SURGERY_SUPPLY_USAGE | SURGERY_SUPPLY_USAGE_ID | OPERATION_SCHEDULE_ID, ITEM_ID, STOCK_BATCH_ID | Used supplies |

## 14. Maternity / Delivery

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| MATERNITY_ADMISSION | MATERNITY_ADMISSION_ID | ADMISSION_ID, PATIENT_ID | Maternity episode |
| LABOR_RECORD | LABOR_RECORD_ID | MATERNITY_ADMISSION_ID | Labor tracking |
| DELIVERY_RECORD | DELIVERY_RECORD_ID | MATERNITY_ADMISSION_ID | Delivery documentation |
| NEWBORN_RECORD | NEWBORN_ID | DELIVERY_RECORD_ID, MOTHER_PATIENT_ID | Newborn record |
| MOTHER_BABY_LINK | MOTHER_BABY_LINK_ID | MOTHER_PATIENT_ID, NEWBORN_ID | Mother-baby linkage |

## 15. Endoscopy

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| ENDOSCOPY_REQUEST | ENDOSCOPY_REQUEST_ID | ENCOUNTER_ID, DOCTOR_ID | Endoscopy request |
| ENDOSCOPY_PROCEDURE | ENDOSCOPY_PROCEDURE_ID | ENDOSCOPY_REQUEST_ID | Procedure event |
| ENDOSCOPY_REPORT | ENDOSCOPY_REPORT_ID | ENDOSCOPY_PROCEDURE_ID, DOCTOR_ID | Findings and report |
| ENDOSCOPY_SAMPLE | ENDOSCOPY_SAMPLE_ID | ENDOSCOPY_PROCEDURE_ID, LAB_ORDER_ID | Biopsy/sample link |

## 16. Accounting, Billing, and Insurance

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| PATIENT_ACCOUNT | ACCOUNT_ID | PATIENT_ID, BRANCH_ID | Patient account |
| CHARGE | CHARGE_ID | ACCOUNT_ID, ENCOUNTER_ID, SERVICE_ID | Charge capture |
| INVOICE | INVOICE_ID | ACCOUNT_ID, BRANCH_ID | Invoice |
| INVOICE_LINE | INVOICE_LINE_ID | INVOICE_ID, CHARGE_ID | Invoice line |
| PAYMENT | PAYMENT_ID | INVOICE_ID, CASHIER_USER_ID | Payment |
| RECEIPT | RECEIPT_ID | PAYMENT_ID | Receipt |
| DEPOSIT | DEPOSIT_ID | ACCOUNT_ID | Advance payment |
| REFUND | REFUND_ID | PAYMENT_ID, APPROVED_BY_USER_ID | Refund |
| DISCOUNT_APPROVAL | DISCOUNT_APPROVAL_ID | INVOICE_ID, APPROVED_BY_USER_ID | Discount approval |
| INSURANCE_COMPANY | INSURANCE_COMPANY_ID | None | Insurance payer |
| INSURANCE_POLICY | POLICY_ID | PATIENT_ID, INSURANCE_COMPANY_ID | Patient policy |
| INSURANCE_CONTRACT | CONTRACT_ID | INSURANCE_COMPANY_ID, BRANCH_ID | Contract and price rules |
| PRE_APPROVAL | PRE_APPROVAL_ID | POLICY_ID, ENCOUNTER_ID | Insurance pre-approval |
| INSURANCE_CLAIM | CLAIM_ID | INVOICE_ID, INSURANCE_COMPANY_ID | Claim |
| CLAIM_LINE | CLAIM_LINE_ID | CLAIM_ID, INVOICE_LINE_ID | Claim line |
| SETTLEMENT | SETTLEMENT_ID | CLAIM_ID | Insurance settlement |

## 17. Warehouses and Inventory

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| ITEM_CATEGORY | ITEM_CATEGORY_ID | None | Item category |
| ITEM | ITEM_ID | ITEM_CATEGORY_ID | Item master |
| WAREHOUSE | WAREHOUSE_ID | BRANCH_ID | Warehouse or store |
| STOCK_LOCATION | STOCK_LOCATION_ID | WAREHOUSE_ID | Physical stock location |
| STOCK_BATCH | STOCK_BATCH_ID | ITEM_ID, WAREHOUSE_ID | Batch, serial, expiry |
| STOCK_MOVEMENT | STOCK_MOVEMENT_ID | ITEM_ID, WAREHOUSE_ID, STOCK_BATCH_ID | Stock transaction |
| PURCHASE_REQUISITION | PURCHASE_REQUISITION_ID | BRANCH_ID, REQUESTED_BY_USER_ID | Purchase request |
| GOODS_RECEIPT | GOODS_RECEIPT_ID | WAREHOUSE_ID, RECEIVED_BY_USER_ID | Receiving |
| DEPARTMENT_STOCK_REQUEST | DEPARTMENT_STOCK_REQUEST_ID | DEPARTMENT_ID, WAREHOUSE_ID | Department stock request |
| INVENTORY_ADJUSTMENT | INVENTORY_ADJUSTMENT_ID | STOCK_BATCH_ID, APPROVED_BY_USER_ID | Stock adjustment |

## 18. Medical Archive

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| ARCHIVE_FILE | ARCHIVE_FILE_ID | PATIENT_ID, BRANCH_ID | Physical or digital file |
| ARCHIVE_DOCUMENT_INDEX | ARCHIVE_DOCUMENT_INDEX_ID | ARCHIVE_FILE_ID, DOCUMENT_ID | Document index |
| ARCHIVE_REQUEST | ARCHIVE_REQUEST_ID | ARCHIVE_FILE_ID, REQUESTED_BY_USER_ID | File request |
| ARCHIVE_MOVEMENT | ARCHIVE_MOVEMENT_ID | ARCHIVE_FILE_ID, FROM_LOCATION_ID, TO_LOCATION_ID | File movement |

## 19. IT Department

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| IT_TICKET | IT_TICKET_ID | REQUESTED_BY_USER_ID, ASSIGNED_TO_USER_ID, DEPARTMENT_ID | IT support ticket |
| IT_ASSET | IT_ASSET_ID | BRANCH_ID, DEPARTMENT_ID, ASSIGNED_USER_ID | Hardware or software asset |
| ACCESS_REQUEST | ACCESS_REQUEST_ID | REQUESTED_FOR_USER_ID, APPROVER_USER_ID | Access request workflow |
| IT_INCIDENT | IT_INCIDENT_ID | IT_TICKET_ID | Incident record |

## 20. Maintenance

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| EQUIPMENT_ASSET | EQUIPMENT_ASSET_ID | BRANCH_ID, DEPARTMENT_ID | Facility or biomedical asset |
| MAINTENANCE_REQUEST | MAINTENANCE_REQUEST_ID | EQUIPMENT_ASSET_ID, REQUESTED_BY_USER_ID | Maintenance request |
| WORK_ORDER | WORK_ORDER_ID | MAINTENANCE_REQUEST_ID, ASSIGNED_TO_EMPLOYEE_ID | Work order |
| PREVENTIVE_MAINTENANCE_SCHEDULE | PM_SCHEDULE_ID | EQUIPMENT_ASSET_ID | Preventive maintenance |
| SPARE_PART_USAGE | SPARE_PART_USAGE_ID | WORK_ORDER_ID, ITEM_ID, STOCK_BATCH_ID | Spare parts used |

## 21. SMS Notifications, Integrations, Reports, and Dashboards

| Logical Table | Primary Key | Key Foreign Keys | Purpose |
| --- | --- | --- | --- |
| SMS_TEMPLATE | SMS_TEMPLATE_ID | None | SMS template |
| SMS_MESSAGE | SMS_MESSAGE_ID | SMS_TEMPLATE_ID, PATIENT_ID, USER_ID | Outbound SMS |
| NOTIFICATION | NOTIFICATION_ID | USER_ID, PATIENT_ID | In-app or operational notification |
| INTEGRATION_ENDPOINT | INTEGRATION_ENDPOINT_ID | None | External system definition |
| INTEGRATION_EVENT | INTEGRATION_EVENT_ID | INTEGRATION_ENDPOINT_ID | Integration request/event log |
| INTEGRATION_ERROR | INTEGRATION_ERROR_ID | INTEGRATION_EVENT_ID | Integration error detail |
| REPORT_DEFINITION | REPORT_DEFINITION_ID | CREATED_BY_USER_ID | Report metadata |
| DASHBOARD_WIDGET | DASHBOARD_WIDGET_ID | REPORT_DEFINITION_ID | Dashboard widget |
| EXPORT_JOB | EXPORT_JOB_ID | REQUESTED_BY_USER_ID | Export tracking |

## 22. Cross-Module Relationships

- Patient Management links to all clinical modules through PATIENT and ENCOUNTER.
- Appointments create or reference outpatient ENCOUNTER records.
- Emergency cases reference ENCOUNTER and may create ADMISSION, SURGERY_REQUEST, LAB_ORDER, RADIOLOGY_ORDER, PRESCRIPTION, or CHARGE records.
- Inpatient Admission references PATIENT, ENCOUNTER, WARD, BED, and nursing/medication records.
- Medical Orders route clinical work to Laboratory, Radiology, Pharmacy, Surgery, Endoscopy, Admission, and other service modules.
- Pharmacy consumes inventory through STOCK_BATCH and STOCK_MOVEMENT.
- Surgery consumes inventory through SURGERY_SUPPLY_USAGE and STOCK_MOVEMENT.
- Billing receives CHARGE records from all billable modules.
- Insurance references patient policy, encounter, invoice, and claim records.
- Medical Archive references PATIENT, DOCUMENT_ATTACHMENT, and archive movement records.
- IT and Maintenance may reference EMPLOYEE, USER_ACCOUNT, DEPARTMENT, BRANCH, and INVENTORY items.
- Audit Logs reference the acting USER_ACCOUNT and may reference PATIENT, ENCOUNTER, BRANCH, module name, entity name, and record identifier.

