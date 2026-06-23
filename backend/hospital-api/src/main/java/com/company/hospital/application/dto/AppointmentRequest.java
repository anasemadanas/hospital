package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.AppointmentType;
import jakarta.validation.constraints.*;
import java.time.*;

public record AppointmentRequest(@NotNull Long patientId, @NotNull Long doctorId, @NotNull Long clinicId, @NotNull Long clinicRoomId, @NotNull @FutureOrPresent LocalDate appointmentDate, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull AppointmentType appointmentType, @Size(max=500) String reason, @Size(max=1000) String notes) {}

