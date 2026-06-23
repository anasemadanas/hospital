package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.Nurse;
import com.company.hospital.domain.enums.NurseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface NurseRepositoryPort {

    Nurse save(Nurse nurse);

    Optional<Nurse> findActiveById(Long id);

    Page<Nurse> search(String search, NurseStatus status, Pageable pageable);

    boolean existsDuplicateLicense(String nursingLicenseNumber, Long excludedNurseId);

    boolean existsByStaffId(Long staffId, Long excludedNurseId);

    Long nextNurseNumberSequenceValue();
}

