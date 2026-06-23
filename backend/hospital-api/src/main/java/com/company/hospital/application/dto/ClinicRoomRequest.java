package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.ClinicRoomStatus;
import jakarta.validation.constraints.*;

public record ClinicRoomRequest(@NotNull Long clinicId, @NotBlank @Size(max=50) String roomCode, @NotBlank @Size(max=120) String roomName, @Size(max=200) String location, ClinicRoomStatus status) {}

