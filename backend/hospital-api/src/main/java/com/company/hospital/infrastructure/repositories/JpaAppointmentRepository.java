package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.Appointment;
import com.company.hospital.domain.enums.AppointmentStatus;
import com.company.hospital.domain.repositories.AppointmentRepositoryPort;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.*;
import java.util.Optional;

@Repository
public interface JpaAppointmentRepository extends JpaRepository<Appointment, Long>, AppointmentRepositoryPort {
    @Query("select a from Appointment a where a.id=:id and a.deleted=false")
    Optional<Appointment> findActiveById(@Param("id") Long id);
    @Query("select a from Appointment a where a.deleted=false and (:doctorId is null or a.doctor.id=:doctorId) and (:patientId is null or a.patient.id=:patientId) and (:clinicId is null or a.clinic.id=:clinicId) and (:date is null or a.appointmentDate=:date) and (:status is null or a.status=:status)")
    Page<Appointment> search(@Param("doctorId") Long doctorId, @Param("patientId") Long patientId, @Param("clinicId") Long clinicId, @Param("date") LocalDate date, @Param("status") AppointmentStatus status, Pageable pageable);
    @Query("select count(a)>0 from Appointment a where a.deleted=false and a.status not in ('CANCELLED','COMPLETED') and a.doctor.id=:doctorId and a.appointmentDate=:date and a.startTime < :end and a.endTime > :start and (:excludedId is null or a.id<>:excludedId)")
    boolean hasDoctorConflict(@Param("doctorId") Long doctorId, @Param("date") LocalDate date, @Param("start") LocalTime start, @Param("end") LocalTime end, @Param("excludedId") Long excludedId);
    @Query("select count(a)>0 from Appointment a where a.deleted=false and a.status not in ('CANCELLED','COMPLETED') and a.clinicRoom.id=:roomId and a.appointmentDate=:date and a.startTime < :end and a.endTime > :start and (:excludedId is null or a.id<>:excludedId)")
    boolean hasRoomConflict(@Param("roomId") Long roomId, @Param("date") LocalDate date, @Param("start") LocalTime start, @Param("end") LocalTime end, @Param("excludedId") Long excludedId);
    @Query(value = "SELECT APPOINTMENT_NUMBER_SEQ.NEXTVAL FROM DUAL", nativeQuery = true)
    Long nextAppointmentNumberSequenceValue();
}

