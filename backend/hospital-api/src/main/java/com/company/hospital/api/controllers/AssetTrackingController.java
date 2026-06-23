package com.company.hospital.api.controllers;

import com.company.hospital.rfid.model.*;
import com.company.hospital.rfid.service.AssetTrackingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
public class AssetTrackingController {

    private final AssetTrackingService service;

    public AssetTrackingController(AssetTrackingService service) {
        this.service = service;
    }

    record CreateAssetReq(String name, String assetTag, String location) {}

    @PostMapping("")
    public ResponseEntity<Asset> createAsset(@RequestBody CreateAssetReq req) {
        return ResponseEntity.ok(service.registerAsset(req.name(), req.assetTag(), req.location()));
    }

    @GetMapping("")
    public ResponseEntity<List<Asset>> listAssets() {
        return ResponseEntity.ok(service.listAssets());
    }

    record IssueTagReq(String tagUid, String assetId, String issuedToPatientId) {}

    @PostMapping("/tags")
    public ResponseEntity<RFIDTag> issueTag(@RequestBody IssueTagReq req) {
        return ResponseEntity.ok(service.issueTag(req.tagUid(), req.assetId(), req.issuedToPatientId()));
    }

    record ScanReq(String tagUid, String readerId, String location) {}

    @PostMapping("/scans")
    public ResponseEntity<RFIDScan> recordScan(@RequestBody ScanReq req) {
        return ResponseEntity.ok(service.recordScan(req.tagUid(), req.readerId(), req.location()));
    }

    record MoveReq(String assetId, String newLocation) {}

    @PostMapping("/move")
    public ResponseEntity<Asset> moveAsset(@RequestBody MoveReq req) {
        return ResponseEntity.ok(service.moveAsset(req.assetId(), req.newLocation()));
    }

    record ScheduleMaintenanceReq(String assetId, String scheduledAt, String notes) {}

    @PostMapping("/maintenance")
    public ResponseEntity<MaintenanceRecord> scheduleMaintenance(@RequestBody ScheduleMaintenanceReq req) {
        return ResponseEntity.ok(service.scheduleMaintenance(req.assetId(), req.scheduledAt(), req.notes()));
    }
}
