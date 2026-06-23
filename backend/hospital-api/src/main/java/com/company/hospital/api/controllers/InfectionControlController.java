package com.company.hospital.api.controllers;

import com.company.hospital.infection.model.ContactTrace;
import com.company.hospital.infection.model.InfectionCase;
import com.company.hospital.infection.model.IsolationRecord;
import com.company.hospital.infection.service.InfectionControlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/infection")
public class InfectionControlController {

    private final InfectionControlService service;

    public InfectionControlController(InfectionControlService service) {
        this.service = service;
    }

    record CreateCaseRequest(String patientId, String infectionType, String notes) {}

    @PostMapping("/cases")
    public ResponseEntity<InfectionCase> createCase(@RequestBody CreateCaseRequest req) {
        InfectionCase c = service.addCase(req.patientId(), req.infectionType(), req.notes());
        return ResponseEntity.ok(c);
    }

    @GetMapping("/cases")
    public ResponseEntity<List<InfectionCase>> listCases() {
        return ResponseEntity.ok(service.listCases());
    }

    record IsolationRequest(String caseId, String location, String reason) {}

    @PostMapping("/isolations")
    public ResponseEntity<IsolationRecord> addIsolation(@RequestBody IsolationRequest req) {
        IsolationRecord r = service.addIsolationNow(req.caseId(), req.location(), req.reason());
        return ResponseEntity.ok(r);
    }

    record ContactRequest(String caseId, String contactPatientId, String riskLevel) {}

    @PostMapping("/contacts")
    public ResponseEntity<ContactTrace> addContact(@RequestBody ContactRequest req) {
        ContactTrace t = service.addContactTrace(req.caseId(), req.contactPatientId(), Instant.now(), req.riskLevel());
        return ResponseEntity.ok(t);
    }

    @GetMapping("/cases/{id}/contacts")
    public ResponseEntity<List<ContactTrace>> getContacts(@PathVariable String id) {
        return ResponseEntity.ok(service.getContactsForCase(id));
    }
}
