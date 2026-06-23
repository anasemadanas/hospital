package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.Staff;
import com.company.hospital.domain.enums.EmploymentStatus;
import com.company.hospital.domain.repositories.StaffRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaStaffRepository extends JpaRepository<Staff, Long>, StaffRepositoryPort {

    @Override
    @Query("select s from Staff s where s.id = :id and s.deleted = false")
    Optional<Staff> findActiveById(@Param("id") Long id);

    @Override
    @Query("""
            select s from Staff s
            where s.deleted = false
              and (:status is null or s.employmentStatus = :status)
              and (:search is null
                or lower(s.staffNumber) like lower(concat(concat('%', :search), '%'))
                or lower(s.fullName) like lower(concat(concat('%', :search), '%'))
                or lower(s.nationalIdPassportNumber) like lower(concat(concat('%', :search), '%'))
                or lower(s.phoneNumber) like lower(concat(concat('%', :search), '%'))
                or lower(s.email) like lower(concat(concat('%', :search), '%'))
                or lower(s.jobTitle) like lower(concat(concat('%', :search), '%')))
            """)
    Page<Staff> search(@Param("search") String search, @Param("status") EmploymentStatus status, Pageable pageable);

    @Override
    @Query("""
            select count(s) > 0 from Staff s
            where s.deleted = false
              and lower(s.nationalIdPassportNumber) = lower(:nationalIdPassportNumber)
              and (:excludedStaffId is null or s.id <> :excludedStaffId)
            """)
    boolean existsDuplicateIdentifier(@Param("nationalIdPassportNumber") String nationalIdPassportNumber, @Param("excludedStaffId") Long excludedStaffId);

    @Override
    @Query(value = "SELECT STAFF_NUMBER_SEQ.NEXTVAL FROM DUAL", nativeQuery = true)
    Long nextStaffNumberSequenceValue();
}

