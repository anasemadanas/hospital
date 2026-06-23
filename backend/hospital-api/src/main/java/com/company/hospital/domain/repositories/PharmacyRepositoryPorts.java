package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.*;
import org.springframework.data.domain.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public final class PharmacyRepositoryPorts { private PharmacyRepositoryPorts() {}
    public interface MedicineCategoryRepositoryPort { MedicineCategory save(MedicineCategory e); Optional<MedicineCategory> findActiveById(Long id); Page<MedicineCategory> search(String q, Pageable p); boolean existsByCode(String code, Long excludedId); }
    public interface MedicineUnitRepositoryPort { MedicineUnit save(MedicineUnit e); Optional<MedicineUnit> findActiveById(Long id); Page<MedicineUnit> search(String q, Pageable p); boolean existsByCode(String code, Long excludedId); }
    public interface SupplierRepositoryPort { Supplier save(Supplier e); Optional<Supplier> findActiveById(Long id); Page<Supplier> search(String q, Pageable p); boolean existsByCode(String code, Long excludedId); }
    public interface MedicineRepositoryPort { Medicine save(Medicine e); Optional<Medicine> findActiveById(Long id); Page<Medicine> search(String q, Pageable p); boolean existsByCode(String code, Long excludedId); }
    public interface PharmacyStockRepositoryPort { PharmacyStock save(PharmacyStock e); Optional<PharmacyStock> findActiveById(Long id); Optional<PharmacyStock> findBatch(Long medicineId, String batchNumber, LocalDate expiryDate); Page<PharmacyStock> search(Long medicineId, Pageable p); BigDecimal totalQuantity(Long medicineId); }
    public interface PharmacyStockMovementRepositoryPort { PharmacyStockMovement save(PharmacyStockMovement e); Page<PharmacyStockMovement> search(Long medicineId, Pageable p); }
    public interface DispenseOrderRepositoryPort { DispenseOrder save(DispenseOrder e); Optional<DispenseOrder> findActiveById(Long id); Page<DispenseOrder> search(Long patientId, Pageable p); Long nextDispenseOrderNumberSequenceValue(); }
    public interface PharmacyLowStockAlertRepositoryPort { PharmacyLowStockAlert save(PharmacyLowStockAlert e); }
}

