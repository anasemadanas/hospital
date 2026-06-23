package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.ScheduleStatus;
import jakarta.persistence.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "DOCTOR_SCHEDULE")
public class DoctorSchedule extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "doctor_schedule_seq")
    @SequenceGenerator(name = "doctor_schedule_seq", sequenceName = "DOCTOR_SCHEDULE_SEQ", allocationSize = 50)
    @Column(name = "DOCTOR_SCHEDULE_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "DOCTOR_ID", nullable = false)
    private Doctor doctor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CLINIC_ID", nullable = false)
    private Clinic clinic;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CLINIC_ROOM_ID", nullable = false)
    private ClinicRoom clinicRoom;

    @Enumerated(EnumType.STRING)
    @Column(name = "DAY_OF_WEEK", nullable = false, length = 20)
    private DayOfWeek dayOfWeek;

    @Column(name = "START_TIME", nullable = false)
    private LocalTime startTime;

    @Column(name = "END_TIME", nullable = false)
    private LocalTime endTime;

    @Column(name = "EFFECTIVE_FROM", nullable = false)
    private LocalDate effectiveFrom;

    @Column(name = "EFFECTIVE_TO")
    private LocalDate effectiveTo;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private ScheduleStatus status;

    protected DoctorSchedule() {}

    public DoctorSchedule(Doctor doctor, Clinic clinic, ClinicRoom clinicRoom, DayOfWeek dayOfWeek, LocalTime startTime, LocalTime endTime, LocalDate effectiveFrom, LocalDate effectiveTo, ScheduleStatus status) {
        this.doctor = doctor; this.clinic = clinic; this.clinicRoom = clinicRoom; this.dayOfWeek = dayOfWeek;
        this.startTime = startTime; this.endTime = endTime; this.effectiveFrom = effectiveFrom; this.effectiveTo = effectiveTo; this.status = status;
    }

    public void update(Doctor doctor, Clinic clinic, ClinicRoom clinicRoom, DayOfWeek dayOfWeek, LocalTime startTime, LocalTime endTime, LocalDate effectiveFrom, LocalDate effectiveTo, ScheduleStatus status) {
        this.doctor = doctor; this.clinic = clinic; this.clinicRoom = clinicRoom; this.dayOfWeek = dayOfWeek;
        this.startTime = startTime; this.endTime = endTime; this.effectiveFrom = effectiveFrom; this.effectiveTo = effectiveTo; this.status = status;
    }

    public Long getId() { return id; }
    public Doctor getDoctor() { return doctor; }
    public Clinic getClinic() { return clinic; }
    public ClinicRoom getClinicRoom() { return clinicRoom; }
    public DayOfWeek getDayOfWeek() { return dayOfWeek; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public LocalDate getEffectiveFrom() { return effectiveFrom; }
    public LocalDate getEffectiveTo() { return effectiveTo; }
    public ScheduleStatus getStatus() { return status; }
}

