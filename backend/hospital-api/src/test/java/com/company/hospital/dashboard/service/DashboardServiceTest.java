package com.company.hospital.dashboard.service;

import com.company.hospital.dashboard.service.DashboardService;
import com.company.hospital.device.infrastructure.InMemoryDeviceRepository;
import com.company.hospital.infection.infrastructure.InMemoryInfectionCaseRepository;
import com.company.hospital.rfid.infrastructure.InMemoryAssetRepository;
import com.company.hospital.rfid.infrastructure.InMemoryRFIDTagRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DashboardServiceTest {

    @Test
    void metricsReflectRepositories() {
        var caseRepo = new InMemoryInfectionCaseRepository();
        var assetRepo = new InMemoryAssetRepository();
        var tagRepo = new InMemoryRFIDTagRepository();
        var deviceRepo = new InMemoryDeviceRepository();

        var svc = new DashboardService(caseRepo, assetRepo, tagRepo, deviceRepo);

        var metrics = svc.getCentralCommandMetrics();
        assertNotNull(metrics);
        assertTrue(metrics.inventoryMetrics().containsKey("totalAssets"));
        assertEquals(0, metrics.infectionMetrics().get("totalCases"));
    }
}
