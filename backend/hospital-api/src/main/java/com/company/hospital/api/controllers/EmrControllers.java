package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.*;
import com.company.hospital.application.dto.EmrDtos.*;
import com.company.hospital.application.services.EmrService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

public final class EmrControllers { private EmrControllers() {}
    @RestController @RequestMapping("/api/medical-records")
    public static class MedicalRecordController {
        private final EmrService service; public MedicalRecordController(EmrService service){this.service=service;}
        @GetMapping("/{patientId}") @PreAuthorize("@rbac.hasPermission(authentication,'EMR_VIEW')")
        public ResponseEntity<ApiResponse<MedicalRecordResponse>> get(@PathVariable Long patientId){return ResponseEntity.ok(ApiResponse.success(service.getPatientRecord(patientId)));}
        @PostMapping("/history") @PreAuthorize("@rbac.hasPermission(authentication,'MEDICAL_HISTORY_CREATE')")
        public ResponseEntity<ApiResponse<MedicalHistoryResponse>> addHistory(@Valid @RequestBody MedicalHistoryRequest r){return ResponseEntity.ok(ApiResponse.success(service.addMedicalHistory(r)));}
    }
    @RestController @RequestMapping("/api/visits")
    public static class VisitController {
        private final EmrService service; public VisitController(EmrService service){this.service=service;}
        @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'VISIT_CREATE')") public ResponseEntity<ApiResponse<VisitResponse>> create(@Valid @RequestBody VisitRequest r){return ResponseEntity.ok(ApiResponse.success(service.createVisit(r)));}
        @GetMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'VISIT_VIEW')") public ResponseEntity<ApiResponse<VisitResponse>> get(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.getVisit(id)));}
        @GetMapping @PreAuthorize("@rbac.hasPermission(authentication,'VISIT_SEARCH')") public ResponseEntity<ApiResponse<PageResponse<VisitResponse>>> search(@RequestParam(required=false) Long patientId,@RequestParam(required=false) Long doctorId,@RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date,@RequestParam(required=false) Long departmentId,@PageableDefault(size=20,sort="visitDate") Pageable p){return ResponseEntity.ok(ApiResponse.success(service.searchVisits(patientId,doctorId,date,departmentId,p)));}
    }
    @RestController @RequestMapping("/api/diagnoses")
    public static class DiagnosisController {
        private final EmrService service; public DiagnosisController(EmrService service){this.service=service;}
        @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'DIAGNOSIS_CREATE')") public ResponseEntity<ApiResponse<DiagnosisResponse>> add(@Valid @RequestBody DiagnosisRequest r){return ResponseEntity.ok(ApiResponse.success(service.addDiagnosis(r)));}
    }
    @RestController @RequestMapping("/api/doctor-notes")
    public static class DoctorNoteController {
        private final EmrService service; public DoctorNoteController(EmrService service){this.service=service;}
        @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'DOCTOR_NOTE_CREATE')") public ResponseEntity<ApiResponse<DoctorNoteResponse>> add(@Valid @RequestBody DoctorNoteRequest r){return ResponseEntity.ok(ApiResponse.success(service.addDoctorNote(r)));}
    }
    @RestController @RequestMapping("/api/vital-signs")
    public static class VitalSignsController {
        private final EmrService service; public VitalSignsController(EmrService service){this.service=service;}
        @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'VITAL_SIGNS_RECORD')") public ResponseEntity<ApiResponse<VitalSignsResponse>> add(@Valid @RequestBody VitalSignsRequest r){return ResponseEntity.ok(ApiResponse.success(service.recordVitalSigns(r)));}
    }
    @RestController @RequestMapping("/api/allergies")
    public static class AllergyController {
        private final EmrService service; public AllergyController(EmrService service){this.service=service;}
        @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'ALLERGY_CREATE')") public ResponseEntity<ApiResponse<AllergyResponse>> add(@Valid @RequestBody AllergyRequest r){return ResponseEntity.ok(ApiResponse.success(service.addAllergy(r)));}
    }
    @RestController @RequestMapping("/api/prescriptions")
    public static class PrescriptionController {
        private final EmrService service; public PrescriptionController(EmrService service){this.service=service;}
        @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'PRESCRIPTION_CREATE')") public ResponseEntity<ApiResponse<PrescriptionResponse>> create(@Valid @RequestBody PrescriptionRequest r){return ResponseEntity.ok(ApiResponse.success(service.createPrescription(r)));}
    }
}
