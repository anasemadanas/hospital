package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.*;
import com.company.hospital.domain.entities.*;
import com.company.hospital.domain.enums.ScheduleStatus;
import com.company.hospital.domain.exceptions.*;
import com.company.hospital.domain.repositories.*;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DefaultDoctorScheduleService implements DoctorScheduleService {
    private final DoctorScheduleRepositoryPort schedules; private final DoctorRepositoryPort doctors; private final ClinicRepositoryPort clinics; private final ClinicRoomRepositoryPort rooms; private final CurrentUserService current; private final AuditEventPublisher audit;
    public DefaultDoctorScheduleService(DoctorScheduleRepositoryPort schedules, DoctorRepositoryPort doctors, ClinicRepositoryPort clinics, ClinicRoomRepositoryPort rooms, CurrentUserService current, AuditEventPublisher audit){this.schedules=schedules;this.doctors=doctors;this.clinics=clinics;this.rooms=rooms;this.current=current;this.audit=audit;}
    @Transactional public DoctorScheduleResponse create(DoctorScheduleRequest r){ validateTimes(r.startTime(),r.endTime()); DoctorSchedule s=schedules.save(new DoctorSchedule(doctor(r.doctorId()),clinic(r.clinicId()),room(r.clinicRoomId()),r.dayOfWeek(),r.startTime(),r.endTime(),r.effectiveFrom(),r.effectiveTo(),r.status()==null?ScheduleStatus.ACTIVE:r.status())); audit.publish("DOCTOR_SCHEDULE","CREATE_SCHEDULE","DoctorSchedule",String.valueOf(s.getId())); return map(s);}
    @Transactional public DoctorScheduleResponse update(Long id, DoctorScheduleRequest r){ validateTimes(r.startTime(),r.endTime()); DoctorSchedule s=load(id); s.update(doctor(r.doctorId()),clinic(r.clinicId()),room(r.clinicRoomId()),r.dayOfWeek(),r.startTime(),r.endTime(),r.effectiveFrom(),r.effectiveTo(),r.status()==null?s.getStatus():r.status()); audit.publish("DOCTOR_SCHEDULE","UPDATE_SCHEDULE","DoctorSchedule",String.valueOf(id)); return map(schedules.save(s));}
    @Transactional(readOnly=true) public DoctorScheduleResponse get(Long id){return map(load(id));}
    @Transactional(readOnly=true) public PageResponse<DoctorScheduleResponse> search(Long doctorId, Long clinicId, Pageable p){Page<DoctorSchedule> page=schedules.search(doctorId,clinicId,p); return new PageResponse<>(page.getContent().stream().map(this::map).toList(),page.getNumber(),page.getSize(),page.getTotalElements(),page.getTotalPages());}
    @Transactional public void delete(Long id){DoctorSchedule s=load(id); s.markDeleted(current.getCurrentUsername()); schedules.save(s);}
    private void validateTimes(java.time.LocalTime s, java.time.LocalTime e){ if(!e.isAfter(s)) throw new BusinessException("INVALID_TIME_RANGE","End time must be after start time.");}
    private DoctorSchedule load(Long id){return schedules.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Doctor schedule was not found."));}
    private Doctor doctor(Long id){return doctors.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Doctor was not found."));}
    private Clinic clinic(Long id){return clinics.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Clinic was not found."));}
    private ClinicRoom room(Long id){return rooms.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Clinic room was not found."));}
    private DoctorScheduleResponse map(DoctorSchedule s){return new DoctorScheduleResponse(s.getId(),s.getDoctor().getId(),s.getDoctor().getStaff().getFullName(),s.getClinic().getId(),s.getClinic().getClinicName(),s.getClinicRoom().getId(),s.getClinicRoom().getRoomName(),s.getDayOfWeek(),s.getStartTime(),s.getEndTime(),s.getEffectiveFrom(),s.getEffectiveTo(),s.getStatus());}
}

