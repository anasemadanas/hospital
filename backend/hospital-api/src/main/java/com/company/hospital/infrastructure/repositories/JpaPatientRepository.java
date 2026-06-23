package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.Patient;
import com.company.hospital.domain.enums.PatientStatus;
import com.company.hospital.domain.repositories.PatientRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaPatientRepository extends JpaRepository<Patient, Long>, PatientRepositoryPort {

    @Override
    @Query("select p from Patient p where p.id = :id and p.deleted = false")
    Optional<Patient> findActiveById(@Param("id") Long id);

    @Override
    @Query(
            value = """
                    select distinct p
                    from Patient p
                    left join p.contacts c
                    where p.deleted = false
                      and (:status is null or p.status = :status)
                      and (
                        :search is null
                        or lower(p.patientNumber) like lower(concat(concat('%', :search), '%'))
                        or lower(p.nationalIdPassportNumber) like lower(concat(concat('%', :search), '%'))
                        or lower(p.fullName) like lower(concat(concat('%', :search), '%'))
                        or lower(c.phoneNumber) like lower(concat(concat('%', :search), '%'))
                        or lower(c.email) like lower(concat(concat('%', :search), '%'))
                      )
                    """,
            countQuery = """
                    select count(distinct p)
                    from Patient p
                    left join p.contacts c
                    where p.deleted = false
                      and (:status is null or p.status = :status)
                      and (
                        :search is null
                        or lower(p.patientNumber) like lower(concat(concat('%', :search), '%'))
                        or lower(p.nationalIdPassportNumber) like lower(concat(concat('%', :search), '%'))
                        or lower(p.fullName) like lower(concat(concat('%', :search), '%'))
                        or lower(c.phoneNumber) like lower(concat(concat('%', :search), '%'))
                        or lower(c.email) like lower(concat(concat('%', :search), '%'))
                      )
                    """
    )
    Page<Patient> search(@Param("search") String search, @Param("status") PatientStatus status, Pageable pageable);

    @Override
    @Query("""
            select count(p) > 0
            from Patient p
            where p.deleted = false
              and lower(p.nationalIdPassportNumber) = lower(:nationalIdPassportNumber)
              and (:excludedPatientId is null or p.id <> :excludedPatientId)
            """)
    boolean existsDuplicateIdentifier(
            @Param("nationalIdPassportNumber") String nationalIdPassportNumber,
            @Param("excludedPatientId") Long excludedPatientId
    );

    @Override
    @Query(value = "SELECT PATIENT_NUMBER_SEQ.NEXTVAL FROM DUAL", nativeQuery = true)
    Long nextPatientNumberSequenceValue();
}
