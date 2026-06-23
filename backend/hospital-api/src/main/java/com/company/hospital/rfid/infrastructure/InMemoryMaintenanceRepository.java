package com.company.hospital.rfid.infrastructure;

import com.company.hospital.rfid.model.MaintenanceRecord;
import com.company.hospital.rfid.port.MaintenanceRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class InMemoryMaintenanceRepository implements MaintenanceRepositoryPort {
    private final Map<String, MaintenanceRecord> store = new LinkedHashMap<>();

    @Override
    public MaintenanceRecord save(MaintenanceRecord record) {
        store.put(record.id(), record);
        return record;
    }

    @Override
    public List<MaintenanceRecord> findByAssetId(String assetId) {
        List<MaintenanceRecord> res = new ArrayList<>();
        for (MaintenanceRecord r : store.values()) {
            if (assetId.equals(r.assetId())) res.add(r);
        }
        return res;
    }
}
