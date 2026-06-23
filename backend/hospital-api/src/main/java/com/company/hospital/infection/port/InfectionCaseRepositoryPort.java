package com.company.hospital.infection.port;

import com.company.hospital.infection.model.InfectionCase;
import java.util.List;
import java.util.Optional;

public interface InfectionCaseRepositoryPort {
    InfectionCase save(InfectionCase infectionCase);
    Optional<InfectionCase> findById(String id);
    List<InfectionCase> findAll();
}
