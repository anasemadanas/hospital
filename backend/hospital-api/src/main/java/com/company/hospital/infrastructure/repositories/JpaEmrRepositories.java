package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.*;
import com.company.hospital.domain.repositories.EmrRepositoryPorts.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.Optional;

public final class JpaEmrRepositories { private JpaEmrRepositories() {}
    @Repository public interface JpaMedicalRecordRepository extends JpaRepository<MedicalRecord,Long>, MedicalRecordRepositoryPort {
        Optional<MedicalRecord> findByPatientIdAndDeletedFalse(Long patientId);
        @Query("select r from MedicalRecord r where r.id=:id and r.deleted=false") Optional<MedicalRecord> findActiveById(@Param("id") Long id);
        @Query(value="SELECT MEDICAL_RECORD_NUMBER_SEQ.NEXTVAL FROM DUAL", nativeQuery=true) Long nextRecordNumberSequenceValue();
    }
    @Repository public interface JpaVisitRepository extends JpaRepository<Visit,Long>, VisitRepositoryPort {
        @Query("select v from Visit v where v.id=:id and v.deleted=false") Optional<Visit> findActiveById(@Param("id") Long id);
        @Query("select v from Visit v where v.deleted=false and (:patientId is null or v.patient.id=:patientId) and (:doctorId is null or v.doctor.id=:doctorId) and (:date is null or v.visitDate=:date) and (:departmentId is null or v.department.id=:departmentId)")
        Page<Visit> search(@Param("patientId") Long patientId,@Param("doctorId") Long doctorId,@Param("date") LocalDate date,@Param("departmentId") Long departmentId, Pageable p);
        @Query(value="SELECT VISIT_NUMBER_SEQ.NEXTVAL FROM DUAL", nativeQuery=true) Long nextVisitNumberSequenceValue();
    }
    @Repository public interface JpaDiagnosisRepository extends JpaRepository<Diagnosis,Long>, DiagnosisRepositoryPort {}
    @Repository public interface JpaDoctorNoteRepository extends JpaRepository<DoctorNote,Long>, DoctorNoteRepositoryPort {}
    @Repository public interface JpaVitalSignsRepository extends JpaRepository<VitalSigns,Long>, VitalSignsRepositoryPort {}
    @Repository public interface JpaAllergyRepository extends JpaRepository<Allergy,Long>, AllergyRepositoryPort {}
    @Repository public interface JpaPatientMedicalHistoryRepository extends JpaRepository<PatientMedicalHistory,Long>, PatientMedicalHistoryRepositoryPort {}
    @Repository public interface JpaPrescriptionRepository extends JpaRepository<Prescription,Long>, PrescriptionRepositoryPort {
        @Query("select p from Prescription p where p.id=:id and p.deleted=false") Optional<Prescription> findActiveById(@Param("id") Long id);
        @Query("select p from Prescription p where p.deleted=false and (:patientId is null or p.patient.id=:patientId) and (:doctorId is null or p.doctor.id=:doctorId) order by p.issuedAt desc") Page<Prescription> search(@Param("patientId") Long patientId,@Param("doctorId") Long doctorId,Pageable p);
        @Query(value="SELECT PRESCRIPTION_NUMBER_SEQ.NEXTVAL FROM DUAL", nativeQuery=true) Long nextPrescriptionNumberSequenceValue();
    }
}
