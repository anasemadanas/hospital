package com.company.hospital.infection.port;

import com.company.hospital.infection.model.ContactTrace;
import java.util.List;
import java.util.Optional;

public interface ContactTraceRepositoryPort {
    ContactTrace save(ContactTrace trace);
    Optional<ContactTrace> findById(String id);
    List<ContactTrace> findByCaseId(String caseId);
}
