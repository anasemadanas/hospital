package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.Gender;
import com.company.hospital.domain.enums.PatientStatus;

import java.time.Instant;
import java.time.LocalDate;

public record PatientSummaryResponse(
        Long id,
        String patientNumber,
        String nationalIdPassportNumber,
        String fullName,
        Gender gender,
        LocalDate dateOfBirth,
        String phoneNumber,
        PatientStatus status,
        Instant registrationDate
) {
}

