package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.PatientRequest;
import com.company.hospital.application.dto.PatientResponse;
import com.company.hospital.application.dto.PatientSummaryResponse;
import com.company.hospital.domain.enums.PatientStatus;
import org.springframework.data.domain.Pageable;

public interface PatientService {

    PatientResponse create(PatientRequest request);

    PatientResponse update(Long id, PatientRequest request);

    PatientResponse getById(Long id);

    PageResponse<PatientSummaryResponse> search(String search, PatientStatus status, Pageable pageable);

    void softDelete(Long id);
}

