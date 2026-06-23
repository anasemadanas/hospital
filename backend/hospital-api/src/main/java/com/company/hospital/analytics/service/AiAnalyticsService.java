package com.company.hospital.analytics.service;

import com.company.hospital.analytics.model.AnalyticsJob;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AiAnalyticsService {
    public AnalyticsJob submitJob(String name) {
        // stub: create a job and return submitted
        return new AnalyticsJob(UUID.randomUUID().toString(), name, "SUBMITTED", null);
    }

    public AnalyticsJob getStatus(String jobId) {
        return new AnalyticsJob(jobId, "job", "COMPLETED", "/tmp/result.json");
    }
}
