package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.*;
import com.company.hospital.domain.entities.*;
import com.company.hospital.domain.enums.*;
import com.company.hospital.domain.exceptions.*;
import com.company.hospital.domain.repositories.*;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class DefaultClinicService implements ClinicService {
    private final ClinicRepositoryPort clinics; private final DepartmentRepositoryPort departments; private final CurrentUserService current; private final AuditEventPublisher audit;
    public DefaultClinicService(ClinicRepositoryPort clinics, DepartmentRepositoryPort departments, CurrentUserService current, AuditEventPublisher audit) { this.clinics=clinics; this.departments=departments; this.current=current; this.audit=audit; }
    @Transactional public ClinicResponse create(ClinicRequest r){ if(clinics.existsDuplicateCode(r.clinicCode(),null)) throw new BusinessException("DUPLICATE_CLINIC_CODE","Clinic code already exists."); Department d=dept(r.departmentId()); Clinic c=clinics.save(new Clinic(r.clinicCode(),r.clinicName(),d,r.location(),r.status()==null?ClinicStatus.ACTIVE:r.status())); audit.publish("CLINIC_MANAGEMENT","CREATE_CLINIC","Clinic",String.valueOf(c.getId())); return map(c);}
    @Transactional public ClinicResponse update(Long id, ClinicRequest r){ Clinic c=load(id); if(clinics.existsDuplicateCode(r.clinicCode(),id)) throw new BusinessException("DUPLICATE_CLINIC_CODE","Clinic code already exists."); c.update(r.clinicCode(),r.clinicName(),dept(r.departmentId()),r.location(),r.status()==null?c.getStatus():r.status()); audit.publish("CLINIC_MANAGEMENT","UPDATE_CLINIC","Clinic",String.valueOf(id)); return map(clinics.save(c));}
    @Transactional(readOnly=true) public ClinicResponse get(Long id){ Clinic c=load(id); audit.publish("CLINIC_MANAGEMENT","VIEW_CLINIC","Clinic",String.valueOf(id)); return map(c);}
    @Transactional(readOnly=true) public PageResponse<ClinicResponse> search(String q, ClinicStatus s, Pageable p){ Page<Clinic> page=clinics.search(StringUtils.hasText(q)?q.trim():null,s,p); return new PageResponse<>(page.getContent().stream().map(this::map).toList(),page.getNumber(),page.getSize(),page.getTotalElements(),page.getTotalPages());}
    @Transactional public void delete(Long id){ Clinic c=load(id); c.markDeleted(current.getCurrentUsername()); clinics.save(c); audit.publish("CLINIC_MANAGEMENT","SOFT_DELETE_CLINIC","Clinic",String.valueOf(id));}
    private Clinic load(Long id){ return clinics.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Clinic was not found."));}
    private Department dept(Long id){ return departments.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Department was not found."));}
    private ClinicResponse map(Clinic c){ return new ClinicResponse(c.getId(),c.getClinicCode(),c.getClinicName(),c.getDepartment().getId(),c.getDepartment().getDepartmentName(),c.getLocation(),c.getStatus());}
}

