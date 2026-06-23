package com.company.hospital.dashboard.model;

import java.util.Map;

public record DashboardMetrics(
        double occupancyPercent,
        double revenue,
        int emergencyLoad,
        double surgeryUtilization,
        double queuePerformance,
        Map<String, Object> pharmacyMetrics,
        Map<String, Object> inventoryMetrics,
        Map<String, Object> insuranceMetrics,
        Map<String, Object> infectionMetrics
) {
}
