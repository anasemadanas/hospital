package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.RevenueCycleDtos.*;
import com.company.hospital.domain.entities.Patient;
import com.company.hospital.domain.entities.ClinicalSupportEntities.*;
import com.company.hospital.domain.exceptions.BusinessException;
import com.company.hospital.domain.exceptions.ResourceNotFoundException;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import com.company.hospital.infrastructure.repositories.JpaClinicalSupportRepositories.*;
import com.company.hospital.infrastructure.repositories.JpaPatientRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.function.Function;

@Service
public class RevenueCycleService {
    private final Claims claims; private final Revenues revenues; private final JpaPatientRepository patients; private final AuditEventPublisher audit;
    public RevenueCycleService(Claims claims, Revenues revenues, JpaPatientRepository patients, AuditEventPublisher audit) { this.claims=claims; this.revenues=revenues; this.patients=patients; this.audit=audit; }

    @Transactional
    public ClaimResponse create(ClaimRequest request) {
        if (claims.existsByClaimNumberIgnoreCase(request.claimNumber()))
            throw new BusinessException("DUPLICATE_CLAIM_NUMBER", "Claim number already exists.");
        Patient patient = patient(request.patientId());
        InsuranceClaim claim = claims.save(new InsuranceClaim(patient, request.claimNumber(), request.amount()));
        revenues.save(new RevenueTransaction(patient, claim, "CHARGE", request.amount(), request.claimNumber(), "Insurance claim created"));
        audit.publish("REVENUE_CYCLE", "CLAIM_CREATED", "InsuranceClaim", String.valueOf(claim.getId()));
        return response(claim);
    }
    @Transactional public ClaimResponse submit(Long id) { InsuranceClaim c=claim(id); c.submit(); audit.publish("REVENUE_CYCLE","CLAIM_SUBMITTED","InsuranceClaim",String.valueOf(id)); return response(c); }
    @Transactional public ClaimResponse review(Long id) { InsuranceClaim c=claim(id); c.review(); audit.publish("REVENUE_CYCLE","CLAIM_REVIEWED","InsuranceClaim",String.valueOf(id)); return response(c); }
    @Transactional public ClaimResponse approve(Long id, DecisionRequest request) { InsuranceClaim c=claim(id); c.approve(request.approvedAmount(),request.responseReference()); revenues.save(new RevenueTransaction(c.getPatient(),c,"INSURANCE_APPROVED",request.approvedAmount(),request.responseReference(),"Claim approved")); audit.publish("REVENUE_CYCLE","CLAIM_APPROVED","InsuranceClaim",String.valueOf(id)); return response(c); }
    @Transactional public ClaimResponse reject(Long id, RejectionRequest request) { InsuranceClaim c=claim(id); c.reject(request.reason(),request.responseReference()); audit.publish("REVENUE_CYCLE","CLAIM_REJECTED","InsuranceClaim",String.valueOf(id)); return response(c); }
    @Transactional public ClaimResponse resubmit(Long id) { InsuranceClaim c=claim(id); c.resubmit(); audit.publish("REVENUE_CYCLE","CLAIM_RESUBMITTED","InsuranceClaim",String.valueOf(id)); return response(c); }
    @Transactional public RevenueResponse payment(Long id, PaymentRequest request) { InsuranceClaim c=claim(id); c.recordPayment(request.amount()); RevenueTransaction x=revenues.save(new RevenueTransaction(c.getPatient(),c,request.type(),request.amount(),request.reference(),request.notes())); audit.publish("REVENUE_CYCLE","PAYMENT_RECORDED","RevenueTransaction",String.valueOf(x.getId())); return new RevenueResponse(x.getId(),x.getType(),x.getAmount()); }
    @Transactional(readOnly=true) public PageResponse<ClaimResponse> claims(String status, Long patientId, Pageable pageable) { return page(claims.search(status,patientId,pageable),this::response); }
    @Transactional(readOnly=true) public PageResponse<RevenueResponse> revenue(Long patientId, Pageable pageable) { return page(revenues.search(patientId,pageable),x->new RevenueResponse(x.getId(),x.getType(),x.getAmount())); }
    @Transactional(readOnly=true) public FinancialDashboard dashboard() {
        BigDecimal billed = total("CHARGE"), approved = total("INSURANCE_APPROVED"), received = total("PATIENT_PAYMENT").add(total("INSURANCE_PAYMENT"));
        BigDecimal outstanding = billed.subtract(received).max(BigDecimal.ZERO);
        return new FinancialDashboard(billed,approved,received,outstanding,count("DRAFT"),count("SUBMITTED")+count("UNDER_REVIEW")+count("RESUBMITTED"),count("REJECTED"));
    }
    private BigDecimal total(String type) { BigDecimal x=revenues.totalForType(type); return x==null?BigDecimal.ZERO:x; }
    private long count(String status) { return claims.search(status,null,Pageable.unpaged()).getTotalElements(); }
    private InsuranceClaim claim(Long id) { return claims.findById(id).orElseThrow(()->new ResourceNotFoundException("Insurance claim was not found.")); }
    private Patient patient(Long id) { return patients.findById(id).orElseThrow(()->new ResourceNotFoundException("Patient was not found.")); }
    private ClaimResponse response(InsuranceClaim c) { return new ClaimResponse(c.getId(),c.getClaimNumber(),c.getPatient().getId(),c.getAmount(),c.getApprovedAmount(),c.getPaidAmount(),c.getPatientBalance(),c.getStatus(),c.getSubmissionCount(),c.getRejectionReason()); }
    private <T,R> PageResponse<R> page(Page<T> page, Function<T,R> map) { return new PageResponse<>(page.getContent().stream().map(map).toList(),page.getNumber(),page.getSize(),page.getTotalElements(),page.getTotalPages()); }
}
