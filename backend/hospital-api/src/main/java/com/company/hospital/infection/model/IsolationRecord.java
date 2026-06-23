package com.company.hospital.infection.model;

import java.time.Instant;

public record IsolationRecord(
        String id,
        String caseId,
        Instant startAt,
        Instant endAt,
        String location,
        String reason
) {
}
