package com.company.hospital.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "PATIENT_INSURANCE")
public class PatientInsurance extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "patient_insurance_seq")
    @SequenceGenerator(name = "patient_insurance_seq", sequenceName = "PATIENT_INSURANCE_SEQ", allocationSize = 50)
    @Column(name = "PATIENT_INSURANCE_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PATIENT_ID", nullable = false)
    private Patient patient;

    @Column(name = "INSURANCE_PROVIDER", nullable = false, length = 180)
    private String insuranceProvider;

    @Column(name = "POLICY_NUMBER", nullable = false, length = 120)
    private String policyNumber;

    @Column(name = "MEMBER_NUMBER", length = 120)
    private String memberNumber;

    @Column(name = "VALID_FROM")
    private LocalDate validFrom;

    @Column(name = "VALID_TO")
    private LocalDate validTo;

    @Column(name = "PRIMARY_INSURANCE", nullable = false)
    private boolean primaryInsurance;

    protected PatientInsurance() {
    }

    public PatientInsurance(
            String insuranceProvider,
            String policyNumber,
            String memberNumber,
            LocalDate validFrom,
            LocalDate validTo,
            boolean primaryInsurance
    ) {
        this.insuranceProvider = insuranceProvider;
        this.policyNumber = policyNumber;
        this.memberNumber = memberNumber;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.primaryInsurance = primaryInsurance;
    }

    void assignPatient(Patient patient) {
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public String getInsuranceProvider() {
        return insuranceProvider;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getMemberNumber() {
        return memberNumber;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public boolean isPrimaryInsurance() {
        return primaryInsurance;
    }
}

