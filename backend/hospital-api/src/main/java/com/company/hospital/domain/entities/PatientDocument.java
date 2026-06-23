package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.DocumentType;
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
@Table(name = "PATIENT_DOCUMENT")
public class PatientDocument extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "patient_document_seq")
    @SequenceGenerator(name = "patient_document_seq", sequenceName = "PATIENT_DOCUMENT_SEQ", allocationSize = 50)
    @Column(name = "PATIENT_DOCUMENT_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PATIENT_ID", nullable = false)
    private Patient patient;

    @Enumerated(EnumType.STRING)
    @Column(name = "DOCUMENT_TYPE", nullable = false, length = 40)
    private DocumentType documentType;

    @Column(name = "DOCUMENT_NAME", nullable = false, length = 220)
    private String documentName;

    @Column(name = "DOCUMENT_REFERENCE", nullable = false, length = 500)
    private String documentReference;

    @Column(name = "CONTENT_TYPE", length = 120)
    private String contentType;

    protected PatientDocument() {
    }

    public PatientDocument(DocumentType documentType, String documentName, String documentReference, String contentType) {
        this.documentType = documentType;
        this.documentName = documentName;
        this.documentReference = documentReference;
        this.contentType = contentType;
    }

    void assignPatient(Patient patient) {
        this.patient = patient;
    }

    public Long getId() {
        return id;
    }

    public DocumentType getDocumentType() {
        return documentType;
    }

    public String getDocumentName() {
        return documentName;
    }

    public String getDocumentReference() {
        return documentReference;
    }

    public String getContentType() {
        return contentType;
    }
}

