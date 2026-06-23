package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.BloodType;
import com.company.hospital.domain.enums.Gender;
import com.company.hospital.domain.enums.MaritalStatus;
import com.company.hospital.domain.enums.PatientStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PATIENT")
public class Patient extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "patient_seq")
    @SequenceGenerator(name = "patient_seq", sequenceName = "PATIENT_SEQ", allocationSize = 50)
    @Column(name = "PATIENT_ID")
    private Long id;

    @Column(name = "PATIENT_NUMBER", nullable = false, unique = true, length = 40)
    private String patientNumber;

    @Column(name = "NATIONAL_ID_PASSPORT_NO", nullable = false, unique = true, length = 80)
    private String nationalIdPassportNumber;

    @Column(name = "FULL_NAME", nullable = false, length = 250)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(name = "GENDER", nullable = false, length = 20)
    private Gender gender;

    @Column(name = "DATE_OF_BIRTH", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "NATIONALITY", length = 100)
    private String nationality;

    @Enumerated(EnumType.STRING)
    @Column(name = "BLOOD_TYPE", length = 30)
    private BloodType bloodType;

    @Enumerated(EnumType.STRING)
    @Column(name = "MARITAL_STATUS", length = 30)
    private MaritalStatus maritalStatus;

    @Column(name = "REGISTRATION_DATE", nullable = false)
    private Instant registrationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private PatientStatus status;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PatientContact> contacts = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PatientEmergencyContact> emergencyContacts = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PatientInsurance> insurances = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PatientDocument> documents = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PatientMedicalIdentifier> medicalIdentifiers = new ArrayList<>();

    protected Patient() {
    }

    public Patient(
            String patientNumber,
            String nationalIdPassportNumber,
            String fullName,
            Gender gender,
            LocalDate dateOfBirth,
            String nationality,
            BloodType bloodType,
            MaritalStatus maritalStatus,
            PatientStatus status
    ) {
        this.patientNumber = patientNumber;
        this.nationalIdPassportNumber = nationalIdPassportNumber;
        this.fullName = fullName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
        this.bloodType = bloodType;
        this.maritalStatus = maritalStatus;
        this.registrationDate = Instant.now();
        this.status = status;
    }

    public void update(
            String nationalIdPassportNumber,
            String fullName,
            Gender gender,
            LocalDate dateOfBirth,
            String nationality,
            BloodType bloodType,
            MaritalStatus maritalStatus,
            PatientStatus status
    ) {
        this.nationalIdPassportNumber = nationalIdPassportNumber;
        this.fullName = fullName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
        this.bloodType = bloodType;
        this.maritalStatus = maritalStatus;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getPatientNumber() {
        return patientNumber;
    }

    public String getNationalIdPassportNumber() {
        return nationalIdPassportNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public Gender getGender() {
        return gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getNationality() {
        return nationality;
    }

    public BloodType getBloodType() {
        return bloodType;
    }

    public MaritalStatus getMaritalStatus() {
        return maritalStatus;
    }

    public Instant getRegistrationDate() {
        return registrationDate;
    }

    public PatientStatus getStatus() {
        return status;
    }

    public List<PatientContact> getContacts() {
        return contacts;
    }

    public List<PatientEmergencyContact> getEmergencyContacts() {
        return emergencyContacts;
    }

    public List<PatientInsurance> getInsurances() {
        return insurances;
    }

    public List<PatientDocument> getDocuments() {
        return documents;
    }

    public List<PatientMedicalIdentifier> getMedicalIdentifiers() {
        return medicalIdentifiers;
    }

    public void replaceContacts(List<PatientContact> replacement) {
        contacts.clear();
        replacement.forEach(this::addContact);
    }

    public void replaceEmergencyContacts(List<PatientEmergencyContact> replacement) {
        emergencyContacts.clear();
        replacement.forEach(this::addEmergencyContact);
    }

    public void replaceInsurances(List<PatientInsurance> replacement) {
        insurances.clear();
        replacement.forEach(this::addInsurance);
    }

    public void replaceDocuments(List<PatientDocument> replacement) {
        documents.clear();
        replacement.forEach(this::addDocument);
    }

    public void replaceMedicalIdentifiers(List<PatientMedicalIdentifier> replacement) {
        medicalIdentifiers.clear();
        replacement.forEach(this::addMedicalIdentifier);
    }

    private void addContact(PatientContact contact) {
        contact.assignPatient(this);
        contacts.add(contact);
    }

    private void addEmergencyContact(PatientEmergencyContact emergencyContact) {
        emergencyContact.assignPatient(this);
        emergencyContacts.add(emergencyContact);
    }

    private void addInsurance(PatientInsurance insurance) {
        insurance.assignPatient(this);
        insurances.add(insurance);
    }

    private void addDocument(PatientDocument document) {
        document.assignPatient(this);
        documents.add(document);
    }

    private void addMedicalIdentifier(PatientMedicalIdentifier medicalIdentifier) {
        medicalIdentifier.assignPatient(this);
        medicalIdentifiers.add(medicalIdentifier);
    }
}

