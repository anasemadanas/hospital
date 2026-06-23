package com.company.hospital.telemedicine.service;

import com.company.hospital.telemedicine.model.TeleSession;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class TelemedicineService {
    public TeleSession startSession(String patientId, String providerId) {
        return new TeleSession(UUID.randomUUID().toString(), patientId, providerId, Instant.now(), null, "ACTIVE");
    }

    public TeleSession endSession(TeleSession session) {
        return new TeleSession(session.id(), session.patientId(), session.providerId(), session.startedAt(), Instant.now(), "COMPLETED");
    }
}
