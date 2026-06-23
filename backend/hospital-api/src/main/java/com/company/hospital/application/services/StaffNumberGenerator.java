package com.company.hospital.application.services;

import com.company.hospital.domain.repositories.StaffRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class StaffNumberGenerator {

    private final StaffRepositoryPort staffRepository;

    public StaffNumberGenerator(StaffRepositoryPort staffRepository) {
        this.staffRepository = staffRepository;
    }

    public String nextStaffNumber() {
        return "STF-" + String.format("%08d", staffRepository.nextStaffNumberSequenceValue());
    }
}

