package com.company.hospital.rfid.port;

import com.company.hospital.rfid.model.RFIDTag;
import java.util.Optional;

public interface RFIDTagRepositoryPort {
    RFIDTag save(RFIDTag tag);
    Optional<RFIDTag> findByTagUid(String tagUid);
}
