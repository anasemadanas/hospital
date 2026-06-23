package com.company.hospital.infection.infrastructure;

import com.company.hospital.infection.model.InfectionCase;
import com.company.hospital.infection.port.InfectionCaseRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class InMemoryInfectionCaseRepository implements InfectionCaseRepositoryPort {
    private final Map<String, InfectionCase> store = new LinkedHashMap<>();

    @Override
    public InfectionCase save(InfectionCase infectionCase) {
        store.put(infectionCase.id(), infectionCase);
        return infectionCase;
    }

    @Override
    public Optional<InfectionCase> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<InfectionCase> findAll() {
        return new ArrayList<>(store.values());
    }
}
