package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.MedicalIdentifierType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PatientMedicalIdentifierRequest(
        @NotNull
        MedicalIdentifierType identifierType,

        @NotBlank
        @Size(max = 120)
        String identifierValue,

        @Size(max = 160)
        String issuingAuthority,

        LocalDate expiryDate,

        boolean primaryIdentifier
) {
}

