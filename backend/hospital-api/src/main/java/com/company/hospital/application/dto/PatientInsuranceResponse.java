package com.company.hospital.application.dto;

import java.time.LocalDate;

public record PatientInsuranceResponse(
        Long id,
        String insuranceProvider,
        String policyNumber,
        String memberNumber,
        LocalDate validFrom,
        LocalDate validTo,
        boolean primaryInsurance
) {
}

