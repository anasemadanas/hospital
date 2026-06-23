package com.company.hospital.application.dto;
import jakarta.validation.constraints.*;
public final class PortalDtos { private PortalDtos() {}
 public record PortalLinkRequest(@NotBlank String username, Long patientId, Long doctorId) {}
 public record PortalItem(Long id,String reference,String title,String status,String occurredAt) {}
 public record PortalLinkResponse(Long id,String username,Long patientId,Long doctorId) {}
}
