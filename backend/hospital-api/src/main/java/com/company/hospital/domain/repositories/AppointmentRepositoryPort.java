package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.Appointment;
import com.company.hospital.domain.enums.AppointmentStatus;
import org.springframework.data.domain.*;
import java.time.*;
import java.util.Optional;

public interface AppointmentRepositoryPort { Appointment save(Appointment appointment); Optional<Appointment> findActiveById(Long id); Page<Appointment> search(Long doctorId, Long patientId, Long clinicId, LocalDate date, AppointmentStatus status, Pageable pageable); boolean hasDoctorConflict(Long doctorId, LocalDate date, LocalTime start, LocalTime end, Long excludedId); boolean hasRoomConflict(Long roomId, LocalDate date, LocalTime start, LocalTime end, Long excludedId); Long nextAppointmentNumberSequenceValue(); }

