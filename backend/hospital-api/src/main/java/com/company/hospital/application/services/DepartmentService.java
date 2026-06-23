package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.DepartmentRequest;
import com.company.hospital.application.dto.DepartmentResponse;
import com.company.hospital.domain.enums.DepartmentStatus;
import org.springframework.data.domain.Pageable;

public interface DepartmentService {

    DepartmentResponse create(DepartmentRequest request);

    DepartmentResponse update(Long id, DepartmentRequest request);

    DepartmentResponse getById(Long id);

    PageResponse<DepartmentResponse> search(String search, DepartmentStatus status, Pageable pageable);

    void softDelete(Long id);
}

