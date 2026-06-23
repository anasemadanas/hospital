package com.company.hospital.infection.service;

import com.company.hospital.infection.model.ContactTrace;
import com.company.hospital.infection.model.InfectionCase;
import com.company.hospital.infection.model.IsolationRecord;
import com.company.hospital.infection.port.ContactTraceRepositoryPort;
import com.company.hospital.infection.port.InfectionCaseRepositoryPort;
import com.company.hospital.infection.port.IsolationRepositoryPort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InfectionControlService {

    private final InfectionCaseRepositoryPort caseRepo;
    private final IsolationRepositoryPort isolationRepo;
    private final ContactTraceRepositoryPort contactRepo;

    public InfectionControlService(InfectionCaseRepositoryPort caseRepo,
                                   IsolationRepositoryPort isolationRepo,
                                   ContactTraceRepositoryPort contactRepo) {
        this.caseRepo = caseRepo;
        this.isolationRepo = isolationRepo;
        this.contactRepo = contactRepo;
    }

    public InfectionCase addCase(String patientId, String infectionType, String notes) {
        InfectionCase c = new InfectionCase(UUID.randomUUID().toString(), patientId, Instant.now(), "CONFIRMED", infectionType, notes);
        return caseRepo.save(c);
    }

    public List<InfectionCase> listCases() {
        return caseRepo.findAll();
    }

    public Optional<InfectionCase> getCase(String id) {
        return caseRepo.findById(id);
    }

    public IsolationRecord addIsolation(String caseId, Instant startAt, Instant endAt, String location, String reason) {
        IsolationRecord r = new IsolationRecord(UUID.randomUUID().toString(), caseId, startAt, endAt, location, reason);
        return isolationRepo.save(r);
    }

    public IsolationRecord addIsolationNow(String caseId, String location, String reason) {
        return addIsolation(caseId, Instant.now(), null, location, reason);
    }

    public ContactTrace addContactTrace(String caseId, String contactPatientId, Instant contactAt, String riskLevel) {
        ContactTrace t = new ContactTrace(UUID.randomUUID().toString(), caseId, contactPatientId, contactAt, riskLevel);
        return contactRepo.save(t);
    }

    public List<ContactTrace> getContactsForCase(String caseId) {
        return contactRepo.findByCaseId(caseId);
    }
}
