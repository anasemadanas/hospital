package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.ClinicRoomStatus;

public record ClinicRoomResponse(Long id, Long clinicId, String clinicName, String roomCode, String roomName, String location, ClinicRoomStatus status) {}

