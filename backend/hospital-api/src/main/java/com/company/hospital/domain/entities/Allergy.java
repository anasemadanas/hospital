package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.AllergySeverity;
import jakarta.persistence.*;

@Entity @Table(name="ALLERGY")
public class Allergy extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="allergy_seq") @SequenceGenerator(name="allergy_seq", sequenceName="ALLERGY_SEQ", allocationSize=50) @Column(name="ALLERGY_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="PATIENT_ID", nullable=false) private Patient patient;
    @Column(name="ALLERGEN", nullable=false, length=200) private String allergen;
    @Enumerated(EnumType.STRING) @Column(name="SEVERITY", nullable=false, length=30) private AllergySeverity severity;
    @Column(name="REACTION", length=500) private String reaction;
    @Column(name="NOTES", length=1000) private String notes;
    protected Allergy(){} public Allergy(Patient patient, String allergen, AllergySeverity severity, String reaction, String notes){this.patient=patient;this.allergen=allergen;this.severity=severity;this.reaction=reaction;this.notes=notes;}
    public Long getId(){return id;} public Patient getPatient(){return patient;} public String getAllergen(){return allergen;} public AllergySeverity getSeverity(){return severity;} public String getReaction(){return reaction;} public String getNotes(){return notes;}
}

