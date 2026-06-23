package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.EmploymentStatus;
import com.company.hospital.domain.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record StaffRequest(
        @NotBlank
        @Size(max = 220)
        String fullName,

        @NotBlank
        @Size(max = 80)
        String nationalIdPassportNumber,

        @NotNull
        Gender gender,

        @NotNull
        @Past
        LocalDate dateOfBirth,

        @NotBlank
        @Size(max = 40)
        String phoneNumber,

        @Email
        @Size(max = 160)
        String email,

        @Size(max = 500)
        String address,

        @NotNull
        @PastOrPresent
        LocalDate hireDate,

        EmploymentStatus employmentStatus,

        @NotNull
        Long departmentId,

        @NotBlank
        @Size(max = 160)
        String jobTitle
) {
}

