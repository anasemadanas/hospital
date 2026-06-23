package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.ScheduleStatus;
import jakarta.validation.constraints.*;
import java.time.*;

public record DoctorScheduleRequest(@NotNull Long doctorId, @NotNull Long clinicId, @NotNull Long clinicRoomId, @NotNull DayOfWeek dayOfWeek, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull LocalDate effectiveFrom, LocalDate effectiveTo, ScheduleStatus status) {}

