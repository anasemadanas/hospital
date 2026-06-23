package com.company.hospital.application.dto;

public record PatientEmergencyContactResponse(
        Long id,
        String fullName,
        String relationship,
        String phoneNumber,
        String address
) {
}

