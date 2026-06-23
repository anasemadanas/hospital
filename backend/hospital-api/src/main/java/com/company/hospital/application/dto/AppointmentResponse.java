package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.*;
import java.time.*;

public record AppointmentResponse(Long id, String appointmentNumber, Long patientId, String patientName, Long doctorId, String doctorName, Long clinicId, String clinicName, Long clinicRoomId, String roomName, LocalDate appointmentDate, LocalTime startTime, LocalTime endTime, AppointmentType appointmentType, AppointmentStatus status, String reason, String notes) {}

