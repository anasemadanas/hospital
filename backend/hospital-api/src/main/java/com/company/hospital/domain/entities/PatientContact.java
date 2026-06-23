package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.ContactType;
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

@Entity
@Table(name = "PATIENT_CONTACT")
public class PatientContact extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "patient_contact_seq")
    @SequenceGenerator(name = "patient_contact_seq", sequenceName = "PATIENT_CONTACT_SEQ", allocationSize = 50)
    @Column(name = "PATIENT_CONTACT_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PATIENT_ID", nullable = false)
    private Patient patient;

    @Enumerated(EnumType.STRING)
    @Column(name = "CONTACT_TYPE", nullable = false, length = 30)
    private ContactType contactType;

    @Column(name = "PHONE_NUMBER", nullable = false, length = 40)
    private String phoneNumber;

    @Column(name = "EMAIL", length = 160)
    private String email;

    @Column(name = "ADDRESS", length = 500)
    private String address;

    @Column(name = "PRIMARY_CONTACT", nullable = false)
    private boolean primaryContact;

    protected PatientContact() {
    }

    public PatientContact(ContactType contactType, String phoneNumber, String email, String address, boolean primaryContact) {
        this.contactType = contactType;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.primaryContact = primaryContact;
    }

    void assignPatient(Patient patient) {
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public ContactType getContactType() {
        return contactType;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public boolean isPrimaryContact() {
        return primaryContact;
    }
}

