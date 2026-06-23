package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.Doctor;
import com.company.hospital.domain.enums.DoctorStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DoctorRepositoryPort {

    Doctor save(Doctor doctor);

    Optional<Doctor> findActiveById(Long id);

    Page<Doctor> search(String search, DoctorStatus status, Pageable pageable);

    boolean existsDuplicateLicense(String medicalLicenseNumber, Long excludedDoctorId);

    boolean existsByStaffId(Long staffId, Long excludedDoctorId);

    Long nextDoctorNumberSequenceValue();
}

