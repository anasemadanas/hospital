package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.NurseStatus;
import com.company.hospital.domain.enums.ShiftType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NurseUpdateRequest(
        @NotBlank
        @Size(max = 120)
        String nursingLicenseNumber,

        @NotNull
        Long assignedDepartmentId,

        @NotNull
        ShiftType shiftType,

        NurseStatus status
) {
}

