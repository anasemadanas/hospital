package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.*;
import org.springframework.data.domain.Pageable;

public interface DoctorScheduleService { DoctorScheduleResponse create(DoctorScheduleRequest r); DoctorScheduleResponse update(Long id, DoctorScheduleRequest r); DoctorScheduleResponse get(Long id); PageResponse<DoctorScheduleResponse> search(Long doctorId, Long clinicId, Pageable p); void delete(Long id); }

