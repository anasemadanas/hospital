package com.company.hospital.application.dto;
import jakarta.validation.constraints.*;import java.time.*;import java.util.*;
public final class HealthcareIntegrationDtos {private HealthcareIntegrationDtos(){}
 public record DicomStudyRequest(Long patientId,Long radiologyOrderId,@NotBlank @Size(max=160)String studyUid,@Size(max=100)String accessionNumber,@Size(max=120)String patientIdentity,@Size(max=32)String modality,@Size(max=500)String studyDescription,Instant studyDateTime,@PositiveOrZero Integer seriesCount,@PositiveOrZero Integer instanceCount,@NotBlank @Size(max=1000)String pacsReference){}
 public record Hl7SendRequest(@NotBlank @Pattern(regexp="(ADT|ORM|ORU|SIU)\\^[A-Z0-9_]+")String messageType,@NotBlank @Size(max=120)String controlId,@NotBlank @Size(max=120)String sendingApplication,@NotBlank @Size(max=120)String receivingApplication,@NotBlank String payload,@NotBlank @Size(max=1000)String payloadReference){}
 public record FhirUpsertRequest(@NotBlank String resourceType,@NotNull Map<String,Object> resource,@NotBlank @Size(max=1000)String payloadReference){}
 public record IntegrationResponse(Long id,String standard,String type,String correlationId,String status,int attempts,String detail){}
 public record DicomStudyResponse(Long id,String studyUid,String accessionNumber,String modality,String description,Instant studyDateTime,Integer seriesCount,Integer instanceCount,String pacsReference,String status){}
}
