package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.DepartmentStatus;
import com.company.hospital.domain.enums.DepartmentType;

import java.time.Instant;

public record DepartmentResponse(
        Long id,
        String departmentCode,
        String departmentName,
        DepartmentType departmentType,
        Long parentDepartmentId,
        String parentDepartmentName,
        String location,
        DepartmentStatus status,
        Instant createdAt,
        String createdBy,
        Instant updatedAt,
        String updatedBy
) {
}

