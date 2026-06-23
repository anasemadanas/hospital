package com.company.hospital.device.model;

import java.time.Instant;

public record Alert(String id, String deviceId, String patientId, String severity, String message, Instant raisedAt, boolean acknowledged) {
}
