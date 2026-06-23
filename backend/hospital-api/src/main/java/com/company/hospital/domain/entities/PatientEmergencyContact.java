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

@Entity
@Table(name = "PATIENT_EMERGENCY_CONTACT")
public class PatientEmergencyContact extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "patient_emergency_contact_seq")
    @SequenceGenerator(name = "patient_emergency_contact_seq", sequenceName = "PATIENT_EMERGENCY_CONTACT_SEQ", allocationSize = 50)
    @Column(name = "EMERGENCY_CONTACT_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PATIENT_ID", nullable = false)
    private Patient patient;

    @Column(name = "FULL_NAME", nullable = false, length = 200)
    private String fullName;

    @Column(name = "RELATIONSHIP", nullable = false, length = 80)
    private String relationship;

    @Column(name = "PHONE_NUMBER", nullable = false, length = 40)
    private String phoneNumber;

    @Column(name = "ADDRESS", length = 500)
    private String address;

    protected PatientEmergencyContact() {
    }

    public PatientEmergencyContact(String fullName, String relationship, String phoneNumber, String address) {
        this.fullName = fullName;
        this.relationship = relationship;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    void assignPatient(Patient patient) {
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRelationship() {
        return relationship;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }
}

