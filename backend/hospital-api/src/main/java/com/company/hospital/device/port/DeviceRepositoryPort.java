package com.company.hospital.device.port;

import com.company.hospital.device.model.Device;
import java.util.List;
import java.util.Optional;

public interface DeviceRepositoryPort {
    Device save(Device device);
    Optional<Device> findById(String id);
    List<Device> findAll();
}
