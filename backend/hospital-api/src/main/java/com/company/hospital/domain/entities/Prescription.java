package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.PrescriptionStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;

@Entity @Table(name="PRESCRIPTION")
public class Prescription extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="prescription_seq") @SequenceGenerator(name="prescription_seq", sequenceName="PRESCRIPTION_SEQ", allocationSize=50) @Column(name="PRESCRIPTION_ID") private Long id;
    @Column(name="PRESCRIPTION_NUMBER", nullable=false, unique=true, length=40) private String prescriptionNumber;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="VISIT_ID", nullable=false) private Visit visit;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="PATIENT_ID", nullable=false) private Patient patient;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="DOCTOR_ID", nullable=false) private Doctor doctor;
    @Column(name="ISSUED_AT", nullable=false) private Instant issuedAt;
    @Enumerated(EnumType.STRING) @Column(name="STATUS", nullable=false, length=30) private PrescriptionStatus status;
    @Column(name="NOTES", length=1000) private String notes;
    @OneToMany(mappedBy="prescription", cascade=CascadeType.ALL, orphanRemoval=true, fetch=FetchType.LAZY) private List<PrescriptionItem> items = new ArrayList<>();
    protected Prescription(){} public Prescription(String prescriptionNumber, Visit visit, Patient patient, Doctor doctor, String notes){this.prescriptionNumber=prescriptionNumber;this.visit=visit;this.patient=patient;this.doctor=doctor;this.issuedAt=Instant.now();this.status=PrescriptionStatus.ISSUED;this.notes=notes;}
    public void addItem(PrescriptionItem item){item.assignPrescription(this);items.add(item);}
    public Long getId(){return id;} public String getPrescriptionNumber(){return prescriptionNumber;} public Visit getVisit(){return visit;} public Patient getPatient(){return patient;} public Doctor getDoctor(){return doctor;} public Instant getIssuedAt(){return issuedAt;} public PrescriptionStatus getStatus(){return status;} public String getNotes(){return notes;} public List<PrescriptionItem> getItems(){return items;}
}

