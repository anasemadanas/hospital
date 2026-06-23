package com.company.hospital.device.model;

import java.time.Instant;

public record VitalSign(String id, String deviceId, String patientId, String type, double value, String unit, Instant measuredAt) {
}
