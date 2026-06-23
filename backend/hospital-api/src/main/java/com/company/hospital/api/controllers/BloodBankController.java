package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.*;
import com.company.hospital.application.dto.BloodBankDtos.*;
import com.company.hospital.application.services.DefaultBloodBankService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/blood-bank")
public class BloodBankController {
    private final DefaultBloodBankService service;

    public BloodBankController(DefaultBloodBankService service) {
        this.service = service;
    }

    @PostMapping("/donors")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<DonorResponse>> createDonor(@RequestBody DonorRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.registerDonor(request)));
    }

    @PutMapping("/donors/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<DonorResponse>> updateDonor(@PathVariable Long id, @RequestBody DonorRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.updateDonor(id, request)));
    }

    @GetMapping("/donors/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<DonorResponse>> getDonor(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getDonor(id)));
    }

    @GetMapping("/donors")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<PageResponse<DonorResponse>>> searchDonors(@RequestParam(required = false) String search, @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(service.searchDonors(search, pageable)));
    }

    @PostMapping("/units")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<UnitResponse>> createUnit(@RequestBody UnitRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.registerUnit(request)));
    }

    @PutMapping("/units/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<UnitResponse>> updateUnit(@PathVariable Long id, @RequestBody UnitRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.updateUnit(id, request)));
    }

    @GetMapping("/units/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<UnitResponse>> getUnit(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getUnit(id)));
    }

    @GetMapping("/units")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<PageResponse<UnitResponse>>> searchUnits(@RequestParam(required = false) String search, @RequestParam(required = false) String status, @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(service.searchUnits(search, status, pageable)));
    }

    @GetMapping("/units/expiry-monitoring")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<PageResponse<UnitResponse>>> expiryMonitoring(@RequestParam(defaultValue = "30") int days, @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(service.monitorExpiry(days, pageable)));
    }

    @PostMapping("/requests")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<RequestResponse>> createRequest(@RequestBody RequestRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.createRequest(request)));
    }

    @PutMapping("/requests/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<RequestResponse>> updateRequest(@PathVariable Long id, @RequestBody RequestRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.updateRequest(id, request)));
    }

    @GetMapping("/requests/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<RequestResponse>> getRequest(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getRequest(id)));
    }

    @GetMapping("/requests")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<PageResponse<RequestResponse>>> searchRequests(@RequestParam(required = false) String search, @RequestParam(required = false) String status, @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(service.searchRequests(search, status, pageable)));
    }

    @PostMapping("/requests/{id}/compatibility-check")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<CompatibilityResponse>> compatibility(@PathVariable Long id, @RequestBody CrossMatchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.checkCompatibility(id, request)));
    }

    @PostMapping("/requests/{id}/crossmatch")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<CrossMatchResponse>> crossMatch(@PathVariable Long id, @RequestBody CrossMatchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.crossMatch(id, request)));
    }

    @PostMapping("/requests/{id}/issue")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<TransfusionResponse>> issue(@PathVariable Long id, @RequestBody TransfusionRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.issueTransfusion(id, request)));
    }

    @GetMapping("/transfusions/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<TransfusionResponse>> getTransfusion(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getTransfusion(id)));
    }

    @GetMapping("/transfusions")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_VIEW')")
    public ResponseEntity<ApiResponse<PageResponse<TransfusionResponse>>> searchTransfusions(@RequestParam(required = false) String search, @RequestParam(required = false) String status, @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success(service.searchTransfusions(search, status, pageable)));
    }

    @PostMapping("/transfusions/{id}/complete")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<TransfusionResponse>> complete(@PathVariable Long id, @RequestParam(required = false) String notes) {
        return ResponseEntity.ok(ApiResponse.success(service.completeTransfusion(id, notes)));
    }

    @PostMapping("/transfusions/{id}/cancel")
    @PreAuthorize("@rbac.hasPermission(authentication,'INVENTORY_MANAGE')")
    public ResponseEntity<ApiResponse<TransfusionResponse>> cancel(@PathVariable Long id, @RequestParam(required = false) String notes) {
        return ResponseEntity.ok(ApiResponse.success(service.cancelTransfusion(id, notes)));
    }
}
