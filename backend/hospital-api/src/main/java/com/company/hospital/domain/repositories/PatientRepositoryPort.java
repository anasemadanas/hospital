package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.Patient;
import com.company.hospital.domain.enums.PatientStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface PatientRepositoryPort {

    Patient save(Patient patient);

    Optional<Patient> findActiveById(Long id);

    Page<Patient> search(String search, PatientStatus status, Pageable pageable);

    boolean existsDuplicateIdentifier(String nationalIdPassportNumber, Long excludedPatientId);

    Long nextPatientNumberSequenceValue();
}

