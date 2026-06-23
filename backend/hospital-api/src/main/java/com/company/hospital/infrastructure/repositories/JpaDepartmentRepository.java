package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.Department;
import com.company.hospital.domain.enums.DepartmentStatus;
import com.company.hospital.domain.repositories.DepartmentRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaDepartmentRepository extends JpaRepository<Department, Long>, DepartmentRepositoryPort {

    @Override
    @Query("select d from Department d where d.id = :id and d.deleted = false")
    Optional<Department> findActiveById(@Param("id") Long id);

    @Override
    @Query("""
            select d from Department d
            where d.deleted = false
              and (:status is null or d.status = :status)
              and (:search is null
                or lower(d.departmentCode) like lower(concat(concat('%', :search), '%'))
                or lower(d.departmentName) like lower(concat(concat('%', :search), '%'))
                or lower(d.location) like lower(concat(concat('%', :search), '%')))
            """)
    Page<Department> search(@Param("search") String search, @Param("status") DepartmentStatus status, Pageable pageable);

    @Override
    @Query("""
            select count(d) > 0 from Department d
            where d.deleted = false
              and lower(d.departmentCode) = lower(:departmentCode)
              and (:excludedDepartmentId is null or d.id <> :excludedDepartmentId)
            """)
    boolean existsDuplicateCode(@Param("departmentCode") String departmentCode, @Param("excludedDepartmentId") Long excludedDepartmentId);
}

