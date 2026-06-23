package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.List;

public final class PharmacyDtos { private PharmacyDtos() {}
    public record CategoryRequest(@NotBlank @Size(max=50) String categoryCode, @NotBlank @Size(max=160) String categoryName) {}
    public record UnitRequest(@NotBlank @Size(max=50) String unitCode, @NotBlank @Size(max=120) String unitName) {}
    public record SupplierRequest(@NotBlank @Size(max=50) String supplierCode, @NotBlank @Size(max=180) String supplierName, @Size(max=40) String phoneNumber, @Email @Size(max=160) String email, @Size(max=500) String address) {}
    public record MedicineRequest(@NotBlank @Size(max=60) String medicineCode, @NotBlank @Size(max=220) String medicineName, @NotNull Long categoryId, @NotNull Long unitId, @Size(max=220) String genericName, @Size(max=120) String strength, @NotNull @DecimalMin("0.00") BigDecimal minimumStock, MedicineStatus status) {}
    public record StockRequest(@NotNull Long medicineId, @NotBlank @Size(max=120) String batchNumber, @NotNull @Future LocalDate expiryDate, @NotNull @DecimalMin("0.01") BigDecimal quantity, @Size(max=120) String reference, @Size(max=500) String notes) {}
    public record StockAdjustRequest(@NotNull Long stockId, @NotNull @DecimalMin("0.00") BigDecimal newQuantity, @Size(max=120) String reference, @Size(max=500) String notes) {}
    public record DispenseRequest(@NotNull Long prescriptionId, @Valid @NotEmpty List<DispenseItemRequest> items) {}
    public record DispenseItemRequest(@NotNull Long medicineId, @NotNull Long stockId, @NotNull @DecimalMin("0.01") BigDecimal quantity) {}
    public record SimpleResponse(Long id, String code, String name) {}
    public record MedicineResponse(Long id, String medicineCode, String medicineName, Long categoryId, String categoryName, Long unitId, String unitName, String genericName, String strength, BigDecimal minimumStock, MedicineStatus status) {}
    public record StockResponse(Long id, Long medicineId, String medicineName, String batchNumber, LocalDate expiryDate, BigDecimal quantity) {}
    public record MovementResponse(Long id, Long stockId, Long medicineId, String medicineName, StockMovementType movementType, BigDecimal quantity, Instant movementAt, String reference, String notes) {}
    public record DispenseResponse(Long id, String dispenseOrderNumber, Long prescriptionId, Long patientId, String patientName, DispenseOrderStatus status, Instant dispensedAt, List<DispenseItemResponse> items) {}
    public record DispenseItemResponse(Long id, Long medicineId, String medicineName, Long stockId, BigDecimal quantity) {}
}

