package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.NurseRequest;
import com.company.hospital.application.dto.NurseResponse;
import com.company.hospital.application.dto.NurseUpdateRequest;
import com.company.hospital.domain.enums.NurseStatus;
import org.springframework.data.domain.Pageable;

public interface NurseService {

    NurseResponse create(NurseRequest request);

    NurseResponse update(Long id, NurseUpdateRequest request);

    NurseResponse getById(Long id);

    PageResponse<NurseResponse> search(String search, NurseStatus status, Pageable pageable);

    void softDelete(Long id);
}

