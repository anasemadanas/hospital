package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.ContactType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PatientContactRequest(
        @NotNull
        ContactType contactType,

        @NotBlank
        @Size(max = 40)
        String phoneNumber,

        @Email
        @Size(max = 160)
        String email,

        @Size(max = 500)
        String address,

        boolean primaryContact
) {
}

