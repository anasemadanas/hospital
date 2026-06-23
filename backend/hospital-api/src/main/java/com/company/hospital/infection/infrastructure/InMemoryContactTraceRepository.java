package com.company.hospital.infection.infrastructure;

import com.company.hospital.infection.model.ContactTrace;
import com.company.hospital.infection.port.ContactTraceRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class InMemoryContactTraceRepository implements ContactTraceRepositoryPort {
    private final Map<String, ContactTrace> store = new LinkedHashMap<>();

    @Override
    public ContactTrace save(ContactTrace trace) {
        store.put(trace.id(), trace);
        return trace;
    }

    @Override
    public Optional<ContactTrace> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<ContactTrace> findByCaseId(String caseId) {
        List<ContactTrace> res = new ArrayList<>();
        for (ContactTrace t : store.values()) {
            if (caseId.equals(t.caseId())) res.add(t);
        }
        return res;
    }
}
