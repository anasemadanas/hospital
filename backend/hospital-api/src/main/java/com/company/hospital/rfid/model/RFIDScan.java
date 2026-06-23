package com.company.hospital.rfid.model;

import java.time.Instant;

public record RFIDScan(String id, String tagUid, String readerId, Instant scannedAt, String location) {
}
