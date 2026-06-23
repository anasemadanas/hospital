package com.company.hospital.rfid.model;

import java.time.Instant;

public record AssetAssignment(String id, String assetId, String assignedToPatientId, Instant assignedAt, Instant releasedAt) {
}
