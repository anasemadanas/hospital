package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.*;
import com.company.hospital.domain.enums.AppointmentStatus;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

public interface AppointmentService { AppointmentResponse create(AppointmentRequest r); AppointmentResponse update(Long id, AppointmentRequest r); AppointmentResponse get(Long id); PageResponse<AppointmentResponse> search(Long doctorId, Long patientId, Long clinicId, LocalDate date, AppointmentStatus status, Pageable p); AppointmentResponse cancel(Long id, String reason); AppointmentResponse confirm(Long id); AppointmentResponse complete(Long id); void delete(Long id); }

