package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.*;
import com.company.hospital.application.dto.RevenueCycleDtos.*;
import com.company.hospital.application.services.RevenueCycleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class RevenueCycleController {
    private final RevenueCycleService service;
    public RevenueCycleController(RevenueCycleService service) { this.service=service; }
    @PostMapping("/api/insurance-claims") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_MANAGE')")
    public ResponseEntity<ApiResponse<ClaimResponse>> create(@Valid @RequestBody ClaimRequest request){return ResponseEntity.ok(ApiResponse.success(service.create(request)));}
    @GetMapping("/api/insurance-claims") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_VIEW')")
    public ResponseEntity<ApiResponse<PageResponse<ClaimResponse>>> list(@RequestParam(required=false) String status,@RequestParam(required=false) Long patientId,@PageableDefault(size=20) Pageable page){return ResponseEntity.ok(ApiResponse.success(service.claims(status,patientId,page)));}
    @PostMapping("/api/insurance-claims/{id}/submit") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_MANAGE')")
    public ResponseEntity<ApiResponse<ClaimResponse>> submit(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.submit(id)));}
    @PostMapping("/api/insurance-claims/{id}/review") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_MANAGE')")
    public ResponseEntity<ApiResponse<ClaimResponse>> review(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.review(id)));}
    @PostMapping("/api/insurance-claims/{id}/approve") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_MANAGE')")
    public ResponseEntity<ApiResponse<ClaimResponse>> approve(@PathVariable Long id,@Valid @RequestBody DecisionRequest request){return ResponseEntity.ok(ApiResponse.success(service.approve(id,request)));}
    @PostMapping("/api/insurance-claims/{id}/reject") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_MANAGE')")
    public ResponseEntity<ApiResponse<ClaimResponse>> reject(@PathVariable Long id,@Valid @RequestBody RejectionRequest request){return ResponseEntity.ok(ApiResponse.success(service.reject(id,request)));}
    @PostMapping("/api/insurance-claims/{id}/resubmit") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_MANAGE')")
    public ResponseEntity<ApiResponse<ClaimResponse>> resubmit(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.resubmit(id)));}
    @PostMapping("/api/insurance-claims/{id}/payments") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_MANAGE')")
    public ResponseEntity<ApiResponse<RevenueResponse>> payment(@PathVariable Long id,@Valid @RequestBody PaymentRequest request){return ResponseEntity.ok(ApiResponse.success(service.payment(id,request)));}
    @GetMapping("/api/revenue-cycle/transactions") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_VIEW')")
    public ResponseEntity<ApiResponse<PageResponse<RevenueResponse>>> revenue(@RequestParam(required=false) Long patientId,@PageableDefault(size=20) Pageable page){return ResponseEntity.ok(ApiResponse.success(service.revenue(patientId,page)));}
    @GetMapping("/api/revenue-cycle/dashboard") @PreAuthorize("@rbac.hasPermission(authentication,'FINANCE_VIEW')")
    public ResponseEntity<ApiResponse<FinancialDashboard>> dashboard(){return ResponseEntity.ok(ApiResponse.success(service.dashboard()));}
}
