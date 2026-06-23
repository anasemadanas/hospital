package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.Clinic;
import com.company.hospital.domain.enums.ClinicStatus;
import org.springframework.data.domain.*;
import java.util.Optional;

public interface ClinicRepositoryPort { Clinic save(Clinic clinic); Optional<Clinic> findActiveById(Long id); Page<Clinic> search(String search, ClinicStatus status, Pageable pageable); boolean existsDuplicateCode(String code, Long excludedId); }

