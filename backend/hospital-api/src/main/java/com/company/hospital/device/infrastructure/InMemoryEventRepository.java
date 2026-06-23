package com.company.hospital.device.infrastructure;

import com.company.hospital.device.model.DeviceEvent;
import com.company.hospital.device.port.EventRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Component
public class InMemoryEventRepository implements EventRepositoryPort {
    private final List<DeviceEvent> events = new CopyOnWriteArrayList<>();

    @Override
    public DeviceEvent save(DeviceEvent event) {
        events.add(event);
        return event;
    }

    @Override
    public List<DeviceEvent> findByDeviceId(String deviceId) {
        return events.stream().filter(e -> e.deviceId().equals(deviceId)).collect(Collectors.toList());
    }
}
