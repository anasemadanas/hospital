package com.company.hospital.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PatientInsuranceRequest(
        @NotBlank
        @Size(max = 180)
        String insuranceProvider,

        @NotBlank
        @Size(max = 120)
        String policyNumber,

        @Size(max = 120)
        String memberNumber,

        LocalDate validFrom,

        LocalDate validTo,

        boolean primaryInsurance
) {
}

