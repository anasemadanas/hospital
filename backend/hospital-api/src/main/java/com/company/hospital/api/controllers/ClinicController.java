package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.*;
import com.company.hospital.application.dto.*;
import com.company.hospital.application.services.ClinicService;
import com.company.hospital.domain.enums.ClinicStatus;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/clinics")
public class ClinicController {
    private final ClinicService service;
    public ClinicController(ClinicService service){this.service=service;}
    @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_CREATE')") public ResponseEntity<ApiResponse<ClinicResponse>> create(@Valid @RequestBody ClinicRequest r){return ResponseEntity.ok(ApiResponse.success(service.create(r)));}
    @PutMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_UPDATE')") public ResponseEntity<ApiResponse<ClinicResponse>> update(@PathVariable Long id,@Valid @RequestBody ClinicRequest r){return ResponseEntity.ok(ApiResponse.success(service.update(id,r)));}
    @GetMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_VIEW')") public ResponseEntity<ApiResponse<ClinicResponse>> get(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.get(id)));}
    @GetMapping @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_SEARCH')") public ResponseEntity<ApiResponse<PageResponse<ClinicResponse>>> search(@RequestParam(required=false) String search,@RequestParam(required=false) ClinicStatus status,@PageableDefault(size=20,sort="clinicName") Pageable p){return ResponseEntity.ok(ApiResponse.success(service.search(search,status,p)));}
    @DeleteMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_DELETE')") public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id){service.delete(id); return ResponseEntity.ok(ApiResponse.success("Clinic deleted successfully.",null));}
}

