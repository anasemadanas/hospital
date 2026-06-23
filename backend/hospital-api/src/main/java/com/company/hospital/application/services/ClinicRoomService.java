package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.*;
import com.company.hospital.domain.enums.ClinicRoomStatus;
import org.springframework.data.domain.Pageable;

public interface ClinicRoomService { ClinicRoomResponse create(ClinicRoomRequest r); ClinicRoomResponse update(Long id, ClinicRoomRequest r); ClinicRoomResponse get(Long id); PageResponse<ClinicRoomResponse> search(String q, ClinicRoomStatus s, Pageable p); void delete(Long id); }

