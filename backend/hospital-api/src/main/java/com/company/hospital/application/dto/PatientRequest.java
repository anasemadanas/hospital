package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.BloodType;
import com.company.hospital.domain.enums.Gender;
import com.company.hospital.domain.enums.MaritalStatus;
import com.company.hospital.domain.enums.PatientStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record PatientRequest(
        @NotBlank
        @Size(max = 80)
        String nationalIdPassportNumber,

        @NotBlank
        @Size(max = 250)
        String fullName,

        @NotNull
        Gender gender,

        @NotNull
        @Past
        LocalDate dateOfBirth,

        @NotBlank
        @Size(max = 40)
        String phoneNumber,

        @Email
        @Size(max = 160)
        String email,

        @Size(max = 500)
        String address,

        @Size(max = 100)
        String nationality,

        BloodType bloodType,

        MaritalStatus maritalStatus,

        PatientStatus status,

        @Valid
        List<PatientContactRequest> contacts,

        @Valid
        List<PatientEmergencyContactRequest> emergencyContacts,

        @Valid
        List<PatientInsuranceRequest> insurances,

        @Valid
        List<PatientDocumentRequest> documents,

        @Valid
        List<PatientMedicalIdentifierRequest> medicalIdentifiers
) {
}

