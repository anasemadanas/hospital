package com.company.hospital.device.model;

import java.time.Instant;

public record DeviceEvent(String id, String deviceId, String type, String payload, Instant occurredAt) {
}
