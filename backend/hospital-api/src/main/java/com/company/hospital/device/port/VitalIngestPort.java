package com.company.hospital.device.port;

import com.company.hospital.device.model.VitalSign;

public interface VitalIngestPort {
    VitalSign ingest(VitalSign vital);
}
