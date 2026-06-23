package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.Doctor;
import com.company.hospital.domain.enums.DoctorStatus;
import com.company.hospital.domain.repositories.DoctorRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaDoctorRepository extends JpaRepository<Doctor, Long>, DoctorRepositoryPort {

    @Override
    @Query("select d from Doctor d where d.id = :id and d.deleted = false")
    Optional<Doctor> findActiveById(@Param("id") Long id);

    @Override
    @Query("""
            select d from Doctor d
            where d.deleted = false
              and (:status is null or d.status = :status)
              and (:search is null
                or lower(d.doctorNumber) like lower(concat(concat('%', :search), '%'))
                or lower(d.staff.fullName) like lower(concat(concat('%', :search), '%'))
                or lower(d.specialty) like lower(concat(concat('%', :search), '%'))
                or lower(d.medicalLicenseNumber) like lower(concat(concat('%', :search), '%')))
            """)
    Page<Doctor> search(@Param("search") String search, @Param("status") DoctorStatus status, Pageable pageable);

    @Override
    @Query("""
            select count(d) > 0 from Doctor d
            where d.deleted = false
              and lower(d.medicalLicenseNumber) = lower(:medicalLicenseNumber)
              and (:excludedDoctorId is null or d.id <> :excludedDoctorId)
            """)
    boolean existsDuplicateLicense(@Param("medicalLicenseNumber") String medicalLicenseNumber, @Param("excludedDoctorId") Long excludedDoctorId);

    @Override
    @Query("""
            select count(d) > 0 from Doctor d
            where d.deleted = false
              and d.staff.id = :staffId
              and (:excludedDoctorId is null or d.id <> :excludedDoctorId)
            """)
    boolean existsByStaffId(@Param("staffId") Long staffId, @Param("excludedDoctorId") Long excludedDoctorId);

    @Override
    @Query(value = "SELECT DOCTOR_NUMBER_SEQ.NEXTVAL FROM DUAL", nativeQuery = true)
    Long nextDoctorNumberSequenceValue();
}

