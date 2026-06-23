package com.company.hospital.telemedicine.model;

import java.time.Instant;

public record TeleSession(String id, String patientId, String providerId, Instant startedAt, Instant endedAt, String status) {}
