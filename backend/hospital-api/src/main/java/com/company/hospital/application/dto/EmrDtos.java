package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.List;

public final class EmrDtos {
    private EmrDtos() {}
    public record VisitRequest(@NotNull Long patientId, @NotNull Long doctorId, @NotNull Long departmentId, Long appointmentId, @NotNull LocalDate visitDate, @NotNull VisitType visitType, @Size(max=1000) String chiefComplaint) {}
    public record VisitResponse(Long id, String visitNumber, Long patientId, String patientName, Long doctorId, String doctorName, Long departmentId, String departmentName, LocalDate visitDate, VisitType visitType, VisitStatus status, String chiefComplaint) {}
    public record DiagnosisRequest(@NotNull Long visitId, @NotNull DiagnosisType diagnosisType, @Size(max=60) String diagnosisCode, @NotBlank @Size(max=1000) String description) {}
    public record DiagnosisResponse(Long id, Long visitId, DiagnosisType diagnosisType, String diagnosisCode, String description) {}
    public record DoctorNoteRequest(@NotNull Long visitId, @NotNull Long doctorId, @NotBlank @Size(max=4000) String noteText) {}
    public record DoctorNoteResponse(Long id, Long visitId, Long doctorId, String doctorName, String noteText) {}
    public record VitalSignsRequest(@NotNull Long visitId, BigDecimal temperature, Integer systolicBloodPressure, Integer diastolicBloodPressure, Integer heartRate, Integer respiratoryRate, Integer oxygenSaturation, BigDecimal weight, BigDecimal height) {}
    public record VitalSignsResponse(Long id, Long visitId, Instant recordedAt, BigDecimal temperature, Integer systolicBloodPressure, Integer diastolicBloodPressure, Integer heartRate, Integer respiratoryRate, Integer oxygenSaturation, BigDecimal weight, BigDecimal height) {}
    public record AllergyRequest(@NotNull Long patientId, @NotBlank @Size(max=200) String allergen, @NotNull AllergySeverity severity, @Size(max=500) String reaction, @Size(max=1000) String notes) {}
    public record AllergyResponse(Long id, Long patientId, String allergen, AllergySeverity severity, String reaction, String notes) {}
    public record MedicalHistoryRequest(@NotNull Long patientId, @NotBlank @Size(max=80) String historyType, @NotBlank @Size(max=2000) String description, LocalDate recordedDate) {}
    public record MedicalHistoryResponse(Long id, Long patientId, String historyType, String description, LocalDate recordedDate) {}
    public record PrescriptionRequest(@NotNull Long visitId, @NotNull Long doctorId, @Size(max=1000) String notes, @Valid List<PrescriptionItemRequest> items) {}
    public record PrescriptionItemRequest(@NotBlank @Size(max=220) String medicationName, @NotBlank @Size(max=120) String dosage, @NotBlank @Size(max=120) String frequency, @Size(max=120) String duration, @Size(max=1000) String instructions) {}
    public record PrescriptionResponse(Long id, String prescriptionNumber, Long visitId, Long patientId, Long doctorId, String doctorName, Instant issuedAt, PrescriptionStatus status, String notes, List<PrescriptionItemResponse> items) {}
    public record PrescriptionItemResponse(Long id, String medicationName, String dosage, String frequency, String duration, String instructions) {}
    public record MedicalRecordResponse(Long id, String recordNumber, Long patientId, String patientName, Instant openedAt) {}
}

