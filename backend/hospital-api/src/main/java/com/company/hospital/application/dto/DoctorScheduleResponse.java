package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.ScheduleStatus;
import java.time.*;

public record DoctorScheduleResponse(Long id, Long doctorId, String doctorName, Long clinicId, String clinicName, Long clinicRoomId, String roomName, DayOfWeek dayOfWeek, LocalTime startTime, LocalTime endTime, LocalDate effectiveFrom, LocalDate effectiveTo, ScheduleStatus status) {}

