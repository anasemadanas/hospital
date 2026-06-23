package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.*;
import org.springframework.data.domain.*;
import java.time.LocalDate;
import java.util.Optional;

public final class EmrRepositoryPorts {
    private EmrRepositoryPorts() {}
    public interface MedicalRecordRepositoryPort { MedicalRecord save(MedicalRecord r); Optional<MedicalRecord> findByPatientIdAndDeletedFalse(Long patientId); Optional<MedicalRecord> findActiveById(Long id); Long nextRecordNumberSequenceValue(); }
    public interface VisitRepositoryPort { Visit save(Visit v); Optional<Visit> findActiveById(Long id); Page<Visit> search(Long patientId, Long doctorId, LocalDate date, Long departmentId, Pageable p); Long nextVisitNumberSequenceValue(); }
    public interface DiagnosisRepositoryPort { Diagnosis save(Diagnosis d); }
    public interface DoctorNoteRepositoryPort { DoctorNote save(DoctorNote n); }
    public interface VitalSignsRepositoryPort { VitalSigns save(VitalSigns v); }
    public interface AllergyRepositoryPort { Allergy save(Allergy a); }
    public interface PatientMedicalHistoryRepositoryPort { PatientMedicalHistory save(PatientMedicalHistory h); }
    public interface PrescriptionRepositoryPort { Prescription save(Prescription p); Optional<Prescription> findActiveById(Long id); Long nextPrescriptionNumberSequenceValue(); }
}

