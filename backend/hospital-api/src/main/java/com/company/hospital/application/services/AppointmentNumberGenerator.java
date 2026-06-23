package com.company.hospital.application.services;

import com.company.hospital.domain.repositories.AppointmentRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class AppointmentNumberGenerator {
    private final AppointmentRepositoryPort repository;
    public AppointmentNumberGenerator(AppointmentRepositoryPort repository) { this.repository = repository; }
    public String nextAppointmentNumber() { return "APT-" + String.format("%08d", repository.nextAppointmentNumberSequenceValue()); }
}

