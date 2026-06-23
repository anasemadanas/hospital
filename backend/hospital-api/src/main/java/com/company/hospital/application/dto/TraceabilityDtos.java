package com.company.hospital.application.dto;
import jakarta.validation.constraints.*;
public final class TraceabilityDtos {private TraceabilityDtos(){}public record RfidTagRequest(Long tenantId,@NotBlank String value,@NotBlank String type,@NotBlank String targetType,@NotNull Long targetId){}public record ScanRequest(@NotBlank String value,@NotBlank String scanType,String location){}public record BarcodeRequest(@NotBlank String value,String targetType,Long targetId){}public record Response(Long id,String value,String targetType,Long targetId,String status){} }
