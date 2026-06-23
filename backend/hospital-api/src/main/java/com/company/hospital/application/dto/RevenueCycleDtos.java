package com.company.hospital.application.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public final class RevenueCycleDtos {
    private RevenueCycleDtos() {}
    public record ClaimRequest(@NotNull Long patientId, @NotBlank @Size(max=60) String claimNumber, @NotNull @DecimalMin(value="0.01") BigDecimal amount) {}
    public record DecisionRequest(@NotNull @DecimalMin(value="0.00") BigDecimal approvedAmount, @Size(max=500) String responseReference) {}
    public record RejectionRequest(@NotBlank @Size(max=1000) String reason, @Size(max=500) String responseReference) {}
    public record PaymentRequest(@NotNull @DecimalMin(value="0.01") BigDecimal amount, @NotBlank @Pattern(regexp="PATIENT_PAYMENT|INSURANCE_PAYMENT") String type, @Size(max=200) String reference, @Size(max=1000) String notes) {}
    public record ClaimResponse(Long id, String claimNumber, Long patientId, BigDecimal amount, BigDecimal approvedAmount, BigDecimal paidAmount, BigDecimal outstandingBalance, String status, int submissionCount, String rejectionReason) {}
    public record RevenueResponse(Long id, String type, BigDecimal amount) {}
    public record FinancialDashboard(BigDecimal billed, BigDecimal approved, BigDecimal received, BigDecimal outstanding, long draftClaims, long submittedClaims, long rejectedClaims) {}
}
