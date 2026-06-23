package com.company.hospital.infection.infrastructure;

import com.company.hospital.infection.model.IsolationRecord;
import com.company.hospital.infection.port.IsolationRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class InMemoryIsolationRepository implements IsolationRepositoryPort {
    private final Map<String, IsolationRecord> store = new LinkedHashMap<>();

    @Override
    public IsolationRecord save(IsolationRecord record) {
        store.put(record.id(), record);
        return record;
    }

    @Override
    public Optional<IsolationRecord> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<IsolationRecord> findByCaseId(String caseId) {
        List<IsolationRecord> res = new ArrayList<>();
        for (IsolationRecord r : store.values()) {
            if (caseId.equals(r.caseId())) res.add(r);
        }
        return res;
    }
}
