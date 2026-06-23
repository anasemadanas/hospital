package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.*;
import com.company.hospital.application.dto.*;
import com.company.hospital.application.services.DoctorScheduleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/doctor-schedules")
public class DoctorScheduleController {
    private final DoctorScheduleService service;
    public DoctorScheduleController(DoctorScheduleService service){this.service=service;}
    @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_SCHEDULE_CREATE')") public ResponseEntity<ApiResponse<DoctorScheduleResponse>> create(@Valid @RequestBody DoctorScheduleRequest r){return ResponseEntity.ok(ApiResponse.success(service.create(r)));}
    @PutMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_SCHEDULE_UPDATE')") public ResponseEntity<ApiResponse<DoctorScheduleResponse>> update(@PathVariable Long id,@Valid @RequestBody DoctorScheduleRequest r){return ResponseEntity.ok(ApiResponse.success(service.update(id,r)));}
    @GetMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_SCHEDULE_VIEW')") public ResponseEntity<ApiResponse<DoctorScheduleResponse>> get(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.get(id)));}
    @GetMapping @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_SCHEDULE_SEARCH')") public ResponseEntity<ApiResponse<PageResponse<DoctorScheduleResponse>>> search(@RequestParam(required=false) Long doctorId,@RequestParam(required=false) Long clinicId,@PageableDefault(size=20,sort="id") Pageable p){return ResponseEntity.ok(ApiResponse.success(service.search(doctorId,clinicId,p)));}
    @DeleteMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_SCHEDULE_DELETE')") public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id){service.delete(id); return ResponseEntity.ok(ApiResponse.success("Doctor schedule deleted successfully.",null));}
}

