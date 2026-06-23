package com.company.hospital.warehouse.service;

import com.company.hospital.warehouse.model.EtlJob;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DataWarehouseService {
    public EtlJob startEtl(String name) {
        return new EtlJob(UUID.randomUUID().toString(), name, "RUNNING");
    }

    public EtlJob getStatus(String jobId) {
        return new EtlJob(jobId, "job", "COMPLETED");
    }
}
