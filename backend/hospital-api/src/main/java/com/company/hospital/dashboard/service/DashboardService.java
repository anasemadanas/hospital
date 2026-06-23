package com.company.hospital.dashboard.service;

import com.company.hospital.dashboard.model.DashboardMetrics;
import com.company.hospital.infection.port.InfectionCaseRepositoryPort;
import com.company.hospital.rfid.port.AssetRepositoryPort;
import com.company.hospital.rfid.port.RFIDTagRepositoryPort;
import com.company.hospital.device.port.DeviceRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final InfectionCaseRepositoryPort caseRepo;
    private final AssetRepositoryPort assetRepo;
    private final RFIDTagRepositoryPort tagRepo;
    private final DeviceRepositoryPort deviceRepo;

    public DashboardService(InfectionCaseRepositoryPort caseRepo, AssetRepositoryPort assetRepo, RFIDTagRepositoryPort tagRepo, DeviceRepositoryPort deviceRepo) {
        this.caseRepo = caseRepo;
        this.assetRepo = assetRepo;
        this.tagRepo = tagRepo;
        this.deviceRepo = deviceRepo;
    }

    public DashboardMetrics getCentralCommandMetrics() {
        // Basic derived metrics from available data sources; placeholders for others
        int totalInfections = caseRepo.findAll().size();
        int totalAssets = assetRepo.findAll().size();
        int totalDevices = deviceRepo.findAll().size();

        // count RFID tags issued to patients if repo available
        var tagOpt = tagRepo.findByTagUid("__dummy_check__");
        long assignedTagsCount = 0;
        try {
            // tagRepo doesn't provide findAll; attempt common approach: if dummy not found, we will attempt to derive by probing ids used in assets
            // fallback: 0 assignedTags
            assignedTagsCount = 0L;
        } catch (Exception ex) {
            assignedTagsCount = 0L;
        }

        double occupancyPercent = Math.min(100.0, assignedTagsCount * 2.0);
        double revenue = 0.0; // placeholder - requires finance integration
        int emergencyLoad = Math.max(0, totalDevices / 2);
        double surgeryUtilization = 0.0; // placeholder
        double queuePerformance = 0.0; // placeholder

        Map<String, Object> pharmacy = new HashMap<>();
        pharmacy.put("stockAlerts", 0);
        pharmacy.put("criticalDrugs", 0);

        Map<String, Object> inventory = new HashMap<>();
        inventory.put("totalAssets", totalAssets);
        inventory.put("totalDevices", totalDevices);

        Map<String, Object> insurance = new HashMap<>();
        insurance.put("claimsPending", 0);

        Map<String, Object> infection = new HashMap<>();
        infection.put("totalCases", totalInfections);

        return new DashboardMetrics(occupancyPercent, revenue, emergencyLoad, surgeryUtilization, queuePerformance, pharmacy, inventory, insurance, infection);
    }

    public DashboardMetrics getExecutiveKpiMetrics() {
        // For now return the same metrics; future differentiator logic can be added
        return getCentralCommandMetrics();
    }
}
