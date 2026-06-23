package com.company.hospital.device.service;

import com.company.hospital.device.model.*;
import com.company.hospital.device.port.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class DeviceIntegrationService {

    private final DeviceRepositoryPort deviceRepo;
    private final VitalIngestPort vitalPort;
    private final EventRepositoryPort eventRepo;
    private final AlertServicePort alertService;

    public DeviceIntegrationService(DeviceRepositoryPort deviceRepo, VitalIngestPort vitalPort, EventRepositoryPort eventRepo, AlertServicePort alertService) {
        this.deviceRepo = deviceRepo;
        this.vitalPort = vitalPort;
        this.eventRepo = eventRepo;
        this.alertService = alertService;
    }

    public Device registerDevice(String name, String vendor, String model, String location) {
        Device d = new Device(UUID.randomUUID().toString(), name, vendor, model, location, "ACTIVE");
        return deviceRepo.save(d);
    }

    public VitalSign ingestVital(String deviceId, String patientId, String type, double value, String unit) {
        VitalSign v = new VitalSign(UUID.randomUUID().toString(), deviceId, patientId, type, value, unit, Instant.now());
        return vitalPort.ingest(v);
    }

    public DeviceEvent recordEvent(String deviceId, String type, String payload) {
        DeviceEvent e = new DeviceEvent(UUID.randomUUID().toString(), deviceId, type, payload, Instant.now());
        return eventRepo.save(e);
    }

    public Alert raiseAlert(String deviceId, String patientId, String severity, String message) {
        Alert a = new Alert(UUID.randomUUID().toString(), deviceId, patientId, severity, message, Instant.now(), false);
        return alertService.raise(a);
    }

    public List<DeviceEvent> getEvents(String deviceId) {
        return eventRepo.findByDeviceId(deviceId);
    }
}
