package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.Staff;
import com.company.hospital.domain.enums.EmploymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface StaffRepositoryPort {

    Staff save(Staff staff);

    Optional<Staff> findActiveById(Long id);

    Page<Staff> search(String search, EmploymentStatus status, Pageable pageable);

    boolean existsDuplicateIdentifier(String nationalIdPassportNumber, Long excludedStaffId);

    Long nextStaffNumberSequenceValue();
}

