package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="PATIENT_MEDICAL_HISTORY")
public class PatientMedicalHistory extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="patient_medical_history_seq") @SequenceGenerator(name="patient_medical_history_seq", sequenceName="PATIENT_MEDICAL_HISTORY_SEQ", allocationSize=50) @Column(name="MEDICAL_HISTORY_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="PATIENT_ID", nullable=false) private Patient patient;
    @Column(name="HISTORY_TYPE", nullable=false, length=80) private String historyType;
    @Column(name="DESCRIPTION", nullable=false, length=2000) private String description;
    @Column(name="RECORDED_DATE") private LocalDate recordedDate;
    protected PatientMedicalHistory(){} public PatientMedicalHistory(Patient patient, String historyType, String description, LocalDate recordedDate){this.patient=patient;this.historyType=historyType;this.description=description;this.recordedDate=recordedDate;}
    public Long getId(){return id;} public Patient getPatient(){return patient;} public String getHistoryType(){return historyType;} public String getDescription(){return description;} public LocalDate getRecordedDate(){return recordedDate;}
}

