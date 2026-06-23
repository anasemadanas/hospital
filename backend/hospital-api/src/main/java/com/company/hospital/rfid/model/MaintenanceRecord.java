package com.company.hospital.rfid.model;

import java.time.Instant;

public record MaintenanceRecord(String id, String assetId, String scheduledAt, String performedAt, String notes, String status) {
}
