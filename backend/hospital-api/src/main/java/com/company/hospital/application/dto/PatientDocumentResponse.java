package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.DocumentType;

public record PatientDocumentResponse(
        Long id,
        DocumentType documentType,
        String documentName,
        String documentReference,
        String contentType
) {
}

