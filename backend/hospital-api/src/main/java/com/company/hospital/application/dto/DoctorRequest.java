package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.DoctorStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record DoctorRequest(
        @NotNull
        Long staffId,

        @NotBlank
        @Size(max = 160)
        String specialty,

        @NotBlank
        @Size(max = 120)
        String medicalLicenseNumber,

        @NotNull
        Long clinicDepartmentId,

        @DecimalMin("0.00")
        BigDecimal consultationFee,

        DoctorStatus status
) {
}

