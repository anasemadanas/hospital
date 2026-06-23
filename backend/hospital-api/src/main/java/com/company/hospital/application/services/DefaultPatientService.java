package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.PatientContactRequest;
import com.company.hospital.application.dto.PatientContactResponse;
import com.company.hospital.application.dto.PatientDocumentRequest;
import com.company.hospital.application.dto.PatientDocumentResponse;
import com.company.hospital.application.dto.PatientEmergencyContactRequest;
import com.company.hospital.application.dto.PatientEmergencyContactResponse;
import com.company.hospital.application.dto.PatientInsuranceRequest;
import com.company.hospital.application.dto.PatientInsuranceResponse;
import com.company.hospital.application.dto.PatientMedicalIdentifierRequest;
import com.company.hospital.application.dto.PatientMedicalIdentifierResponse;
import com.company.hospital.application.dto.PatientRequest;
import com.company.hospital.application.dto.PatientResponse;
import com.company.hospital.application.dto.PatientSummaryResponse;
import com.company.hospital.domain.entities.Patient;
import com.company.hospital.domain.entities.PatientContact;
import com.company.hospital.domain.entities.PatientDocument;
import com.company.hospital.domain.entities.PatientEmergencyContact;
import com.company.hospital.domain.entities.PatientInsurance;
import com.company.hospital.domain.entities.PatientMedicalIdentifier;
import com.company.hospital.domain.enums.ContactType;
import com.company.hospital.domain.enums.MedicalIdentifierType;
import com.company.hospital.domain.enums.PatientStatus;
import com.company.hospital.domain.exceptions.BusinessException;
import com.company.hospital.domain.exceptions.ResourceNotFoundException;
import com.company.hospital.domain.repositories.PatientRepositoryPort;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class DefaultPatientService implements PatientService {

    private final PatientRepositoryPort patientRepository;
    private final PatientNumberGenerator patientNumberGenerator;
    private final CurrentUserService currentUserService;
    private final AuditEventPublisher auditEventPublisher;

    public DefaultPatientService(
            PatientRepositoryPort patientRepository,
            PatientNumberGenerator patientNumberGenerator,
            CurrentUserService currentUserService,
            AuditEventPublisher auditEventPublisher
    ) {
        this.patientRepository = patientRepository;
        this.patientNumberGenerator = patientNumberGenerator;
        this.currentUserService = currentUserService;
        this.auditEventPublisher = auditEventPublisher;
    }

    @Override
    @Transactional
    public PatientResponse create(PatientRequest request) {
        validateDuplicateIdentifier(request.nationalIdPassportNumber(), null);
        Patient patient = new Patient(
                patientNumberGenerator.nextPatientNumber(),
                request.nationalIdPassportNumber(),
                request.fullName(),
                request.gender(),
                request.dateOfBirth(),
                request.nationality(),
                request.bloodType(),
                request.maritalStatus(),
                request.status() == null ? PatientStatus.ACTIVE : request.status()
        );
        applyChildren(patient, request);
        Patient saved = patientRepository.save(patient);
        auditEventPublisher.publish("PATIENT_MANAGEMENT", "CREATE_PATIENT", "Patient", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional
    public PatientResponse update(Long id, PatientRequest request) {
        Patient patient = loadPatient(id);
        validateDuplicateIdentifier(request.nationalIdPassportNumber(), id);
        patient.update(
                request.nationalIdPassportNumber(),
                request.fullName(),
                request.gender(),
                request.dateOfBirth(),
                request.nationality(),
                request.bloodType(),
                request.maritalStatus(),
                request.status() == null ? patient.getStatus() : request.status()
        );
        applyChildren(patient, request);
        Patient saved = patientRepository.save(patient);
        auditEventPublisher.publish("PATIENT_MANAGEMENT", "UPDATE_PATIENT", "Patient", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public PatientResponse getById(Long id) {
        Patient patient = loadPatient(id);
        auditEventPublisher.publish("PATIENT_MANAGEMENT", "VIEW_PATIENT", "Patient", String.valueOf(patient.getId()));
        return toResponse(patient);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<PatientSummaryResponse> search(String search, PatientStatus status, Pageable pageable) {
        String normalizedSearch = StringUtils.hasText(search) ? search.trim() : null;
        Page<Patient> page = patientRepository.search(normalizedSearch, status, pageable);
        auditEventPublisher.publish("PATIENT_MANAGEMENT", "SEARCH_PATIENTS", "Patient", "search");
        return new PageResponse<>(
                page.getContent().stream().map(this::toSummaryResponse).toList(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        Patient patient = loadPatient(id);
        patient.markDeleted(currentUserService.getCurrentUsername());
        patientRepository.save(patient);
        auditEventPublisher.publish("PATIENT_MANAGEMENT", "SOFT_DELETE_PATIENT", "Patient", String.valueOf(patient.getId()));
    }

    private Patient loadPatient(Long id) {
        return patientRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient was not found."));
    }

    private void validateDuplicateIdentifier(String nationalIdPassportNumber, Long excludedPatientId) {
        if (patientRepository.existsDuplicateIdentifier(nationalIdPassportNumber, excludedPatientId)) {
            throw new BusinessException("DUPLICATE_PATIENT_IDENTIFIER", "National ID or passport number already exists for another patient.");
        }
    }

    private void applyChildren(Patient patient, PatientRequest request) {
        patient.replaceContacts(toContacts(request));
        patient.replaceEmergencyContacts(toEmergencyContacts(request.emergencyContacts()));
        patient.replaceInsurances(toInsurances(request.insurances()));
        patient.replaceDocuments(toDocuments(request.documents()));
        patient.replaceMedicalIdentifiers(toMedicalIdentifiers(request));
    }

    private List<PatientContact> toContacts(PatientRequest request) {
        List<PatientContact> contacts = new ArrayList<>();
        if (request.contacts() != null && !request.contacts().isEmpty()) {
            for (PatientContactRequest contact : request.contacts()) {
                contacts.add(new PatientContact(contact.contactType(), contact.phoneNumber(), contact.email(), contact.address(), contact.primaryContact()));
            }
        } else {
            contacts.add(new PatientContact(ContactType.PRIMARY, request.phoneNumber(), request.email(), request.address(), true));
        }
        return contacts;
    }

    private List<PatientEmergencyContact> toEmergencyContacts(List<PatientEmergencyContactRequest> requests) {
        if (requests == null) {
            return List.of();
        }
        return requests.stream()
                .map(request -> new PatientEmergencyContact(request.fullName(), request.relationship(), request.phoneNumber(), request.address()))
                .toList();
    }

    private List<PatientInsurance> toInsurances(List<PatientInsuranceRequest> requests) {
        if (requests == null) {
            return List.of();
        }
        return requests.stream()
                .map(request -> new PatientInsurance(
                        request.insuranceProvider(),
                        request.policyNumber(),
                        request.memberNumber(),
                        request.validFrom(),
                        request.validTo(),
                        request.primaryInsurance()
                ))
                .toList();
    }

    private List<PatientDocument> toDocuments(List<PatientDocumentRequest> requests) {
        if (requests == null) {
            return List.of();
        }
        return requests.stream()
                .map(request -> new PatientDocument(request.documentType(), request.documentName(), request.documentReference(), request.contentType()))
                .toList();
    }

    private List<PatientMedicalIdentifier> toMedicalIdentifiers(PatientRequest request) {
        List<PatientMedicalIdentifier> identifiers = new ArrayList<>();
        if (request.medicalIdentifiers() != null) {
            for (PatientMedicalIdentifierRequest identifier : request.medicalIdentifiers()) {
                identifiers.add(new PatientMedicalIdentifier(
                        identifier.identifierType(),
                        identifier.identifierValue(),
                        identifier.issuingAuthority(),
                        identifier.expiryDate(),
                        identifier.primaryIdentifier()
                ));
            }
        }
        boolean hasPrimaryNationalOrPassport = identifiers.stream()
                .anyMatch(identifier -> identifier.isPrimaryIdentifier()
                        && (identifier.getIdentifierType() == MedicalIdentifierType.NATIONAL_ID
                        || identifier.getIdentifierType() == MedicalIdentifierType.PASSPORT));
        if (!hasPrimaryNationalOrPassport) {
            identifiers.add(new PatientMedicalIdentifier(
                    MedicalIdentifierType.NATIONAL_ID,
                    request.nationalIdPassportNumber(),
                    null,
                    null,
                    true
            ));
        }
        return identifiers;
    }

    private PatientResponse toResponse(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getPatientNumber(),
                patient.getNationalIdPassportNumber(),
                patient.getFullName(),
                patient.getGender(),
                patient.getDateOfBirth(),
                patient.getNationality(),
                patient.getBloodType(),
                patient.getMaritalStatus(),
                patient.getRegistrationDate(),
                patient.getStatus(),
                patient.getContacts().stream().map(this::toContactResponse).toList(),
                patient.getEmergencyContacts().stream().map(this::toEmergencyContactResponse).toList(),
                patient.getInsurances().stream().map(this::toInsuranceResponse).toList(),
                patient.getDocuments().stream().map(this::toDocumentResponse).toList(),
                patient.getMedicalIdentifiers().stream().map(this::toMedicalIdentifierResponse).toList(),
                patient.getCreatedAt(),
                patient.getCreatedBy(),
                patient.getUpdatedAt(),
                patient.getUpdatedBy()
        );
    }

    private PatientSummaryResponse toSummaryResponse(Patient patient) {
        PatientContact primary = patient.getContacts()
                .stream()
                .filter(PatientContact::isPrimaryContact)
                .findFirst()
                .orElseGet(() -> patient.getContacts().isEmpty() ? null : patient.getContacts().get(0));
        return new PatientSummaryResponse(
                patient.getId(),
                patient.getPatientNumber(),
                patient.getNationalIdPassportNumber(),
                patient.getFullName(),
                patient.getGender(),
                patient.getDateOfBirth(),
                primary == null ? null : primary.getPhoneNumber(),
                patient.getStatus(),
                patient.getRegistrationDate()
        );
    }

    private PatientContactResponse toContactResponse(PatientContact contact) {
        return new PatientContactResponse(contact.getId(), contact.getContactType(), contact.getPhoneNumber(), contact.getEmail(), contact.getAddress(), contact.isPrimaryContact());
    }

    private PatientEmergencyContactResponse toEmergencyContactResponse(PatientEmergencyContact contact) {
        return new PatientEmergencyContactResponse(contact.getId(), contact.getFullName(), contact.getRelationship(), contact.getPhoneNumber(), contact.getAddress());
    }

    private PatientInsuranceResponse toInsuranceResponse(PatientInsurance insurance) {
        return new PatientInsuranceResponse(insurance.getId(), insurance.getInsuranceProvider(), insurance.getPolicyNumber(), insurance.getMemberNumber(), insurance.getValidFrom(), insurance.getValidTo(), insurance.isPrimaryInsurance());
    }

    private PatientDocumentResponse toDocumentResponse(PatientDocument document) {
        return new PatientDocumentResponse(document.getId(), document.getDocumentType(), document.getDocumentName(), document.getDocumentReference(), document.getContentType());
    }

    private PatientMedicalIdentifierResponse toMedicalIdentifierResponse(PatientMedicalIdentifier identifier) {
        return new PatientMedicalIdentifierResponse(identifier.getId(), identifier.getIdentifierType(), identifier.getIdentifierValue(), identifier.getIssuingAuthority(), identifier.getExpiryDate(), identifier.isPrimaryIdentifier());
    }
}

