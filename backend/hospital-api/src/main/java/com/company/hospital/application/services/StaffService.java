package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.StaffRequest;
import com.company.hospital.application.dto.StaffResponse;
import com.company.hospital.domain.enums.EmploymentStatus;
import org.springframework.data.domain.Pageable;

public interface StaffService {

    StaffResponse create(StaffRequest request);

    StaffResponse update(Long id, StaffRequest request);

    StaffResponse getById(Long id);

    PageResponse<StaffResponse> search(String search, EmploymentStatus status, Pageable pageable);

    void softDelete(Long id);
}

