package com.company.hospital.rfid.port;

import com.company.hospital.rfid.model.MaintenanceRecord;
import java.util.List;

public interface MaintenanceRepositoryPort {
    MaintenanceRecord save(MaintenanceRecord record);
    List<MaintenanceRecord> findByAssetId(String assetId);
}
