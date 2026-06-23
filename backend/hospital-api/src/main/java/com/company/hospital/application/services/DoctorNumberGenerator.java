package com.company.hospital.application.services;

import com.company.hospital.domain.repositories.DoctorRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class DoctorNumberGenerator {

    private final DoctorRepositoryPort doctorRepository;

    public DoctorNumberGenerator(DoctorRepositoryPort doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public String nextDoctorNumber() {
        return "DOC-" + String.format("%08d", doctorRepository.nextDoctorNumberSequenceValue());
    }
}

