package com.company.hospital.application.services;

import com.company.hospital.domain.repositories.NurseRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class NurseNumberGenerator {

    private final NurseRepositoryPort nurseRepository;

    public NurseNumberGenerator(NurseRepositoryPort nurseRepository) {
        this.nurseRepository = nurseRepository;
    }

    public String nextNurseNumber() {
        return "NUR-" + String.format("%08d", nurseRepository.nextNurseNumberSequenceValue());
    }
}

