package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.EmploymentStatus;
import com.company.hospital.domain.enums.Gender;

import java.time.Instant;
import java.time.LocalDate;

public record StaffResponse(
        Long id,
        String staffNumber,
        String fullName,
        String nationalIdPassportNumber,
        Gender gender,
        LocalDate dateOfBirth,
        String phoneNumber,
        String email,
        String address,
        LocalDate hireDate,
        EmploymentStatus employmentStatus,
        Long departmentId,
        String departmentName,
        String jobTitle,
        Instant createdAt,
        String createdBy,
        Instant updatedAt,
        String updatedBy
) {
}

