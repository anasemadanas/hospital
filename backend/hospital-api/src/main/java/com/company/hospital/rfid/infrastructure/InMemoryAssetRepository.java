package com.company.hospital.rfid.infrastructure;

import com.company.hospital.rfid.model.Asset;
import com.company.hospital.rfid.port.AssetRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class InMemoryAssetRepository implements AssetRepositoryPort {
    private final Map<String, Asset> store = new LinkedHashMap<>();

    @Override
    public Asset save(Asset asset) {
        store.put(asset.id(), asset);
        return asset;
    }

    @Override
    public Optional<Asset> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Asset> findAll() {
        return new ArrayList<>(store.values());
    }
}
