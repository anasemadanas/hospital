package com.company.hospital.device.service;

import com.company.hospital.device.model.Alert;
import com.company.hospital.device.port.AlertServicePort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SimpleAlertService implements AlertServicePort {
    private final Map<String, Alert> store = new ConcurrentHashMap<>();

    @Override
    public Alert raise(Alert alert) {
        store.put(alert.id(), alert);
        return alert;
    }

    @Override
    public Alert acknowledge(String alertId, String acknowledgedBy) {
        Alert a = store.get(alertId);
        if (a == null) return null;
        Alert updated = new Alert(a.id(), a.deviceId(), a.patientId(), a.severity(), a.message(), a.raisedAt(), true);
        store.put(alertId, updated);
        return updated;
    }
}
