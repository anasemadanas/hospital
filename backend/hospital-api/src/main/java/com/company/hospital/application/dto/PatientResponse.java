package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.BloodType;
import com.company.hospital.domain.enums.Gender;
import com.company.hospital.domain.enums.MaritalStatus;
import com.company.hospital.domain.enums.PatientStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public record PatientResponse(
        Long id,
        String patientNumber,
        String nationalIdPassportNumber,
        String fullName,
        Gender gender,
        LocalDate dateOfBirth,
        String nationality,
        BloodType bloodType,
        MaritalStatus maritalStatus,
        Instant registrationDate,
        PatientStatus status,
        List<PatientContactResponse> contacts,
        List<PatientEmergencyContactResponse> emergencyContacts,
        List<PatientInsuranceResponse> insurances,
        List<PatientDocumentResponse> documents,
        List<PatientMedicalIdentifierResponse> medicalIdentifiers,
        Instant createdAt,
        String createdBy,
        Instant updatedAt,
        String updatedBy
) {
}

