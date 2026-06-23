package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.Nurse;
import com.company.hospital.domain.enums.NurseStatus;
import com.company.hospital.domain.repositories.NurseRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaNurseRepository extends JpaRepository<Nurse, Long>, NurseRepositoryPort {

    @Override
    @Query("select n from Nurse n where n.id = :id and n.deleted = false")
    Optional<Nurse> findActiveById(@Param("id") Long id);

    @Override
    @Query("""
            select n from Nurse n
            where n.deleted = false
              and (:status is null or n.status = :status)
              and (:search is null
                or lower(n.nurseNumber) like lower(concat(concat('%', :search), '%'))
                or lower(n.staff.fullName) like lower(concat(concat('%', :search), '%'))
                or lower(n.nursingLicenseNumber) like lower(concat(concat('%', :search), '%')))
            """)
    Page<Nurse> search(@Param("search") String search, @Param("status") NurseStatus status, Pageable pageable);

    @Override
    @Query("""
            select count(n) > 0 from Nurse n
            where n.deleted = false
              and lower(n.nursingLicenseNumber) = lower(:nursingLicenseNumber)
              and (:excludedNurseId is null or n.id <> :excludedNurseId)
            """)
    boolean existsDuplicateLicense(@Param("nursingLicenseNumber") String nursingLicenseNumber, @Param("excludedNurseId") Long excludedNurseId);

    @Override
    @Query("""
            select count(n) > 0 from Nurse n
            where n.deleted = false
              and n.staff.id = :staffId
              and (:excludedNurseId is null or n.id <> :excludedNurseId)
            """)
    boolean existsByStaffId(@Param("staffId") Long staffId, @Param("excludedNurseId") Long excludedNurseId);

    @Override
    @Query(value = "SELECT NURSE_NUMBER_SEQ.NEXTVAL FROM DUAL", nativeQuery = true)
    Long nextNurseNumberSequenceValue();
}

