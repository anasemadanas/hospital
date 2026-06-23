package com.company.hospital.domain.entities;

import com.company.hospital.domain.exceptions.BusinessException;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

public final class ClinicalSupportEntities {
    private ClinicalSupportEntities() {}

    @Entity
    @Table(name = "INSURANCE_CLAIM")
    public static class InsuranceClaim extends AuditableEntity {
        @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "insurance_claim_seq")
        @SequenceGenerator(name = "insurance_claim_seq", sequenceName = "INSURANCE_CLAIM_SEQ", allocationSize = 50)
        @Column(name = "INSURANCE_CLAIM_ID") private Long id;
        @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "PATIENT_ID", nullable = false) private Patient patient;
        @Column(name = "CLAIM_NUMBER", nullable = false, unique = true, length = 60) private String claimNumber;
        @Column(name = "AMOUNT", nullable = false, precision = 19, scale = 2) private BigDecimal amount;
        @Column(name = "APPROVED_AMOUNT", precision = 19, scale = 2) private BigDecimal approvedAmount = BigDecimal.ZERO;
        @Column(name = "PAID_AMOUNT", precision = 19, scale = 2) private BigDecimal paidAmount = BigDecimal.ZERO;
        @Column(name = "PATIENT_BALANCE", precision = 19, scale = 2) private BigDecimal patientBalance = BigDecimal.ZERO;
        @Column(name = "STATUS", nullable = false, length = 30) private String status = "DRAFT";
        @Column(name = "SUBMITTED_AT") private Instant submittedAt;
        @Column(name = "REVIEWED_AT") private Instant reviewedAt;
        @Column(name = "DECIDED_AT") private Instant decidedAt;
        @Column(name = "SUBMISSION_COUNT", nullable = false) private int submissionCount;
        @Column(name = "RESPONSE_REFERENCE", length = 500) private String responseReference;
        @Column(name = "REJECTION_REASON", length = 1000) private String rejectionReason;

        protected InsuranceClaim() {}
        public InsuranceClaim(Patient patient, String claimNumber, BigDecimal amount) {
            this.patient = patient; this.claimNumber = claimNumber; this.amount = amount; this.patientBalance = amount;
        }
        public void submit() {
            require("DRAFT", "RESUBMITTED");
            status = "SUBMITTED"; submittedAt = Instant.now(); submissionCount++; rejectionReason = null;
        }
        public void review() { require("SUBMITTED"); status = "UNDER_REVIEW"; reviewedAt = Instant.now(); }
        public void approve(BigDecimal approved, String reference) {
            require("UNDER_REVIEW");
            if (approved == null || approved.signum() < 0 || approved.compareTo(amount) > 0) throw new BusinessException("INVALID_APPROVAL_AMOUNT", "Approved amount must be between zero and the claim amount.");
            status = "APPROVED"; approvedAmount = approved; patientBalance = amount.subtract(approved); responseReference = reference; decidedAt = Instant.now();
        }
        public void reject(String reason, String reference) {
            require("UNDER_REVIEW");
            if (reason == null || reason.isBlank()) throw new BusinessException("REJECTION_REASON_REQUIRED", "A rejection reason is required.");
            status = "REJECTED"; rejectionReason = reason; responseReference = reference; decidedAt = Instant.now();
        }
        public void resubmit() { require("REJECTED"); status = "RESUBMITTED"; }
        public void recordPayment(BigDecimal payment) {
            if (payment == null || payment.signum() <= 0) throw new BusinessException("INVALID_PAYMENT_AMOUNT", "Payment amount must be greater than zero.");
            paidAmount = paidAmount.add(payment);
            patientBalance = patientBalance.subtract(payment).max(BigDecimal.ZERO);
        }
        private void require(String... states) {
            for (String state : states) if (state.equals(status)) return;
            throw new BusinessException("INVALID_CLAIM_TRANSITION", "Claim cannot move from " + status + " using this operation.");
        }
        public Long getId() { return id; }
        public Patient getPatient() { return patient; }
        public String getClaimNumber() { return claimNumber; }
        public BigDecimal getAmount() { return amount; }
        public BigDecimal getApprovedAmount() { return approvedAmount; }
        public BigDecimal getPaidAmount() { return paidAmount; }
        public BigDecimal getPatientBalance() { return patientBalance; }
        public String getStatus() { return status; }
        public int getSubmissionCount() { return submissionCount; }
        public String getRejectionReason() { return rejectionReason; }
    }

    @Entity
    @Table(name = "REVENUE_TRANSACTION")
    public static class RevenueTransaction extends AuditableEntity {
        @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "revenue_transaction_seq")
        @SequenceGenerator(name = "revenue_transaction_seq", sequenceName = "REVENUE_TRANSACTION_SEQ", allocationSize = 50)
        @Column(name = "REVENUE_TRANSACTION_ID") private Long id;
        @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "PATIENT_ID", nullable = false) private Patient patient;
        @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "INSURANCE_CLAIM_ID") private InsuranceClaim claim;
        @Column(name = "TRANSACTION_TYPE", nullable = false, length = 40) private String type;
        @Column(name = "AMOUNT", nullable = false, precision = 19, scale = 2) private BigDecimal amount;
        @Column(name = "OCCURRED_AT", nullable = false) private Instant occurredAt = Instant.now();
        @Column(name = "REFERENCE", length = 200) private String reference;
        @Column(name = "NOTES", length = 1000) private String notes;

        protected RevenueTransaction() {}
        public RevenueTransaction(Patient patient, InsuranceClaim claim, String type, BigDecimal amount, String reference, String notes) {
            this.patient = patient; this.claim = claim; this.type = type; this.amount = amount; this.reference = reference; this.notes = notes;
        }
        public Long getId() { return id; }
        public String getType() { return type; }
        public BigDecimal getAmount() { return amount; }
    }

    @Entity @Table(name = "DRUG_INTERACTION_RULE")
    public static class DrugInteractionRule extends AuditableEntity {
        @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "drug_interaction_rule_seq")
        @SequenceGenerator(name = "drug_interaction_rule_seq", sequenceName = "DRUG_INTERACTION_RULE_SEQ", allocationSize = 50)
        @Column(name = "DRUG_INTERACTION_RULE_ID") Long id;
        String medicationA; String medicationB; String severity; String message; boolean active = true;
        protected DrugInteractionRule() {}
        public DrugInteractionRule(String a, String b, String s, String m) { medicationA=a; medicationB=b; severity=s; message=m; }
        public String getMedicationA(){return medicationA;} public String getMedicationB(){return medicationB;} public String getSeverity(){return severity;} public String getMessage(){return message;}
    }

    @Entity @Table(name = "CLINICAL_ALERT")
    public static class ClinicalAlert extends AuditableEntity {
        @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "clinical_alert_seq")
        @SequenceGenerator(name = "clinical_alert_seq", sequenceName = "CLINICAL_ALERT_SEQ", allocationSize = 50)
        @Column(name = "CLINICAL_ALERT_ID") Long id;
        @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "PATIENT_ID") Patient patient;
        String alertType; String severity; String message; String status = "OPEN";
        protected ClinicalAlert() {}
        public ClinicalAlert(Patient p,String t,String s,String m){patient=p;alertType=t;severity=s;message=m;}
        public void acknowledge(){status="ACKNOWLEDGED";} public Long getId(){return id;}
    }
}
