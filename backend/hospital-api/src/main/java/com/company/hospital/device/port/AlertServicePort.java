package com.company.hospital.device.port;

import com.company.hospital.device.model.Alert;

public interface AlertServicePort {
    Alert raise(Alert alert);
    Alert acknowledge(String alertId, String acknowledgedBy);
}
