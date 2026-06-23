package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.*;
import com.company.hospital.application.dto.PortalDtos.*;
import com.company.hospital.application.services.PortalService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class PortalController {
 private final PortalService service; public PortalController(PortalService service){this.service=service;}
 @PostMapping("/api/portal-links") @PreAuthorize("@rbac.hasPermission(authentication,'PLATFORM_MANAGE')")
 public ResponseEntity<ApiResponse<PortalLinkResponse>> link(@Valid @RequestBody PortalLinkRequest request){return ResponseEntity.ok(ApiResponse.success(service.link(request)));}

 @GetMapping("/api/patient-portal/appointments") @PreAuthorize("@rbac.hasPermission(authentication,'PATIENT_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> appointments(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.patientAppointments(a.getName(),p));}
 @GetMapping("/api/patient-portal/lab-results") @PreAuthorize("@rbac.hasPermission(authentication,'PATIENT_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> lab(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.patientLabResults(a.getName(),p));}
 @GetMapping("/api/patient-portal/radiology-reports") @PreAuthorize("@rbac.hasPermission(authentication,'PATIENT_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> radiology(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.patientRadiologyResults(a.getName(),p));}
 @GetMapping("/api/patient-portal/prescriptions") @PreAuthorize("@rbac.hasPermission(authentication,'PATIENT_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> prescriptions(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.patientPrescriptions(a.getName(),p));}
 @GetMapping("/api/patient-portal/billing") @PreAuthorize("@rbac.hasPermission(authentication,'PATIENT_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> billing(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.patientBilling(a.getName(),p));}
 @GetMapping("/api/patient-portal/notifications") @PreAuthorize("@rbac.hasPermission(authentication,'PATIENT_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> notifications(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.patientNotifications(a.getName(),p));}

 @GetMapping("/api/doctor-portal/schedule") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> schedule(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.doctorSchedule(a.getName(),p));}
 @GetMapping("/api/doctor-portal/patients") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> patients(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.doctorPatients(a.getName(),p));}
 @GetMapping("/api/doctor-portal/visits") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> visits(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.doctorVisits(a.getName(),p));}
 @GetMapping("/api/doctor-portal/medical-records") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> records(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.doctorRecords(a.getName(),p));}
 @GetMapping("/api/doctor-portal/lab-orders") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> labOrders(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.doctorLabOrders(a.getName(),p));}
 @GetMapping("/api/doctor-portal/radiology-orders") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> radiologyOrders(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.doctorRadiologyOrders(a.getName(),p));}
 @GetMapping("/api/doctor-portal/prescriptions") @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_PORTAL_ACCESS')")
 public ResponseEntity<ApiResponse<PageResponse<PortalItem>>> doctorPrescriptions(Authentication a,@PageableDefault(size=20) Pageable p){return ok(service.doctorPrescriptions(a.getName(),p));}
 private ResponseEntity<ApiResponse<PageResponse<PortalItem>>> ok(PageResponse<PortalItem> data){return ResponseEntity.ok(ApiResponse.success(data));}
}
