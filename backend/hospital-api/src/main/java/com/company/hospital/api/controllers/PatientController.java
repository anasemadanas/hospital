package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.ApiResponse;
import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.PatientRequest;
import com.company.hospital.application.dto.PatientResponse;
import com.company.hospital.application.dto.PatientSummaryResponse;
import com.company.hospital.application.services.PatientService;
import com.company.hospital.domain.enums.PatientStatus;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'PATIENT_CREATE')")
    public ResponseEntity<ApiResponse<PatientResponse>> create(@Valid @RequestBody PatientRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Patient created successfully.", patientService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'PATIENT_UPDATE')")
    public ResponseEntity<ApiResponse<PatientResponse>> update(@PathVariable Long id, @Valid @RequestBody PatientRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Patient updated successfully.", patientService.update(id, request)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'PATIENT_VIEW')")
    public ResponseEntity<ApiResponse<PatientResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(patientService.getById(id)));
    }

    @GetMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'PATIENT_SEARCH')")
    public ResponseEntity<ApiResponse<PageResponse<PatientSummaryResponse>>> search(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) PatientStatus status,
            @PageableDefault(size = 20, sort = "registrationDate") Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.success(patientService.search(search, status, pageable)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'PATIENT_DELETE')")
    public ResponseEntity<ApiResponse<Void>> softDelete(@PathVariable Long id) {
        patientService.softDelete(id);
        return ResponseEntity.ok(ApiResponse.success("Patient deleted successfully.", null));
    }
}

