package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.DepartmentStatus;
import com.company.hospital.domain.enums.DepartmentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DepartmentRequest(
        @NotBlank
        @Size(max = 50)
        String departmentCode,

        @NotBlank
        @Size(max = 180)
        String departmentName,

        @NotNull
        DepartmentType departmentType,

        Long parentDepartmentId,

        @Size(max = 200)
        String location,

        DepartmentStatus status
) {
}

