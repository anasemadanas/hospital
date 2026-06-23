package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.MedicalIdentifierType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "PATIENT_MEDICAL_IDENTIFIER")
public class PatientMedicalIdentifier extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "patient_medical_identifier_seq")
    @SequenceGenerator(name = "patient_medical_identifier_seq", sequenceName = "PATIENT_MEDICAL_IDENTIFIER_SEQ", allocationSize = 50)
    @Column(name = "MEDICAL_IDENTIFIER_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PATIENT_ID", nullable = false)
    private Patient patient;

    @Enumerated(EnumType.STRING)
    @Column(name = "IDENTIFIER_TYPE", nullable = false, length = 40)
    private MedicalIdentifierType identifierType;

    @Column(name = "IDENTIFIER_VALUE", nullable = false, length = 120)
    private String identifierValue;

    @Column(name = "ISSUING_AUTHORITY", length = 160)
    private String issuingAuthority;

    @Column(name = "EXPIRY_DATE")
    private LocalDate expiryDate;

    @Column(name = "PRIMARY_IDENTIFIER", nullable = false)
    private boolean primaryIdentifier;

    protected PatientMedicalIdentifier() {
    }

    public PatientMedicalIdentifier(
            MedicalIdentifierType identifierType,
            String identifierValue,
            String issuingAuthority,
            LocalDate expiryDate,
            boolean primaryIdentifier
    ) {
        this.identifierType = identifierType;
        this.identifierValue = identifierValue;
        this.issuingAuthority = issuingAuthority;
        this.expiryDate = expiryDate;
        this.primaryIdentifier = primaryIdentifier;
    }

    void assignPatient(Patient patient) {
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public MedicalIdentifierType getIdentifierType() {
        return identifierType;
    }

    public String getIdentifierValue() {
        return identifierValue;
    }

    public String getIssuingAuthority() {
        return issuingAuthority;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public boolean isPrimaryIdentifier() {
        return primaryIdentifier;
    }
}

