package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.DiagnosticDtos.*;
import com.company.hospital.domain.enums.*;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

public interface DiagnosticService {
    LabTestResponse createLabTest(LabTestRequest r); LabTestResponse updateLabTest(Long id, LabTestRequest r); PageResponse<LabTestResponse> searchLabTests(String q, Pageable p);
    LabOrderResponse createLabOrder(LabOrderRequest r); LabOrderResponse getLabOrder(Long id); PageResponse<LabOrderResponse> searchLabOrders(Long patientId,Long doctorId, LocalDate date, LabOrderStatus status, Pageable p);
    LabSampleResponse collectSample(LabSampleRequest r); LabResultResponse recordLabResult(LabResultRequest r); LabResultResponse approveLabResult(Long id);
    RadiologyExamResponse createRadiologyExam(RadiologyExamRequest r); RadiologyExamResponse updateRadiologyExam(Long id, RadiologyExamRequest r); PageResponse<RadiologyExamResponse> searchRadiologyExams(String q, Pageable p);
    RadiologyOrderResponse createRadiologyOrder(RadiologyOrderRequest r); RadiologyOrderResponse getRadiologyOrder(Long id); PageResponse<RadiologyOrderResponse> searchRadiologyOrders(Long patientId,Long doctorId, LocalDate date, RadiologyOrderStatus status, Pageable p);
    RadiologyResultResponse recordRadiologyResult(RadiologyResultRequest r); RadiologyResultResponse approveRadiologyResult(Long id);
}

