package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.*;
import com.company.hospital.domain.enums.ClinicStatus;
import org.springframework.data.domain.Pageable;

public interface ClinicService { ClinicResponse create(ClinicRequest r); ClinicResponse update(Long id, ClinicRequest r); ClinicResponse get(Long id); PageResponse<ClinicResponse> search(String q, ClinicStatus s, Pageable p); void delete(Long id); }

