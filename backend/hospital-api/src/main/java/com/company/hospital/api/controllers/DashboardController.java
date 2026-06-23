package com.company.hospital.api.controllers;

import com.company.hospital.dashboard.model.DashboardMetrics;
import com.company.hospital.dashboard.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/central")
    public ResponseEntity<DashboardMetrics> central() {
        return ResponseEntity.ok(dashboardService.getCentralCommandMetrics());
    }

    @GetMapping("/executive")
    public ResponseEntity<DashboardMetrics> executive() {
        return ResponseEntity.ok(dashboardService.getExecutiveKpiMetrics());
    }
}
