package com.company.hospital.application.dto;

import jakarta.validation.constraints.*;
import java.time.*;

public final class BloodBankDtos {
    private BloodBankDtos() {}

    public record DonorRequest(@NotBlank @Size(max = 80) String donorCode, @NotBlank @Size(max = 220) String fullName, @NotBlank @Size(max = 20) String bloodGroup, @Size(max = 40) String phoneNumber, @Size(max = 160) String emailAddress, LocalDate lastDonationDate, @Size(max = 40) String eligibilityStatus, @Size(max = 1000) String notes) {}
    public record DonorResponse(Long id, String donorCode, String fullName, String bloodGroup, String phoneNumber, String emailAddress, LocalDate lastDonationDate, String eligibilityStatus, String notes) {}

    public record UnitRequest(@NotBlank @Size(max = 80) String unitNumber, @NotBlank @Size(max = 20) String bloodGroup, @NotBlank @Size(max = 60) String componentType, Long donorId, String donorCode, LocalDate collectedAt, @NotNull @Future LocalDate expiryDate, @Size(max = 200) String storageLocation, @Size(max = 30) String status) {}
    public record UnitResponse(Long id, String unitNumber, Long donorId, String donorCode, String bloodGroup, String componentType, LocalDate collectedAt, LocalDate expiryDate, String storageLocation, String status, String compatibilityStatus, boolean expired) {}

    public record RequestRequest(@NotNull Long patientId, @NotBlank @Size(max = 220) String requestedBy, @NotBlank @Size(max = 20) String requestedBloodGroup, @NotBlank @Size(max = 60) String componentType, @NotNull @Min(1) Integer unitsRequested, @Size(max = 30) String priority, LocalDate neededBy, @Size(max = 1000) String notes, @Size(max = 30) String status) {}
    public record RequestResponse(Long id, String requestNumber, Long patientId, String requestedBy, String requestedBloodGroup, String componentType, Integer unitsRequested, Integer unitsFulfilled, String priority, String status, Instant requestedAt, LocalDate neededBy, String compatibilityStatus, String notes) {}

    public record CrossMatchRequest(@NotNull Long unitId, @NotBlank @Size(max = 60) String method, @Size(max = 1000) String notes) {}
    public record CompatibilityResponse(Long requestId, Long unitId, String requestedBloodGroup, String unitBloodGroup, boolean compatible, String reason) {}
    public record CrossMatchResponse(Long id, Long requestId, Long unitId, String method, String result, String status, Instant performedAt, String notes) {}

    public record TransfusionRequest(@NotNull Long unitId, @NotBlank @Size(max = 220) String performer, @Size(max = 1000) String notes) {}
    public record TransfusionResponse(Long id, String transfusionNumber, Long requestId, Long unitId, Long patientId, String status, String compatibilityStatus, String crossmatchStatus, Instant scheduledAt, Instant startedAt, Instant completedAt, String performer, String notes) {}
}
