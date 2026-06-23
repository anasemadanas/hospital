package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.ClinicStatus;

public record ClinicResponse(Long id, String clinicCode, String clinicName, Long departmentId, String departmentName, String location, ClinicStatus status) {}

