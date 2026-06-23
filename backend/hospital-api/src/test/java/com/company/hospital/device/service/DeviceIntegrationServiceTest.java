package com.company.hospital.device.service;

import com.company.hospital.device.infrastructure.InMemoryDeviceRepository;
import com.company.hospital.device.infrastructure.InMemoryEventRepository;
import com.company.hospital.device.infrastructure.InMemoryRFIDTagRepository;
import com.company.hospital.device.model.VitalSign;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeviceIntegrationServiceTest {

    @Test
    void registerAndIngestVital() {
        var deviceRepo = new InMemoryDeviceRepository();
        var eventRepo = new InMemoryEventRepository();
        var alertService = new com.company.hospital.device.service.SimpleAlertService();

        // implement a minimal VitalIngestPort inline
        var vitalPort = new com.company.hospital.device.port.VitalIngestPort() {
            @Override
            public VitalSign ingest(VitalSign vital) {
                return vital;
            }
        };

        var svc = new com.company.hospital.device.service.DeviceIntegrationService(deviceRepo, vitalPort, eventRepo, alertService);

        var d = svc.registerDevice("Bedside Monitor", "Acme", "VM-1000", "ICU-1");
        assertNotNull(d.id());

        var v = svc.ingestVital(d.id(), "patient-1", "HEART_RATE", 78.0, "bpm");
        assertEquals("HEART_RATE", v.type());
        assertEquals(78.0, v.value());
    }
}
