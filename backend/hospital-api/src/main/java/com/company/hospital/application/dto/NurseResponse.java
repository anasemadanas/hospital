package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.NurseStatus;
import com.company.hospital.domain.enums.ShiftType;

import java.time.Instant;

public record NurseResponse(
        Long id,
        String nurseNumber,
        Long staffId,
        String staffNumber,
        String fullName,
        String nursingLicenseNumber,
        Long assignedDepartmentId,
        String assignedDepartmentName,
        ShiftType shiftType,
        NurseStatus status,
        Instant createdAt,
        String createdBy,
        Instant updatedAt,
        String updatedBy
) {
}

