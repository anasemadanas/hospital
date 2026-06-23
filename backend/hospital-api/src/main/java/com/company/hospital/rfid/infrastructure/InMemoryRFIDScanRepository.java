package com.company.hospital.rfid.infrastructure;

import com.company.hospital.rfid.model.RFIDScan;
import com.company.hospital.rfid.port.RFIDScanRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Component
public class InMemoryRFIDScanRepository implements RFIDScanRepositoryPort {
    private final List<RFIDScan> scans = new CopyOnWriteArrayList<>();

    @Override
    public RFIDScan save(RFIDScan scan) {
        scans.add(scan);
        return scan;
    }

    @Override
    public List<RFIDScan> findByTagUid(String tagUid) {
        return scans.stream().filter(s -> s.tagUid().equals(tagUid)).collect(Collectors.toList());
    }
}
