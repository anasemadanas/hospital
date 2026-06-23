package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.StaffRequest;
import com.company.hospital.application.dto.StaffResponse;
import com.company.hospital.domain.entities.Department;
import com.company.hospital.domain.entities.Staff;
import com.company.hospital.domain.enums.EmploymentStatus;
import com.company.hospital.domain.exceptions.BusinessException;
import com.company.hospital.domain.exceptions.ResourceNotFoundException;
import com.company.hospital.domain.repositories.DepartmentRepositoryPort;
import com.company.hospital.domain.repositories.StaffRepositoryPort;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class DefaultStaffService implements StaffService {

    private final StaffRepositoryPort staffRepository;
    private final DepartmentRepositoryPort departmentRepository;
    private final StaffNumberGenerator staffNumberGenerator;
    private final CurrentUserService currentUserService;
    private final AuditEventPublisher auditEventPublisher;

    public DefaultStaffService(StaffRepositoryPort staffRepository, DepartmentRepositoryPort departmentRepository, StaffNumberGenerator staffNumberGenerator, CurrentUserService currentUserService, AuditEventPublisher auditEventPublisher) {
        this.staffRepository = staffRepository;
        this.departmentRepository = departmentRepository;
        this.staffNumberGenerator = staffNumberGenerator;
        this.currentUserService = currentUserService;
        this.auditEventPublisher = auditEventPublisher;
    }

    @Override
    @Transactional
    public StaffResponse create(StaffRequest request) {
        validateDuplicateIdentifier(request.nationalIdPassportNumber(), null);
        Department department = loadDepartment(request.departmentId());
        Staff staff = new Staff(
                staffNumberGenerator.nextStaffNumber(),
                request.fullName(),
                request.nationalIdPassportNumber(),
                request.gender(),
                request.dateOfBirth(),
                request.phoneNumber(),
                request.email(),
                request.address(),
                request.hireDate(),
                request.employmentStatus() == null ? EmploymentStatus.ACTIVE : request.employmentStatus(),
                department,
                request.jobTitle()
        );
        Staff saved = staffRepository.save(staff);
        auditEventPublisher.publish("STAFF_MANAGEMENT", "CREATE_STAFF", "Staff", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional
    public StaffResponse update(Long id, StaffRequest request) {
        Staff staff = loadStaff(id);
        validateDuplicateIdentifier(request.nationalIdPassportNumber(), id);
        Department department = loadDepartment(request.departmentId());
        staff.update(request.fullName(), request.nationalIdPassportNumber(), request.gender(), request.dateOfBirth(), request.phoneNumber(), request.email(), request.address(), request.hireDate(), request.employmentStatus() == null ? staff.getEmploymentStatus() : request.employmentStatus(), department, request.jobTitle());
        Staff saved = staffRepository.save(staff);
        auditEventPublisher.publish("STAFF_MANAGEMENT", "UPDATE_STAFF", "Staff", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public StaffResponse getById(Long id) {
        Staff staff = loadStaff(id);
        auditEventPublisher.publish("STAFF_MANAGEMENT", "VIEW_STAFF", "Staff", String.valueOf(id));
        return toResponse(staff);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<StaffResponse> search(String search, EmploymentStatus status, Pageable pageable) {
        Page<Staff> page = staffRepository.search(StringUtils.hasText(search) ? search.trim() : null, status, pageable);
        auditEventPublisher.publish("STAFF_MANAGEMENT", "SEARCH_STAFF", "Staff", "search");
        return new PageResponse<>(page.getContent().stream().map(this::toResponse).toList(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        Staff staff = loadStaff(id);
        staff.markDeleted(currentUserService.getCurrentUsername());
        staffRepository.save(staff);
        auditEventPublisher.publish("STAFF_MANAGEMENT", "SOFT_DELETE_STAFF", "Staff", String.valueOf(id));
    }

    private Staff loadStaff(Long id) {
        return staffRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Staff member was not found."));
    }

    private Department loadDepartment(Long id) {
        return departmentRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Department was not found."));
    }

    private void validateDuplicateIdentifier(String nationalIdPassportNumber, Long excludedStaffId) {
        if (staffRepository.existsDuplicateIdentifier(nationalIdPassportNumber, excludedStaffId)) {
            throw new BusinessException("DUPLICATE_STAFF_IDENTIFIER", "National ID or passport number already exists for another staff member.");
        }
    }

    private StaffResponse toResponse(Staff staff) {
        Department department = staff.getDepartment();
        return new StaffResponse(staff.getId(), staff.getStaffNumber(), staff.getFullName(), staff.getNationalIdPassportNumber(), staff.getGender(), staff.getDateOfBirth(), staff.getPhoneNumber(), staff.getEmail(), staff.getAddress(), staff.getHireDate(), staff.getEmploymentStatus(), department.getId(), department.getDepartmentName(), staff.getJobTitle(), staff.getCreatedAt(), staff.getCreatedBy(), staff.getUpdatedAt(), staff.getUpdatedBy());
    }
}

