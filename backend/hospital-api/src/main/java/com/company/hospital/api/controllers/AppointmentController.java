package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.*;
import com.company.hospital.application.dto.*;
import com.company.hospital.application.services.AppointmentService;
import com.company.hospital.domain.enums.AppointmentStatus;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController @RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentService service;
    public AppointmentController(AppointmentService service){this.service=service;}
    @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'APPOINTMENT_CREATE')") public ResponseEntity<ApiResponse<AppointmentResponse>> create(@Valid @RequestBody AppointmentRequest r){return ResponseEntity.ok(ApiResponse.success(service.create(r)));}
    @PutMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'APPOINTMENT_UPDATE')") public ResponseEntity<ApiResponse<AppointmentResponse>> update(@PathVariable Long id,@Valid @RequestBody AppointmentRequest r){return ResponseEntity.ok(ApiResponse.success(service.update(id,r)));}
    @GetMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'APPOINTMENT_VIEW')") public ResponseEntity<ApiResponse<AppointmentResponse>> get(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.get(id)));}
    @GetMapping @PreAuthorize("@rbac.hasPermission(authentication,'APPOINTMENT_SEARCH')") public ResponseEntity<ApiResponse<PageResponse<AppointmentResponse>>> search(@RequestParam(required=false) Long doctorId,@RequestParam(required=false) Long patientId,@RequestParam(required=false) Long clinicId,@RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date,@RequestParam(required=false) AppointmentStatus status,@PageableDefault(size=20,sort="appointmentDate") Pageable p){return ResponseEntity.ok(ApiResponse.success(service.search(doctorId,patientId,clinicId,date,status,p)));}
    @PostMapping("/{id}/cancel") @PreAuthorize("@rbac.hasPermission(authentication,'APPOINTMENT_CANCEL')") public ResponseEntity<ApiResponse<AppointmentResponse>> cancel(@PathVariable Long id,@RequestParam(required=false) String reason){return ResponseEntity.ok(ApiResponse.success(service.cancel(id,reason)));}
    @PostMapping("/{id}/confirm") @PreAuthorize("@rbac.hasPermission(authentication,'APPOINTMENT_CONFIRM')") public ResponseEntity<ApiResponse<AppointmentResponse>> confirm(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.confirm(id)));}
    @PostMapping("/{id}/complete") @PreAuthorize("@rbac.hasPermission(authentication,'APPOINTMENT_COMPLETE')") public ResponseEntity<ApiResponse<AppointmentResponse>> complete(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.complete(id)));}
    @DeleteMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'APPOINTMENT_DELETE')") public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id){service.delete(id); return ResponseEntity.ok(ApiResponse.success("Appointment deleted successfully.",null));}
}

