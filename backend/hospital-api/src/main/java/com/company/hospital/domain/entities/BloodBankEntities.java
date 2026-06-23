package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

public final class BloodBankEntities {
    private BloodBankEntities() {}

    @Entity
    @Table(name = "BLOOD_DONOR")
    public static class BloodDonor extends AuditableEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "blood_donor_seq")
        @SequenceGenerator(name = "blood_donor_seq", sequenceName = "BLOOD_DONOR_SEQ", allocationSize = 50)
        @Column(name = "BLOOD_DONOR_ID")
        private Long id;

        @Column(name = "DONOR_CODE", nullable = false, unique = true, length = 80)
        private String donorCode;

        @Column(name = "FULL_NAME", nullable = false, length = 220)
        private String fullName;

        @Column(name = "BLOOD_GROUP", nullable = false, length = 20)
        private String bloodGroup;

        @Column(name = "PHONE_NUMBER", length = 40)
        private String phoneNumber;

        @Column(name = "EMAIL_ADDRESS", length = 160)
        private String emailAddress;

        @Column(name = "LAST_DONATION_DATE")
        private LocalDate lastDonationDate;

        @Column(name = "ELIGIBILITY_STATUS", nullable = false, length = 40)
        private String eligibilityStatus = "ELIGIBLE";

        @Column(name = "NOTES", length = 1000)
        private String notes;

        protected BloodDonor() {}

        public BloodDonor(String donorCode, String fullName, String bloodGroup, String phoneNumber, String emailAddress, LocalDate lastDonationDate, String eligibilityStatus, String notes) {
            this.donorCode = donorCode;
            this.fullName = fullName;
            this.bloodGroup = bloodGroup;
            this.phoneNumber = phoneNumber;
            this.emailAddress = emailAddress;
            this.lastDonationDate = lastDonationDate;
            if (eligibilityStatus != null && !eligibilityStatus.isBlank()) {
                this.eligibilityStatus = eligibilityStatus;
            }
            this.notes = notes;
        }

        public void update(String donorCode, String fullName, String bloodGroup, String phoneNumber, String emailAddress, LocalDate lastDonationDate, String eligibilityStatus, String notes) {
            this.donorCode = donorCode;
            this.fullName = fullName;
            this.bloodGroup = bloodGroup;
            this.phoneNumber = phoneNumber;
            this.emailAddress = emailAddress;
            this.lastDonationDate = lastDonationDate;
            if (eligibilityStatus != null && !eligibilityStatus.isBlank()) {
                this.eligibilityStatus = eligibilityStatus;
            }
            this.notes = notes;
        }

        public Long getId() { return id; }
        public String getDonorCode() { return donorCode; }
        public String getFullName() { return fullName; }
        public String getBloodGroup() { return bloodGroup; }
        public String getPhoneNumber() { return phoneNumber; }
        public String getEmailAddress() { return emailAddress; }
        public LocalDate getLastDonationDate() { return lastDonationDate; }
        public String getEligibilityStatus() { return eligibilityStatus; }
        public String getNotes() { return notes; }
    }

    @Entity
    @Table(name = "BLOOD_REQUEST")
    public static class BloodRequest extends AuditableEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "blood_request_seq")
        @SequenceGenerator(name = "blood_request_seq", sequenceName = "BLOOD_REQUEST_SEQ", allocationSize = 50)
        @Column(name = "BLOOD_REQUEST_ID")
        private Long id;

        @Column(name = "REQUEST_NUMBER", nullable = false, unique = true, length = 80)
        private String requestNumber;

        @Column(name = "PATIENT_ID", nullable = false)
        private Long patientId;

        @Column(name = "REQUESTED_BY", nullable = false, length = 220)
        private String requestedBy;

        @Column(name = "REQUESTED_BLOOD_GROUP", nullable = false, length = 20)
        private String requestedBloodGroup;

        @Column(name = "COMPONENT_TYPE", nullable = false, length = 60)
        private String componentType;

        @Column(name = "UNITS_REQUESTED", nullable = false)
        private Integer unitsRequested = 1;

        @Column(name = "UNITS_FULFILLED", nullable = false)
        private Integer unitsFulfilled = 0;

        @Column(name = "PRIORITY", nullable = false, length = 30)
        private String priority = "NORMAL";

        @Column(name = "STATUS", nullable = false, length = 30)
        private String status = "PENDING";

        @Column(name = "REQUESTED_AT", nullable = false)
        private Instant requestedAt = Instant.now();

        @Column(name = "NEEDED_BY")
        private LocalDate neededBy;

        @Column(name = "COMPATIBILITY_STATUS", length = 30)
        private String compatibilityStatus;

        @Column(name = "NOTES", length = 1000)
        private String notes;

        protected BloodRequest() {}

        public BloodRequest(Long patientId, String requestedBy, String requestedBloodGroup, String componentType, Integer unitsRequested, String priority, LocalDate neededBy, String notes) {
            this.patientId = patientId;
            this.requestedBy = requestedBy;
            this.requestedBloodGroup = requestedBloodGroup;
            this.componentType = componentType;
            if (unitsRequested != null && unitsRequested > 0) {
                this.unitsRequested = unitsRequested;
            }
            if (priority != null && !priority.isBlank()) {
                this.priority = priority;
            }
            this.neededBy = neededBy;
            this.notes = notes;
        }

        public void update(Long patientId, String requestedBy, String requestedBloodGroup, String componentType, Integer unitsRequested, String priority, LocalDate neededBy, String status, String notes) {
            this.patientId = patientId;
            this.requestedBy = requestedBy;
            this.requestedBloodGroup = requestedBloodGroup;
            this.componentType = componentType;
            if (unitsRequested != null && unitsRequested > 0) {
                this.unitsRequested = unitsRequested;
            }
            if (priority != null && !priority.isBlank()) {
                this.priority = priority;
            }
            this.neededBy = neededBy;
            if (status != null && !status.isBlank()) {
                this.status = status;
            }
            this.notes = notes;
        }

        public void markCompatible() { this.compatibilityStatus = "COMPATIBLE"; this.status = "COMPATIBLE"; }
        public void markRejected() { this.compatibilityStatus = "INCOMPATIBLE"; this.status = "REJECTED"; }
        public void markCrossMatched() { this.status = "CROSSMATCHED"; }
        public void markIssued() { this.status = "ISSUED"; this.unitsFulfilled = Math.min(this.unitsRequested, this.unitsFulfilled + 1); }
        public void markCompleted() { this.status = "COMPLETED"; this.unitsFulfilled = this.unitsRequested; }
        public void cancel() { this.status = "CANCELLED"; }

        public Long getId() { return id; }
        public String getRequestNumber() { return requestNumber; }
        public void setRequestNumber(String requestNumber) { this.requestNumber = requestNumber; }
        public Long getPatientId() { return patientId; }
        public String getRequestedBy() { return requestedBy; }
        public String getRequestedBloodGroup() { return requestedBloodGroup; }
        public String getComponentType() { return componentType; }
        public Integer getUnitsRequested() { return unitsRequested; }
        public Integer getUnitsFulfilled() { return unitsFulfilled; }
        public String getPriority() { return priority; }
        public String getStatus() { return status; }
        public Instant getRequestedAt() { return requestedAt; }
        public LocalDate getNeededBy() { return neededBy; }
        public String getCompatibilityStatus() { return compatibilityStatus; }
        public String getNotes() { return notes; }
    }

    @Entity
    @Table(name = "BLOOD_CROSS_MATCH")
    public static class BloodCrossMatch extends AuditableEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "blood_cross_match_seq")
        @SequenceGenerator(name = "blood_cross_match_seq", sequenceName = "BLOOD_CROSS_MATCH_SEQ", allocationSize = 50)
        @Column(name = "BLOOD_CROSS_MATCH_ID")
        private Long id;

        @Column(name = "BLOOD_REQUEST_ID", nullable = false)
        private Long requestId;

        @Column(name = "BLOOD_UNIT_ID", nullable = false)
        private Long unitId;

        @Column(name = "METHOD", nullable = false, length = 60)
        private String method;

        @Column(name = "RESULT", nullable = false, length = 30)
        private String result;

        @Column(name = "STATUS", nullable = false, length = 30)
        private String status;

        @Column(name = "PERFORMED_AT", nullable = false)
        private Instant performedAt = Instant.now();

        @Column(name = "NOTES", length = 1000)
        private String notes;

        protected BloodCrossMatch() {}

        public BloodCrossMatch(Long requestId, Long unitId, String method, String result, String status, String notes) {
            this.requestId = requestId;
            this.unitId = unitId;
            this.method = method;
            this.result = result;
            this.status = status;
            this.notes = notes;
        }

        public Long getId() { return id; }
        public Long getRequestId() { return requestId; }
        public Long getUnitId() { return unitId; }
        public String getMethod() { return method; }
        public String getResult() { return result; }
        public String getStatus() { return status; }
        public Instant getPerformedAt() { return performedAt; }
        public String getNotes() { return notes; }
    }

    @Entity
    @Table(name = "BLOOD_TRANSFUSION")
    public static class BloodTransfusion extends AuditableEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "blood_transfusion_seq")
        @SequenceGenerator(name = "blood_transfusion_seq", sequenceName = "BLOOD_TRANSFUSION_SEQ", allocationSize = 50)
        @Column(name = "BLOOD_TRANSFUSION_ID")
        private Long id;

        @Column(name = "TRANSFUSION_NUMBER", nullable = false, unique = true, length = 80)
        private String transfusionNumber;

        @Column(name = "BLOOD_REQUEST_ID", nullable = false)
        private Long requestId;

        @Column(name = "BLOOD_UNIT_ID", nullable = false)
        private Long unitId;

        @Column(name = "PATIENT_ID", nullable = false)
        private Long patientId;

        @Column(name = "STATUS", nullable = false, length = 30)
        private String status = "PENDING";

        @Column(name = "COMPATIBILITY_STATUS", nullable = false, length = 30)
        private String compatibilityStatus = "PENDING";

        @Column(name = "CROSSMATCH_STATUS", nullable = false, length = 30)
        private String crossmatchStatus = "PENDING";

        @Column(name = "SCHEDULED_AT")
        private Instant scheduledAt = Instant.now();

        @Column(name = "STARTED_AT")
        private Instant startedAt;

        @Column(name = "COMPLETED_AT")
        private Instant completedAt;

        @Column(name = "PERFORMER", nullable = false, length = 220)
        private String performer;

        @Column(name = "NOTES", length = 1000)
        private String notes;

        protected BloodTransfusion() {}

        public BloodTransfusion(String transfusionNumber, Long requestId, Long unitId, Long patientId, String performer, String notes) {
            this.transfusionNumber = transfusionNumber;
            this.requestId = requestId;
            this.unitId = unitId;
            this.patientId = patientId;
            this.performer = performer;
            this.notes = notes;
        }

        public void approveCompatibility() { this.compatibilityStatus = "COMPATIBLE"; }
        public void rejectCompatibility() { this.compatibilityStatus = "INCOMPATIBLE"; }
        public void markCrossmatched(String status) { this.crossmatchStatus = status; }
        public void start() { this.status = "IN_PROGRESS"; this.startedAt = Instant.now(); }
        public void complete() { this.status = "COMPLETED"; this.completedAt = Instant.now(); }
        public void cancel(String notes) { this.status = "CANCELLED"; this.notes = notes; }

        public Long getId() { return id; }
        public String getTransfusionNumber() { return transfusionNumber; }
        public Long getRequestId() { return requestId; }
        public Long getUnitId() { return unitId; }
        public Long getPatientId() { return patientId; }
        public String getStatus() { return status; }
        public String getCompatibilityStatus() { return compatibilityStatus; }
        public String getCrossmatchStatus() { return crossmatchStatus; }
        public Instant getScheduledAt() { return scheduledAt; }
        public Instant getStartedAt() { return startedAt; }
        public Instant getCompletedAt() { return completedAt; }
        public String getPerformer() { return performer; }
        public String getNotes() { return notes; }
    }
}
