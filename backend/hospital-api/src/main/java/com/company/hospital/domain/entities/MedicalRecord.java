package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "MEDICAL_RECORD")
public class MedicalRecord extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "medical_record_seq")
    @SequenceGenerator(name = "medical_record_seq", sequenceName = "MEDICAL_RECORD_SEQ", allocationSize = 50)
    @Column(name = "MEDICAL_RECORD_ID") private Long id;
    @OneToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "PATIENT_ID", nullable = false, unique = true) private Patient patient;
    @Column(name = "RECORD_NUMBER", nullable = false, unique = true, length = 40) private String recordNumber;
    @Column(name = "OPENED_AT", nullable = false) private Instant openedAt;
    protected MedicalRecord() {}
    public MedicalRecord(Patient patient, String recordNumber) { this.patient = patient; this.recordNumber = recordNumber; this.openedAt = Instant.now(); }
    public Long getId(){return id;} public Patient getPatient(){return patient;} public String getRecordNumber(){return recordNumber;} public Instant getOpenedAt(){return openedAt;}
}

