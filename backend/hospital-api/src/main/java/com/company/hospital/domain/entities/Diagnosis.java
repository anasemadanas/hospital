package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.DiagnosisType;
import jakarta.persistence.*;

@Entity @Table(name = "DIAGNOSIS")
public class Diagnosis extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "diagnosis_seq") @SequenceGenerator(name="diagnosis_seq", sequenceName="DIAGNOSIS_SEQ", allocationSize=50) @Column(name="DIAGNOSIS_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="VISIT_ID", nullable=false) private Visit visit;
    @Enumerated(EnumType.STRING) @Column(name="DIAGNOSIS_TYPE", nullable=false, length=30) private DiagnosisType diagnosisType;
    @Column(name="DIAGNOSIS_CODE", length=60) private String diagnosisCode;
    @Column(name="DESCRIPTION", nullable=false, length=1000) private String description;
    protected Diagnosis(){} public Diagnosis(Visit visit, DiagnosisType diagnosisType, String diagnosisCode, String description){this.visit=visit;this.diagnosisType=diagnosisType;this.diagnosisCode=diagnosisCode;this.description=description;}
    public Long getId(){return id;} public Visit getVisit(){return visit;} public DiagnosisType getDiagnosisType(){return diagnosisType;} public String getDiagnosisCode(){return diagnosisCode;} public String getDescription(){return description;}
}

