package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.PharmacyDtos.*;
import org.springframework.data.domain.Pageable;

public interface PharmacyService {
    SimpleResponse createCategory(CategoryRequest r); SimpleResponse updateCategory(Long id, CategoryRequest r); PageResponse<SimpleResponse> searchCategories(String q, Pageable p);
    SimpleResponse createUnit(UnitRequest r); SimpleResponse updateUnit(Long id, UnitRequest r); PageResponse<SimpleResponse> searchUnits(String q, Pageable p);
    SimpleResponse createSupplier(SupplierRequest r); SimpleResponse updateSupplier(Long id, SupplierRequest r); PageResponse<SimpleResponse> searchSuppliers(String q, Pageable p);
    MedicineResponse createMedicine(MedicineRequest r); MedicineResponse updateMedicine(Long id, MedicineRequest r); MedicineResponse getMedicine(Long id); PageResponse<MedicineResponse> searchMedicines(String q, Pageable p);
    StockResponse addStock(StockRequest r); StockResponse adjustStock(StockAdjustRequest r); PageResponse<StockResponse> searchStock(Long medicineId, Pageable p); PageResponse<MovementResponse> searchMovements(Long medicineId, Pageable p);
    DispenseResponse createDispenseOrder(DispenseRequest r); DispenseResponse getDispenseOrder(Long id); PageResponse<DispenseResponse> searchDispenseOrders(Long patientId, Pageable p);
}

