package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.Clinic;
import com.company.hospital.domain.enums.ClinicStatus;
import com.company.hospital.domain.repositories.ClinicRepositoryPort;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface JpaClinicRepository extends JpaRepository<Clinic, Long>, ClinicRepositoryPort {
    @Query("select c from Clinic c where c.id=:id and c.deleted=false")
    Optional<Clinic> findActiveById(@Param("id") Long id);
    @Query("select c from Clinic c where c.deleted=false and (:status is null or c.status=:status) and (:search is null or lower(c.clinicCode) like lower(concat(concat('%',:search),'%')) or lower(c.clinicName) like lower(concat(concat('%',:search),'%')))")
    Page<Clinic> search(@Param("search") String search, @Param("status") ClinicStatus status, Pageable pageable);
    @Query("select count(c)>0 from Clinic c where c.deleted=false and lower(c.clinicCode)=lower(:code) and (:excludedId is null or c.id<>:excludedId)")
    boolean existsDuplicateCode(@Param("code") String code, @Param("excludedId") Long excludedId);
}

