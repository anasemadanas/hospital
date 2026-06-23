package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.AppointmentStatus;
import com.company.hospital.domain.enums.AppointmentType;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "APPOINTMENT")
public class Appointment extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "appointment_seq")
    @SequenceGenerator(name = "appointment_seq", sequenceName = "APPOINTMENT_SEQ", allocationSize = 50)
    @Column(name = "APPOINTMENT_ID")
    private Long id;

    @Column(name = "APPOINTMENT_NUMBER", nullable = false, unique = true, length = 40)
    private String appointmentNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PATIENT_ID", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "DOCTOR_ID", nullable = false)
    private Doctor doctor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CLINIC_ID", nullable = false)
    private Clinic clinic;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CLINIC_ROOM_ID", nullable = false)
    private ClinicRoom clinicRoom;

    @Column(name = "APPOINTMENT_DATE", nullable = false)
    private LocalDate appointmentDate;

    @Column(name = "START_TIME", nullable = false)
    private LocalTime startTime;

    @Column(name = "END_TIME", nullable = false)
    private LocalTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "APPOINTMENT_TYPE", nullable = false, length = 40)
    private AppointmentType appointmentType;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private AppointmentStatus status;

    @Column(name = "REASON", length = 500)
    private String reason;

    @Column(name = "NOTES", length = 1000)
    private String notes;

    protected Appointment() {}

    public Appointment(String appointmentNumber, Patient patient, Doctor doctor, Clinic clinic, ClinicRoom clinicRoom, LocalDate appointmentDate, LocalTime startTime, LocalTime endTime, AppointmentType appointmentType, AppointmentStatus status, String reason, String notes) {
        this.appointmentNumber = appointmentNumber; this.patient = patient; this.doctor = doctor; this.clinic = clinic; this.clinicRoom = clinicRoom;
        this.appointmentDate = appointmentDate; this.startTime = startTime; this.endTime = endTime; this.appointmentType = appointmentType; this.status = status; this.reason = reason; this.notes = notes;
    }

    public void update(Patient patient, Doctor doctor, Clinic clinic, ClinicRoom clinicRoom, LocalDate appointmentDate, LocalTime startTime, LocalTime endTime, AppointmentType appointmentType, String reason, String notes) {
        this.patient = patient; this.doctor = doctor; this.clinic = clinic; this.clinicRoom = clinicRoom;
        this.appointmentDate = appointmentDate; this.startTime = startTime; this.endTime = endTime; this.appointmentType = appointmentType; this.reason = reason; this.notes = notes;
    }

    public void changeStatus(AppointmentStatus status) { this.status = status; }
    public Long getId() { return id; }
    public String getAppointmentNumber() { return appointmentNumber; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public Clinic getClinic() { return clinic; }
    public ClinicRoom getClinicRoom() { return clinicRoom; }
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public AppointmentType getAppointmentType() { return appointmentType; }
    public AppointmentStatus getStatus() { return status; }
    public String getReason() { return reason; }
    public String getNotes() { return notes; }
}

