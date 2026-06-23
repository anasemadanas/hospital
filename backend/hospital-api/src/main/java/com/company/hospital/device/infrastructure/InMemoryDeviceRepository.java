package com.company.hospital.device.infrastructure;

import com.company.hospital.device.model.Device;
import com.company.hospital.device.port.DeviceRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class InMemoryDeviceRepository implements DeviceRepositoryPort {
    private final Map<String, Device> store = new LinkedHashMap<>();

    @Override
    public Device save(Device device) {
        store.put(device.id(), device);
        return device;
    }

    @Override
    public Optional<Device> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Device> findAll() {
        return new ArrayList<>(store.values());
    }
}
