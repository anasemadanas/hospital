package com.company.hospital.rfid.port;

import com.company.hospital.rfid.model.RFIDScan;
import java.util.List;

public interface RFIDScanRepositoryPort {
    RFIDScan save(RFIDScan scan);
    List<RFIDScan> findByTagUid(String tagUid);
}
