package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.DoctorRequest;
import com.company.hospital.application.dto.DoctorResponse;
import com.company.hospital.application.dto.DoctorUpdateRequest;
import com.company.hospital.domain.enums.DoctorStatus;
import org.springframework.data.domain.Pageable;

public interface DoctorService {

    DoctorResponse create(DoctorRequest request);

    DoctorResponse update(Long id, DoctorUpdateRequest request);

    DoctorResponse getById(Long id);

    PageResponse<DoctorResponse> search(String search, DoctorStatus status, Pageable pageable);

    void softDelete(Long id);
}

