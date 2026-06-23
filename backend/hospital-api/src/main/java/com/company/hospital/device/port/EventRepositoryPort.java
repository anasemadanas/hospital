package com.company.hospital.device.port;

import com.company.hospital.device.model.DeviceEvent;
import java.util.List;

public interface EventRepositoryPort {
    DeviceEvent save(DeviceEvent event);
    List<DeviceEvent> findByDeviceId(String deviceId);
}
