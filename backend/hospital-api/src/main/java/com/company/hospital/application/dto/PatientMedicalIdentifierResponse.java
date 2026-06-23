package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.MedicalIdentifierType;

import java.time.LocalDate;

public record PatientMedicalIdentifierResponse(
        Long id,
        MedicalIdentifierType identifierType,
        String identifierValue,
        String issuingAuthority,
        LocalDate expiryDate,
        boolean primaryIdentifier
) {
}

