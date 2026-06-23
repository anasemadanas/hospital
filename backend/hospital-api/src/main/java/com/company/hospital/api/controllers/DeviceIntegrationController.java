package com.company.hospital.api.controllers;

import com.company.hospital.device.model.Alert;
import com.company.hospital.device.model.Device;
import com.company.hospital.device.model.DeviceEvent;
import com.company.hospital.device.model.VitalSign;
import com.company.hospital.device.service.DeviceIntegrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceIntegrationController {

    private final DeviceIntegrationService service;

    public DeviceIntegrationController(DeviceIntegrationService service) {
        this.service = service;
    }

    record RegisterDeviceReq(String name, String vendor, String model, String location) {}

    @PostMapping("/register")
    public ResponseEntity<Device> registerDevice(@RequestBody RegisterDeviceReq req) {
        return ResponseEntity.ok(service.registerDevice(req.name(), req.vendor(), req.model(), req.location()));
    }

    record IngestVitalReq(String deviceId, String patientId, String type, double value, String unit) {}

    @PostMapping("/vitals")
    public ResponseEntity<VitalSign> ingestVital(@RequestBody IngestVitalReq req) {
        VitalSign v = service.ingestVital(req.deviceId(), req.patientId(), req.type(), req.value(), req.unit());
        return ResponseEntity.ok(v);
    }

    record EventReq(String deviceId, String type, String payload) {}

    @PostMapping("/events")
    public ResponseEntity<DeviceEvent> recordEvent(@RequestBody EventReq req) {
        return ResponseEntity.ok(service.recordEvent(req.deviceId(), req.type(), req.payload()));
    }

    @PostMapping("/alerts")
    public ResponseEntity<Alert> raiseAlert(@RequestBody Alert req) {
        return ResponseEntity.ok(service.raiseAlert(req.deviceId(), req.patientId(), req.severity(), req.message()));
    }

    @GetMapping("/{deviceId}/events")
    public ResponseEntity<List<DeviceEvent>> getEvents(@PathVariable String deviceId) {
        return ResponseEntity.ok(service.getEvents(deviceId));
    }
}
