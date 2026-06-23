package com.company.hospital.rfid.model;

public record Asset(String id, String name, String assetTag, String currentLocation, String status) {
}
