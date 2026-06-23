package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.ApiResponse;
import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.DepartmentRequest;
import com.company.hospital.application.dto.DepartmentResponse;
import com.company.hospital.application.services.DepartmentService;
import com.company.hospital.domain.enums.DepartmentStatus;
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
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'DEPARTMENT_CREATE')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> create(@Valid @RequestBody DepartmentRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Department created successfully.", departmentService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'DEPARTMENT_UPDATE')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> update(@PathVariable Long id, @Valid @RequestBody DepartmentRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Department updated successfully.", departmentService.update(id, request)));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'DEPARTMENT_VIEW')")
    public ResponseEntity<ApiResponse<DepartmentResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(departmentService.getById(id)));
    }

    @GetMapping
    @PreAuthorize("@rbac.hasPermission(authentication, 'DEPARTMENT_SEARCH')")
    public ResponseEntity<ApiResponse<PageResponse<DepartmentResponse>>> search(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) DepartmentStatus status,
            @PageableDefault(size = 20, sort = "departmentName") Pageable pageable
    ) {
        return ResponseEntity.ok(ApiResponse.success(departmentService.search(search, status, pageable)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@rbac.hasPermission(authentication, 'DEPARTMENT_DELETE')")
    public ResponseEntity<ApiResponse<Void>> softDelete(@PathVariable Long id) {
        departmentService.softDelete(id);
        return ResponseEntity.ok(ApiResponse.success("Department deleted successfully.", null));
    }
}

