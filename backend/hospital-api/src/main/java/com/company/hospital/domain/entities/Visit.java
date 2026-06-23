package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.*;
import jakarta.persistence.*;
import java.time.*;

@Entity
@Table(name = "VISIT")
public class Visit extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "visit_seq")
    @SequenceGenerator(name = "visit_seq", sequenceName = "VISIT_SEQ", allocationSize = 50)
    @Column(name = "VISIT_ID") private Long id;
    @Column(name = "VISIT_NUMBER", nullable = false, unique = true, length = 40) private String visitNumber;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "MEDICAL_RECORD_ID", nullable = false) private MedicalRecord medicalRecord;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "PATIENT_ID", nullable = false) private Patient patient;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "DOCTOR_ID", nullable = false) private Doctor doctor;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "DEPARTMENT_ID", nullable = false) private Department department;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "APPOINTMENT_ID") private Appointment appointment;
    @Column(name = "VISIT_DATE", nullable = false) private LocalDate visitDate;
    @Column(name = "STARTED_AT", nullable = false) private Instant startedAt;
    @Column(name = "ENDED_AT") private Instant endedAt;
    @Enumerated(EnumType.STRING) @Column(name = "VISIT_TYPE", nullable = false, length = 30) private VisitType visitType;
    @Enumerated(EnumType.STRING) @Column(name = "STATUS", nullable = false, length = 30) private VisitStatus status;
    @Column(name = "CHIEF_COMPLAINT", length = 1000) private String chiefComplaint;
    protected Visit() {}
    public Visit(String visitNumber, MedicalRecord medicalRecord, Patient patient, Doctor doctor, Department department, Appointment appointment, LocalDate visitDate, VisitType visitType, String chiefComplaint) {
        this.visitNumber=visitNumber; this.medicalRecord=medicalRecord; this.patient=patient; this.doctor=doctor; this.department=department; this.appointment=appointment; this.visitDate=visitDate; this.startedAt=Instant.now(); this.visitType=visitType; this.status=VisitStatus.OPEN; this.chiefComplaint=chiefComplaint;
    }
    public void updateStatus(VisitStatus status){this.status=status; if(status==VisitStatus.COMPLETED) this.endedAt=Instant.now();}
    public Long getId(){return id;} public String getVisitNumber(){return visitNumber;} public MedicalRecord getMedicalRecord(){return medicalRecord;} public Patient getPatient(){return patient;} public Doctor getDoctor(){return doctor;} public Department getDepartment(){return department;} public Appointment getAppointment(){return appointment;} public LocalDate getVisitDate(){return visitDate;} public Instant getStartedAt(){return startedAt;} public Instant getEndedAt(){return endedAt;} public VisitType getVisitType(){return visitType;} public VisitStatus getStatus(){return status;} public String getChiefComplaint(){return chiefComplaint;}
}

