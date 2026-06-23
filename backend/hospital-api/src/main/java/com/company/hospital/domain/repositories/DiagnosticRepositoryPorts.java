package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.*;
import com.company.hospital.domain.enums.*;
import org.springframework.data.domain.*;
import java.time.LocalDate;
import java.util.Optional;

public final class DiagnosticRepositoryPorts { private DiagnosticRepositoryPorts() {}
    public interface LabTestRepositoryPort { LabTest save(LabTest e); Optional<LabTest> findActiveById(Long id); Page<LabTest> search(String q, Pageable p); boolean existsByCode(String code, Long excludedId); }
    public interface LabOrderRepositoryPort { LabOrder save(LabOrder e); Optional<LabOrder> findActiveById(Long id); Page<LabOrder> search(Long patientId,Long doctorId,LocalDate date,LabOrderStatus status,Pageable p); Long nextLabOrderNumberSequenceValue(); }
    public interface LabOrderItemRepositoryPort { Optional<LabOrderItem> findActiveById(Long id); }
    public interface LabSampleRepositoryPort { LabSample save(LabSample e); Optional<LabSample> findActiveById(Long id); Long nextSampleNumberSequenceValue(); }
    public interface LabResultRepositoryPort { LabResult save(LabResult e); Optional<LabResult> findActiveById(Long id); }
    public interface RadiologyExamRepositoryPort { RadiologyExam save(RadiologyExam e); Optional<RadiologyExam> findActiveById(Long id); Page<RadiologyExam> search(String q, Pageable p); boolean existsByCode(String code, Long excludedId); }
    public interface RadiologyOrderRepositoryPort { RadiologyOrder save(RadiologyOrder e); Optional<RadiologyOrder> findActiveById(Long id); Page<RadiologyOrder> search(Long patientId,Long doctorId,LocalDate date,RadiologyOrderStatus status,Pageable p); Long nextRadiologyOrderNumberSequenceValue(); }
    public interface RadiologyResultRepositoryPort { RadiologyResult save(RadiologyResult e); Optional<RadiologyResult> findActiveById(Long id); }
}

