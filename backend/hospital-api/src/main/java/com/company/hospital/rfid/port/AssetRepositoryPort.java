package com.company.hospital.rfid.port;

import com.company.hospital.rfid.model.Asset;
import java.util.List;
import java.util.Optional;

public interface AssetRepositoryPort {
    Asset save(Asset asset);
    Optional<Asset> findById(String id);
    List<Asset> findAll();
}
