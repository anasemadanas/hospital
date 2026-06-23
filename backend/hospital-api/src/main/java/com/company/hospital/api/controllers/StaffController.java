package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.ApiResponse;
import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.StaffRequest;
import com.company.hospital.application.dto.StaffResponse;
import com.company.hospital.application.services.StaffService;
import com.company.hospital.domain.enums.EmploymentStatus;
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
@RequestMapping("/api/staff")
public class StaffController {

    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @PostMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'STAFF_CREATE')")
    public ResponseEntity<ApiResponse<StaffResponse>> create(@Valid @RequestBody StaffRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Staff created successfully.", staffService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'STAFF_UPDATE')")
    public ResponseEntity<ApiResponse<StaffResponse>> update(@PathVariable Long id, @Valid @RequestBody StaffRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Staff updated successfully.", staffService.update(id, request)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'STAFF_VIEW')")
    public ResponseEntity<ApiResponse<StaffResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(staffService.getById(id)));
    }

    @GetMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'STAFF_SEARCH')")
    public ResponseEntity<ApiResponse<PageResponse<StaffResponse>>> search(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) EmploymentStatus status,
            @PageableDefault(size = 20, sort = "fullName") Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.success(staffService.search(search, status, pageable)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'STAFF_DELETE')")
    public ResponseEntity<ApiResponse<Void>> softDelete(@PathVariable Long id) {
        staffService.softDelete(id);
        return ResponseEntity.ok(ApiResponse.success("Staff deleted successfully.", null));
    }
}

