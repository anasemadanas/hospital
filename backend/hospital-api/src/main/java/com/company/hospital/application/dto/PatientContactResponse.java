package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.ContactType;

public record PatientContactResponse(
        Long id,
        ContactType contactType,
        String phoneNumber,
        String email,
        String address,
        boolean primaryContact
) {
}

