package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.*;
import com.company.hospital.domain.entities.*;
import com.company.hospital.domain.enums.*;
import com.company.hospital.domain.exceptions.*;
import com.company.hospital.domain.repositories.*;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;

@Service
public class DefaultAppointmentService implements AppointmentService {
    private final AppointmentRepositoryPort appointments; private final AppointmentStatusHistoryRepositoryPort history; private final AppointmentReminderRepositoryPort reminders; private final PatientRepositoryPort patients; private final DoctorRepositoryPort doctors; private final ClinicRepositoryPort clinics; private final ClinicRoomRepositoryPort rooms; private final AppointmentNumberGenerator numbers; private final CurrentUserService current; private final AuditEventPublisher audit;
    public DefaultAppointmentService(AppointmentRepositoryPort appointments, AppointmentStatusHistoryRepositoryPort history, AppointmentReminderRepositoryPort reminders, PatientRepositoryPort patients, DoctorRepositoryPort doctors, ClinicRepositoryPort clinics, ClinicRoomRepositoryPort rooms, AppointmentNumberGenerator numbers, CurrentUserService current, AuditEventPublisher audit){this.appointments=appointments;this.history=history;this.reminders=reminders;this.patients=patients;this.doctors=doctors;this.clinics=clinics;this.rooms=rooms;this.numbers=numbers;this.current=current;this.audit=audit;}
    @Transactional public AppointmentResponse create(AppointmentRequest r){ validate(r,null); Appointment a=appointments.save(new Appointment(numbers.nextAppointmentNumber(),patient(r.patientId()),doctor(r.doctorId()),clinic(r.clinicId()),room(r.clinicRoomId()),r.appointmentDate(),r.startTime(),r.endTime(),r.appointmentType(),AppointmentStatus.SCHEDULED,r.reason(),r.notes())); history.save(new AppointmentStatusHistory(a,null,AppointmentStatus.SCHEDULED,"Created")); createReminder(a); audit.publish("APPOINTMENT","CREATE_APPOINTMENT","Appointment",String.valueOf(a.getId())); return map(a);}
    @Transactional public AppointmentResponse update(Long id, AppointmentRequest r){ Appointment a=load(id); validate(r,id); a.update(patient(r.patientId()),doctor(r.doctorId()),clinic(r.clinicId()),room(r.clinicRoomId()),r.appointmentDate(),r.startTime(),r.endTime(),r.appointmentType(),r.reason(),r.notes()); createReminder(a); audit.publish("APPOINTMENT","UPDATE_APPOINTMENT","Appointment",String.valueOf(id)); return map(appointments.save(a));}
    @Transactional(readOnly=true) public AppointmentResponse get(Long id){ return map(load(id));}
    @Transactional(readOnly=true) public PageResponse<AppointmentResponse> search(Long doctorId, Long patientId, Long clinicId, LocalDate date, AppointmentStatus status, Pageable p){ Page<Appointment> page=appointments.search(doctorId,patientId,clinicId,date,status,p); return new PageResponse<>(page.getContent().stream().map(this::map).toList(),page.getNumber(),page.getSize(),page.getTotalElements(),page.getTotalPages());}
    @Transactional public AppointmentResponse cancel(Long id, String reason){ return transition(id,AppointmentStatus.CANCELLED,reason==null?"Cancelled":reason);}
    @Transactional public AppointmentResponse confirm(Long id){ return transition(id,AppointmentStatus.CONFIRMED,"Confirmed");}
    @Transactional public AppointmentResponse complete(Long id){ return transition(id,AppointmentStatus.COMPLETED,"Completed");}
    @Transactional public void delete(Long id){ Appointment a=load(id); a.markDeleted(current.getCurrentUsername()); appointments.save(a);}
    private AppointmentResponse transition(Long id, AppointmentStatus to, String reason){ Appointment a=load(id); AppointmentStatus from=a.getStatus(); a.changeStatus(to); history.save(new AppointmentStatusHistory(a,from,to,reason)); audit.publish("APPOINTMENT","STATUS_"+to,"Appointment",String.valueOf(id)); return map(appointments.save(a));}
    private void validate(AppointmentRequest r, Long excluded){ if(!r.endTime().isAfter(r.startTime())) throw new BusinessException("INVALID_TIME_RANGE","End time must be after start time."); if(appointments.hasDoctorConflict(r.doctorId(),r.appointmentDate(),r.startTime(),r.endTime(),excluded)) throw new BusinessException("DOCTOR_DOUBLE_BOOKED","Doctor is already booked for this time."); if(appointments.hasRoomConflict(r.clinicRoomId(),r.appointmentDate(),r.startTime(),r.endTime(),excluded)) throw new BusinessException("CLINIC_ROOM_DOUBLE_BOOKED","Clinic room is already booked for this time.");}
    private void createReminder(Appointment a){ String phone=a.getPatient().getContacts().isEmpty()?null:a.getPatient().getContacts().get(0).getPhoneNumber(); if(phone!=null) reminders.save(new AppointmentReminder(a,phone,"Appointment "+a.getAppointmentNumber()+" is scheduled on "+a.getAppointmentDate()+" at "+a.getStartTime(),a.getAppointmentDate().atTime(a.getStartTime()).minusHours(24).atZone(ZoneId.systemDefault()).toInstant()));}
    private Appointment load(Long id){return appointments.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Appointment was not found."));}
    private Patient patient(Long id){return patients.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Patient was not found."));}
    private Doctor doctor(Long id){return doctors.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Doctor was not found."));}
    private Clinic clinic(Long id){return clinics.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Clinic was not found."));}
    private ClinicRoom room(Long id){return rooms.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Clinic room was not found."));}
    private AppointmentResponse map(Appointment a){return new AppointmentResponse(a.getId(),a.getAppointmentNumber(),a.getPatient().getId(),a.getPatient().getFullName(),a.getDoctor().getId(),a.getDoctor().getStaff().getFullName(),a.getClinic().getId(),a.getClinic().getClinicName(),a.getClinicRoom().getId(),a.getClinicRoom().getRoomName(),a.getAppointmentDate(),a.getStartTime(),a.getEndTime(),a.getAppointmentType(),a.getStatus(),a.getReason(),a.getNotes());}
}

