package com.company.hospital.rfid.service;

import com.company.hospital.rfid.infrastructure.InMemoryAssetRepository;
import com.company.hospital.rfid.infrastructure.InMemoryMaintenanceRepository;
import com.company.hospital.rfid.infrastructure.InMemoryRFIDScanRepository;
import com.company.hospital.rfid.infrastructure.InMemoryRFIDTagRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AssetTrackingServiceTest {

    @Test
    void registerAndMoveAsset() {
        var tagRepo = new InMemoryRFIDTagRepository();
        var scanRepo = new InMemoryRFIDScanRepository();
        var assetRepo = new InMemoryAssetRepository();
        var maintRepo = new InMemoryMaintenanceRepository();

        var svc = new AssetTrackingService(tagRepo, scanRepo, assetRepo, maintRepo);

        var a = svc.registerAsset("Infusion Pump", "AT-001", "Ward A");
        assertNotNull(a.id());
        assertEquals("Ward A", a.currentLocation());

        var moved = svc.moveAsset(a.id(), "Ward B");
        assertEquals("Ward B", moved.currentLocation());
    }
}
