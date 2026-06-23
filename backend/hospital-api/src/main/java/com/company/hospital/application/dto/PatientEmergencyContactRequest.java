package com.company.hospital.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PatientEmergencyContactRequest(
        @NotBlank
        @Size(max = 200)
        String fullName,

        @NotBlank
        @Size(max = 80)
        String relationship,

        @NotBlank
        @Size(max = 40)
        String phoneNumber,

        @Size(max = 500)
        String address
) {
}

