package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.DocumentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PatientDocumentRequest(
        @NotNull
        DocumentType documentType,

        @NotBlank
        @Size(max = 220)
        String documentName,

        @NotBlank
        @Size(max = 500)
        String documentReference,

        @Size(max = 120)
        String contentType
) {
}

