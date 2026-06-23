package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.DoctorRequest;
import com.company.hospital.application.dto.DoctorResponse;
import com.company.hospital.application.dto.DoctorUpdateRequest;
import com.company.hospital.domain.entities.Department;
import com.company.hospital.domain.entities.Doctor;
import com.company.hospital.domain.entities.Staff;
import com.company.hospital.domain.enums.DoctorStatus;
import com.company.hospital.domain.exceptions.BusinessException;
import com.company.hospital.domain.exceptions.ResourceNotFoundException;
import com.company.hospital.domain.repositories.DepartmentRepositoryPort;
import com.company.hospital.domain.repositories.DoctorRepositoryPort;
import com.company.hospital.domain.repositories.StaffRepositoryPort;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class DefaultDoctorService implements DoctorService {

    private final DoctorRepositoryPort doctorRepository;
    private final StaffRepositoryPort staffRepository;
    private final DepartmentRepositoryPort departmentRepository;
    private final DoctorNumberGenerator doctorNumberGenerator;
    private final CurrentUserService currentUserService;
    private final AuditEventPublisher auditEventPublisher;

    public DefaultDoctorService(DoctorRepositoryPort doctorRepository, StaffRepositoryPort staffRepository, DepartmentRepositoryPort departmentRepository, DoctorNumberGenerator doctorNumberGenerator, CurrentUserService currentUserService, AuditEventPublisher auditEventPublisher) {
        this.doctorRepository = doctorRepository;
        this.staffRepository = staffRepository;
        this.departmentRepository = departmentRepository;
        this.doctorNumberGenerator = doctorNumberGenerator;
        this.currentUserService = currentUserService;
        this.auditEventPublisher = auditEventPublisher;
    }

    @Override
    @Transactional
    public DoctorResponse create(DoctorRequest request) {
        validateDuplicateLicense(request.medicalLicenseNumber(), null);
        if (doctorRepository.existsByStaffId(request.staffId(), null)) {
            throw new BusinessException("DUPLICATE_DOCTOR_STAFF", "This staff member already has a doctor profile.");
        }
        Staff staff = loadStaff(request.staffId());
        Department clinicDepartment = loadDepartment(request.clinicDepartmentId());
        Doctor doctor = new Doctor(doctorNumberGenerator.nextDoctorNumber(), staff, request.specialty(), request.medicalLicenseNumber(), clinicDepartment, request.consultationFee(), request.status() == null ? DoctorStatus.ACTIVE : request.status());
        Doctor saved = doctorRepository.save(doctor);
        auditEventPublisher.publish("DOCTOR_MANAGEMENT", "CREATE_DOCTOR", "Doctor", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional
    public DoctorResponse update(Long id, DoctorUpdateRequest request) {
        Doctor doctor = loadDoctor(id);
        validateDuplicateLicense(request.medicalLicenseNumber(), id);
        Department clinicDepartment = loadDepartment(request.clinicDepartmentId());
        doctor.update(request.specialty(), request.medicalLicenseNumber(), clinicDepartment, request.consultationFee(), request.status() == null ? doctor.getStatus() : request.status());
        Doctor saved = doctorRepository.save(doctor);
        auditEventPublisher.publish("DOCTOR_MANAGEMENT", "UPDATE_DOCTOR", "Doctor", String.valueOf(saved.getId()));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorResponse getById(Long id) {
        Doctor doctor = loadDoctor(id);
        auditEventPublisher.publish("DOCTOR_MANAGEMENT", "VIEW_DOCTOR", "Doctor", String.valueOf(id));
        return toResponse(doctor);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<DoctorResponse> search(String search, DoctorStatus status, Pageable pageable) {
        Page<Doctor> page = doctorRepository.search(StringUtils.hasText(search) ? search.trim() : null, status, pageable);
        auditEventPublisher.publish("DOCTOR_MANAGEMENT", "SEARCH_DOCTORS", "Doctor", "search");
        return new PageResponse<>(page.getContent().stream().map(this::toResponse).toList(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        Doctor doctor = loadDoctor(id);
        doctor.markDeleted(currentUserService.getCurrentUsername());
        doctorRepository.save(doctor);
        auditEventPublisher.publish("DOCTOR_MANAGEMENT", "SOFT_DELETE_DOCTOR", "Doctor", String.valueOf(id));
    }

    private Doctor loadDoctor(Long id) {
        return doctorRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor profile was not found."));
    }

    private Staff loadStaff(Long id) {
        return staffRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Staff member was not found."));
    }

    private Department loadDepartment(Long id) {
        return departmentRepository.findActiveById(id).orElseThrow(() -> new ResourceNotFoundException("Department was not found."));
    }

    private void validateDuplicateLicense(String medicalLicenseNumber, Long excludedDoctorId) {
        if (doctorRepository.existsDuplicateLicense(medicalLicenseNumber, excludedDoctorId)) {
            throw new BusinessException("DUPLICATE_DOCTOR_LICENSE", "Doctor medical license number already exists.");
        }
    }

    private DoctorResponse toResponse(Doctor doctor) {
        Staff staff = doctor.getStaff();
        Department clinicDepartment = doctor.getClinicDepartment();
        return new DoctorResponse(doctor.getId(), doctor.getDoctorNumber(), staff.getId(), staff.getStaffNumber(), staff.getFullName(), doctor.getSpecialty(), doctor.getMedicalLicenseNumber(), clinicDepartment.getId(), clinicDepartment.getDepartmentName(), doctor.getConsultationFee(), doctor.getStatus(), doctor.getCreatedAt(), doctor.getCreatedBy(), doctor.getUpdatedAt(), doctor.getUpdatedBy());
    }
}

