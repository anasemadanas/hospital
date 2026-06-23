package com.company.hospital.infection.model;

import java.time.Instant;

public record InfectionCase(
        String id,
        String patientId,
        Instant detectedAt,
        String status,
        String infectionType,
        String notes
) {
}
