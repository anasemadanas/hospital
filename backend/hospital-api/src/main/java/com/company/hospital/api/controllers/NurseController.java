package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.ApiResponse;
import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.NurseRequest;
import com.company.hospital.application.dto.NurseResponse;
import com.company.hospital.application.dto.NurseUpdateRequest;
import com.company.hospital.application.services.NurseService;
import com.company.hospital.domain.enums.NurseStatus;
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
@RequestMapping("/api/nurses")
public class NurseController {

    private final NurseService nurseService;

    public NurseController(NurseService nurseService) {
        this.nurseService = nurseService;
    }

    @PostMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'NURSE_CREATE')")
    public ResponseEntity<ApiResponse<NurseResponse>> create(@Valid @RequestBody NurseRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Nurse profile created successfully.", nurseService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'NURSE_UPDATE')")
    public ResponseEntity<ApiResponse<NurseResponse>> update(@PathVariable Long id, @Valid @RequestBody NurseUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Nurse profile updated successfully.", nurseService.update(id, request)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'NURSE_VIEW')")
    public ResponseEntity<ApiResponse<NurseResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(nurseService.getById(id)));
    }

    @GetMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'NURSE_SEARCH')")
    public ResponseEntity<ApiResponse<PageResponse<NurseResponse>>> search(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) NurseStatus status,
            @PageableDefault(size = 20, sort = "nurseNumber") Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.success(nurseService.search(search, status, pageable)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'NURSE_DELETE')")
    public ResponseEntity<ApiResponse<Void>> softDelete(@PathVariable Long id) {
        nurseService.softDelete(id);
        return ResponseEntity.ok(ApiResponse.success("Nurse profile deleted successfully.", null));
    }
}

