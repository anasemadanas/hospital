package com.company.hospital.infection.port;

import com.company.hospital.infection.model.IsolationRecord;
import java.util.List;
import java.util.Optional;

public interface IsolationRepositoryPort {
    IsolationRecord save(IsolationRecord record);
    Optional<IsolationRecord> findById(String id);
    List<IsolationRecord> findByCaseId(String caseId);
}
