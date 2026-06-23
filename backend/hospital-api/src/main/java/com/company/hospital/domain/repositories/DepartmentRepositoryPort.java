package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.Department;
import com.company.hospital.domain.enums.DepartmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DepartmentRepositoryPort {

    Department save(Department department);

    Optional<Department> findActiveById(Long id);

    Page<Department> search(String search, DepartmentStatus status, Pageable pageable);

    boolean existsDuplicateCode(String departmentCode, Long excludedDepartmentId);
}

