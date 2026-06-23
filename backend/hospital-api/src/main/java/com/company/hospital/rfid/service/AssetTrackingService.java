package com.company.hospital.rfid.service;

import com.company.hospital.rfid.model.*;
import com.company.hospital.rfid.port.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AssetTrackingService {

    private final RFIDTagRepositoryPort tagRepo;
    private final RFIDScanRepositoryPort scanRepo;
    private final AssetRepositoryPort assetRepo;
    private final MaintenanceRepositoryPort maintenanceRepo;

    public AssetTrackingService(RFIDTagRepositoryPort tagRepo, RFIDScanRepositoryPort scanRepo, AssetRepositoryPort assetRepo, MaintenanceRepositoryPort maintenanceRepo) {
        this.tagRepo = tagRepo;
        this.scanRepo = scanRepo;
        this.assetRepo = assetRepo;
        this.maintenanceRepo = maintenanceRepo;
    }

    public Asset registerAsset(String name, String assetTag, String location) {
        Asset a = new Asset(UUID.randomUUID().toString(), name, assetTag, location, "ACTIVE");
        return assetRepo.save(a);
    }

    public Optional<Asset> getAsset(String id) {
        return assetRepo.findById(id);
    }

    public List<Asset> listAssets() {
        return assetRepo.findAll();
    }

    public RFIDTag issueTag(String tagUid, String assetId, String issuedToPatientId) {
        RFIDTag t = new RFIDTag(UUID.randomUUID().toString(), tagUid, assetId, issuedToPatientId);
        return tagRepo.save(t);
    }

    public RFIDScan recordScan(String tagUid, String readerId, String location) {
        RFIDScan s = new RFIDScan(UUID.randomUUID().toString(), tagUid, readerId, Instant.now(), location);
        return scanRepo.save(s);
    }

    public Asset moveAsset(String assetId, String newLocation) {
        Asset a = assetRepo.findById(assetId).orElseThrow();
        Asset updated = new Asset(a.id(), a.name(), a.assetTag(), newLocation, a.status());
        return assetRepo.save(updated);
    }

    public MaintenanceRecord scheduleMaintenance(String assetId, String scheduledAt, String notes) {
        MaintenanceRecord r = new MaintenanceRecord(UUID.randomUUID().toString(), assetId, scheduledAt, null, notes, "SCHEDULED");
        return maintenanceRepo.save(r);
    }
}
