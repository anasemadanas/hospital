package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.ApiResponse;
import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.DoctorRequest;
import com.company.hospital.application.dto.DoctorResponse;
import com.company.hospital.application.dto.DoctorUpdateRequest;
import com.company.hospital.application.services.DoctorService;
import com.company.hospital.domain.enums.DoctorStatus;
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
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'DOCTOR_CREATE')")
    public ResponseEntity<ApiResponse<DoctorResponse>> create(@Valid @RequestBody DoctorRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Doctor profile created successfully.", doctorService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'DOCTOR_UPDATE')")
    public ResponseEntity<ApiResponse<DoctorResponse>> update(@PathVariable Long id, @Valid @RequestBody DoctorUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Doctor profile updated successfully.", doctorService.update(id, request)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'DOCTOR_VIEW')")
    public ResponseEntity<ApiResponse<DoctorResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(doctorService.getById(id)));
    }

    @GetMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'DOCTOR_SEARCH')")
    public ResponseEntity<ApiResponse<PageResponse<DoctorResponse>>> search(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) DoctorStatus status,
            @PageableDefault(size = 20, sort = "doctorNumber") Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.success(doctorService.search(search, status, pageable)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'DOCTOR_DELETE')")
    public ResponseEntity<ApiResponse<Void>> softDelete(@PathVariable Long id) {
        doctorService.softDelete(id);
        return ResponseEntity.ok(ApiResponse.success("Doctor profile deleted successfully.", null));
    }
}

