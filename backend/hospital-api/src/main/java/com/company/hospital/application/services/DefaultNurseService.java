package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.NurseRequest;
import com.company.hospital.application.dto.NurseResponse;
import com.company.hospital.application.dto.NurseUpdateRequest;
import com.company.hospital.domain.entities.Department;
import com.company.hospital.domain.entities.Nurse;
import com.company.hospital.domain.entities.Staff;
import com.company.hospital.domain.enums.NurseStatus;
import com.company.hospital.domain.exceptions.BusinessException;
import com.company.hospital.domain.exceptions.ResourceNotFoundException;
import com.company.hospital.domain.repositories.DepartmentRepositoryPort;
import com.company.hospital.domain.repositories.NurseRepositoryPort;
import com.company.hospital.domain.repositories.StaffRepositoryPort;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class DefaultNurseService implements NurseService {

    private final NurseRepositoryPort nurseRepository;
    private final StaffRepositoryPort staffRepository;
    private final DepartmentRepositoryPort departmentRepository;
    private final NurseNumberGenerator nurseNumberGenerator;
    private final CurrentUserService currentUserService;
    private final AuditEventPublisher auditEventPublisher;

    public DefaultNurseService(NurseRepositoryPort nurseRepository, StaffRepositoryPort staffRepository, DepartmentRepositoryPort departmentRepository, NurseNumberGenerator nurseNumberGenerator, CurrentUserService currentUserService, AuditEventPublisher auditEventPublisher) {
        this.nurseRepository = nurseRepository;
        this.staffRepository = staffRepository;
        this.departmentRepository = departmentRepository;
        this.nurseNumberGenerator = nurseNumberGenerator;
        this.currentUserService = currentUserService;
        this.auditEventPublisher = auditEventPublisher;
    }

    @Override
    @Transactional
    public NurseResponse create(NurseRequest request) {
        validateDuplicateLicense(request.nursingLicenseNumber(), null);
        if (nurseRepository.existsByStaffId(request.staffId(), null)) {
            throw new BusinessException("DUPLICATE_NURSE_STAFF", "This staff member already has a nurse profile.");
        }
        Staff staff = loadStaff(request.staffId());
        Department assignedDepartment = loadDepartment(request.assignedDepartmentId());
        Nurse nurse = new Nurse(nurseNumberGenerator.nextNurseNumber(), staff, request.nursingLicenseNumber(), assignedDepartment, request.shiftType(), request.status() == null ? NurseStatus.ACTIVE : request.status());
        Nurse saved = nurseRepository.save(nurse);
        auditEventPublisher.publish("NURSE_MANAGEMENT", "CREATE_NURSE", "Nurse", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional
    public NurseResponse update(Long id, NurseUpdateRequest request) {
        Nurse nurse = loadNurse(id);
        validateDuplicateLicense(request.nursingLicenseNumber(), id);
        Department assignedDepartment = loadDepartment(request.assignedDepartmentId());
        nurse.update(request.nursingLicenseNumber(), assignedDepartment, request.shiftType(), request.status() == null ? nurse.getStatus() : request.status());
        Nurse saved = nurseRepository.save(nurse);
        auditEventPublisher.publish("NURSE_MANAGEMENT", "UPDATE_NURSE", "Nurse", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public NurseResponse getById(Long id) {
        Nurse nurse = loadNurse(id);
        auditEventPublisher.publish("NURSE_MANAGEMENT", "VIEW_NURSE", "Nurse", String.valueOf(id));
        return toResponse(nurse);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<NurseResponse> search(String search, NurseStatus status, Pageable pageable) {
        Page<Nurse> page = nurseRepository.search(StringUtils.hasText(search) ? search.trim() : null, status, pageable);
        auditEventPublisher.publish("NURSE_MANAGEMENT", "SEARCH_NURSES", "Nurse", "search");
        return new PageResponse<>(page.getContent().stream().map(this::toResponse).toList(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        Nurse nurse = loadNurse(id);
        nurse.markDeleted(currentUserService.getCurrentUsername());
        nurseRepository.save(nurse);
        auditEventPublisher.publish("NURSE_MANAGEMENT", "SOFT_DELETE_NURSE", "Nurse", String.valueOf(id));
    }

    private Nurse loadNurse(Long id) {
        return nurseRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Nurse profile was not found."));
    }

    private Staff loadStaff(Long id) {
        return staffRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Staff member was not found."));
    }

    private Department loadDepartment(Long id) {
        return departmentRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Department was not found."));
    }

    private void validateDuplicateLicense(String nursingLicenseNumber, Long excludedNurseId) {
        if (nurseRepository.existsDuplicateLicense(nursingLicenseNumber, excludedNurseId)) {
            throw new BusinessException("DUPLICATE_NURSE_LICENSE", "Nurse license number already exists.");
        }
    }

    private NurseResponse toResponse(Nurse nurse) {
        Staff staff = nurse.getStaff();
        Department assignedDepartment = nurse.getAssignedDepartment();
        return new NurseResponse(nurse.getId(), nurse.getNurseNumber(), staff.getId(), staff.getStaffNumber(), staff.getFullName(), nurse.getNursingLicenseNumber(), assignedDepartment.getId(), assignedDepartment.getDepartmentName(), nurse.getShiftType(), nurse.getStatus(), nurse.getCreatedAt(), nurse.getCreatedBy(), nurse.getUpdatedAt(), nurse.getUpdatedBy());
    }
}

