package com.company.hospital.application.services;

import com.company.hospital.domain.repositories.PatientRepositoryPort;
import org.springframework.stereotype.Component;

import java.time.Year;

@Component
public class PatientNumberGenerator {

    private final PatientRepositoryPort patientRepository;

    public PatientNumberGenerator(PatientRepositoryPort patientRepository) {
        this.patientRepository = patientRepository;
    }

    public String nextPatientNumber() {
        return "PAT-" + Year.now().getValue() + "-" + String.format("%08d", patientRepository.nextPatientNumberSequenceValue());
    }
}

