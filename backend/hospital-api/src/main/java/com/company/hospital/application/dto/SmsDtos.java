package com.company.hospital.application.dto;
import jakarta.validation.constraints.*; import java.time.Instant;
public final class SmsDtos {private SmsDtos(){} public record TemplateRequest(@NotBlank String code,@NotBlank String name,@NotBlank String body){} public record MessageRequest(Long branchId,@NotBlank String recipient,@NotBlank String body,Instant scheduledAt){} public record TestRequest(@NotBlank String recipient,@NotBlank String body){} public record Response(Long id,String recipient,String status,int retryCount,String providerMessageId){} }
