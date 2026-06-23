package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.DepartmentRequest;
import com.company.hospital.application.dto.DepartmentResponse;
import com.company.hospital.domain.entities.Department;
import com.company.hospital.domain.enums.DepartmentStatus;
import com.company.hospital.domain.exceptions.BusinessException;
import com.company.hospital.domain.exceptions.ResourceNotFoundException;
import com.company.hospital.domain.repositories.DepartmentRepositoryPort;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class DefaultDepartmentService implements DepartmentService {

    private final DepartmentRepositoryPort departmentRepository;
    private final CurrentUserService currentUserService;
    private final AuditEventPublisher auditEventPublisher;

    public DefaultDepartmentService(DepartmentRepositoryPort departmentRepository, CurrentUserService currentUserService, AuditEventPublisher auditEventPublisher) {
        this.departmentRepository = departmentRepository;
        this.currentUserService = currentUserService;
        this.auditEventPublisher = auditEventPublisher;
    }

    @Override
    @Transactional
    public DepartmentResponse create(DepartmentRequest request) {
        validateDuplicateCode(request.departmentCode(), null);
        Department parent = resolveParent(request.parentDepartmentId(), null);
        Department department = new Department(
                request.departmentCode(),
                request.departmentName(),
                request.departmentType(),
                parent,
                request.location(),
                request.status() == null ? DepartmentStatus.ACTIVE : request.status()
        );
        Department saved = departmentRepository.save(department);
        auditEventPublisher.publish("DEPARTMENT_MANAGEMENT", "CREATE_DEPARTMENT", "Department", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional
    public DepartmentResponse update(Long id, DepartmentRequest request) {
        Department department = loadDepartment(id);
        validateDuplicateCode(request.departmentCode(), id);
        Department parent = resolveParent(request.parentDepartmentId(), id);
        department.update(request.departmentCode(), request.departmentName(), request.departmentType(), parent, request.location(), request.status() == null ? department.getStatus() : request.status());
        Department saved = departmentRepository.save(department);
        auditEventPublisher.publish("DEPARTMENT_MANAGEMENT", "UPDATE_DEPARTMENT", "Department", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getById(Long id) {
        Department department = loadDepartment(id);
        auditEventPublisher.publish("DEPARTMENT_MANAGEMENT", "VIEW_DEPARTMENT", "Department", String.valueOf(id));
        return toResponse(department);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<DepartmentResponse> search(String search, DepartmentStatus status, Pageable pageable) {
        Page<Department> page = departmentRepository.search(StringUtils.hasText(search) ? search.trim() : null, status, pageable);
        auditEventPublisher.publish("DEPARTMENT_MANAGEMENT", "SEARCH_DEPARTMENTS", "Department", "search");
        return new PageResponse<>(page.getContent().stream().map(this::toResponse).toList(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        Department department = loadDepartment(id);
        department.markDeleted(currentUserService.getCurrentUsername());
        departmentRepository.save(department);
        auditEventPublisher.publish("DEPARTMENT_MANAGEMENT", "SOFT_DELETE_DEPARTMENT", "Department", String.valueOf(id));
    }

    private Department loadDepartment(Long id) {
        return departmentRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Department was not found."));
    }

    private Department resolveParent(Long parentDepartmentId, Long currentDepartmentId) {
        if (parentDepartmentId == null) {
            return null;
        }
        if (parentDepartmentId.equals(currentDepartmentId)) {
            throw new BusinessException("INVALID_PARENT_DEPARTMENT", "Department cannot be its own parent.");
        }
        return loadDepartment(parentDepartmentId);
    }

    private void validateDuplicateCode(String departmentCode, Long excludedDepartmentId) {
        if (departmentRepository.existsDuplicateCode(departmentCode, excludedDepartmentId)) {
            throw new BusinessException("DUPLICATE_DEPARTMENT_CODE", "Department code already exists.");
        }
    }

    private DepartmentResponse toResponse(Department department) {
        Department parent = department.getParentDepartment();
        return new DepartmentResponse(
                department.getId(),
                department.getDepartmentCode(),
                department.getDepartmentName(),
                department.getDepartmentType(),
                parent == null ? null : parent.getId(),
                parent == null ? null : parent.getDepartmentName(),
                department.getLocation(),
                department.getStatus(),
                department.getCreatedAt(),
                department.getCreatedBy(),
                department.getUpdatedAt(),
                department.getUpdatedBy()
        );
    }
}

