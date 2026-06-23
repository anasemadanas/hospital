package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.DoctorStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record DoctorResponse(
        Long id,
        String doctorNumber,
        Long staffId,
        String staffNumber,
        String fullName,
        String specialty,
        String medicalLicenseNumber,
        Long clinicDepartmentId,
        String clinicDepartmentName,
        BigDecimal consultationFee,
        DoctorStatus status,
        Instant createdAt,
        String createdBy,
        Instant updatedAt,
        String updatedBy
) {
}

