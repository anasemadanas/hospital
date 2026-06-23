package com.company.hospital.rfid.infrastructure;

import com.company.hospital.rfid.model.RFIDTag;
import com.company.hospital.rfid.port.RFIDTagRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryRFIDTagRepository implements RFIDTagRepositoryPort {
    private final Map<String, RFIDTag> byUid = new ConcurrentHashMap<>();

    @Override
    public RFIDTag save(RFIDTag tag) {
        byUid.put(tag.tagUid(), tag);
        return tag;
    }

    @Override
    public Optional<RFIDTag> findByTagUid(String tagUid) {
        return Optional.ofNullable(byUid.get(tagUid));
    }
}
