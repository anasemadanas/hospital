package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.ClinicStatus;
import jakarta.validation.constraints.*;

public record ClinicRequest(@NotBlank @Size(max=50) String clinicCode, @NotBlank @Size(max=180) String clinicName, @NotNull Long departmentId, @Size(max=200) String location, ClinicStatus status) {}

