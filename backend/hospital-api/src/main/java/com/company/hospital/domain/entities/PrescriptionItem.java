package com.company.hospital.domain.entities;

import jakarta.persistence.*;

@Entity @Table(name="PRESCRIPTION_ITEM")
public class PrescriptionItem extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="prescription_item_seq") @SequenceGenerator(name="prescription_item_seq", sequenceName="PRESCRIPTION_ITEM_SEQ", allocationSize=50) @Column(name="PRESCRIPTION_ITEM_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="PRESCRIPTION_ID", nullable=false) private Prescription prescription;
    @Column(name="MEDICATION_NAME", nullable=false, length=220) private String medicationName;
    @Column(name="DOSAGE", nullable=false, length=120) private String dosage;
    @Column(name="FREQUENCY", nullable=false, length=120) private String frequency;
    @Column(name="DURATION", length=120) private String duration;
    @Column(name="INSTRUCTIONS", length=1000) private String instructions;
    protected PrescriptionItem(){} public PrescriptionItem(String medicationName, String dosage, String frequency, String duration, String instructions){this.medicationName=medicationName;this.dosage=dosage;this.frequency=frequency;this.duration=duration;this.instructions=instructions;}
    void assignPrescription(Prescription prescription){this.prescription=prescription;}
    public Long getId(){return id;} public String getMedicationName(){return medicationName;} public String getDosage(){return dosage;} public String getFrequency(){return frequency;} public String getDuration(){return duration;} public String getInstructions(){return instructions;}
}

