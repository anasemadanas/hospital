package com.company.hospital.rfid.model;

public record RFIDTag(String id, String tagUid, String assetId, String issuedToPatientId) {
}
