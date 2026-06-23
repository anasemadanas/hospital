package com.company.hospital.infection.model;

import java.time.Instant;

public record ContactTrace(
        String id,
        String caseId,
        String contactPatientId,
        Instant contactAt,
        String riskLevel
) {
}
