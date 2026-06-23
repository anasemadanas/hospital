package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.List;

public final class DiagnosticDtos { private DiagnosticDtos() {}
    public record LabTestRequest(@NotBlank @Size(max=60) String testCode,@NotBlank @Size(max=220) String testName,@Size(max=120) String sampleType,@Size(max=200) String referenceRange,BigDecimal price,boolean active){}
    public record LabTestResponse(Long id,String testCode,String testName,String sampleType,String referenceRange,BigDecimal price,boolean active){}
    public record LabOrderRequest(@NotNull Long patientId,@NotNull Long doctorId,Long visitId,@Valid @NotEmpty List<Long> labTestIds){}
    public record LabOrderResponse(Long id,String labOrderNumber,Long patientId,String patientName,Long doctorId,String doctorName,LocalDate orderDate,LabOrderStatus status,List<LabOrderItemResponse> items){}
    public record LabOrderItemResponse(Long id,Long labTestId,String testName){}
    public record LabSampleRequest(@NotNull Long labOrderId,@Size(max=120) String sampleType){}
    public record LabSampleResponse(Long id,Long labOrderId,String sampleNumber,String sampleType,Instant collectedAt){}
    public record LabResultRequest(@NotNull Long labOrderItemId,@NotNull Long labSampleId,@NotBlank @Size(max=1000) String resultValue,@Size(max=1000) String resultNotes){}
    public record LabResultResponse(Long id,Long labOrderItemId,Long labSampleId,String resultValue,String resultNotes,LabResultStatus status,Instant recordedAt,Instant approvedAt){}
    public record RadiologyExamRequest(@NotBlank @Size(max=60) String examCode,@NotBlank @Size(max=220) String examName,@NotBlank @Size(max=80) String modality,BigDecimal price,boolean active){}
    public record RadiologyExamResponse(Long id,String examCode,String examName,String modality,BigDecimal price,boolean active){}
    public record RadiologyOrderRequest(@NotNull Long patientId,@NotNull Long doctorId,Long visitId,@NotNull Long examId,@Size(max=1000) String clinicalNotes){}
    public record RadiologyOrderResponse(Long id,String radiologyOrderNumber,Long patientId,String patientName,Long doctorId,String doctorName,Long examId,String examName,LocalDate orderDate,RadiologyOrderStatus status,String clinicalNotes){}
    public record ImageReferenceRequest(@NotBlank @Size(max=60) String referenceType,@NotBlank @Size(max=500) String externalReference,@Size(max=500) String description){}
    public record RadiologyResultRequest(@NotNull Long radiologyOrderId,@NotBlank @Size(max=4000) String reportText,@Size(max=2000) String impression,@Valid List<ImageReferenceRequest> imageReferences){}
    public record RadiologyResultResponse(Long id,Long radiologyOrderId,String reportText,String impression,RadiologyResultStatus status,Instant recordedAt,Instant approvedAt,List<ImageReferenceResponse> imageReferences){}
    public record ImageReferenceResponse(Long id,String referenceType,String externalReference,String description){}
}

