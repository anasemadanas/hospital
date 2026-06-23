package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.PortalDtos.*;
import com.company.hospital.domain.entities.*;
import com.company.hospital.domain.entities.ClinicalSupportEntities.*;
import com.company.hospital.domain.entities.PortalEntities.*;
import com.company.hospital.domain.exceptions.*;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import com.company.hospital.infrastructure.repositories.*;
import com.company.hospital.infrastructure.repositories.JpaClinicalSupportRepositories.*;
import com.company.hospital.infrastructure.repositories.JpaDiagnosticRepositories.*;
import com.company.hospital.infrastructure.repositories.JpaEmrRepositories.*;
import com.company.hospital.infrastructure.repositories.JpaPortalRepositories.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.function.Function;

@Service
public class PortalService {
 private final Links links; private final JpaUserAccountRepository users; private final JpaPatientRepository patients; private final JpaDoctorRepository doctors; private final JpaAppointmentRepository appointments; private final JpaDoctorScheduleRepository schedules; private final JpaVisitRepository visits; private final JpaMedicalRecordRepository records; private final JpaPrescriptionRepository prescriptions; private final JpaLabOrderRepository labOrders; private final JpaRadiologyOrderRepository radiologyOrders; private final Results results; private final Notifications notifications; private final Claims claims; private final AuditEventPublisher audit;
 public PortalService(Links l,JpaUserAccountRepository u,JpaPatientRepository p,JpaDoctorRepository d,JpaAppointmentRepository a,JpaDoctorScheduleRepository s,JpaVisitRepository v,JpaMedicalRecordRepository m,JpaPrescriptionRepository x,JpaLabOrderRepository lo,JpaRadiologyOrderRepository ro,Results r,Notifications n,Claims c,AuditEventPublisher au){links=l;users=u;patients=p;doctors=d;appointments=a;schedules=s;visits=v;records=m;prescriptions=x;labOrders=lo;radiologyOrders=ro;results=r;notifications=n;claims=c;audit=au;}
 @Transactional public PortalLinkResponse link(PortalLinkRequest r){if((r.patientId()==null)==(r.doctorId()==null))throw new BusinessException("INVALID_PORTAL_LINK","Link exactly one patient or doctor.");UserAccount u=users.findActiveByUsername(r.username()).orElseThrow(()->nf("User"));if(links.findByUserUsernameAndDeletedFalse(r.username()).isPresent())throw new BusinessException("PORTAL_LINK_EXISTS","User already has a portal link.");PortalAccountLink l=links.save(new PortalAccountLink(u,r.patientId()==null?null:patient(r.patientId()),r.doctorId()==null?null:doctor(r.doctorId())));audit.publish("PORTAL","ACCOUNT_LINKED","PortalAccountLink",String.valueOf(l.getId()));return link(l);}
 @Transactional(readOnly=true) public PageResponse<PortalItem> patientAppointments(String username,Pageable p){Long id=patientId(username);return page(appointments.search(null,id,null,null,null,p),a->item(a.getId(),a.getAppointmentNumber(),a.getDoctor().getStaff().getFullName(),a.getStatus().name(),a.getAppointmentDate().toString()));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> patientLabResults(String username,Pageable p){return page(results.lab(patientId(username),p),x->item(x.getId(),"LAB-"+x.getId(),x.getResultValue(),x.getStatus().name(),String.valueOf(x.getApprovedAt())));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> patientRadiologyResults(String username,Pageable p){return page(results.radiology(patientId(username),p),x->item(x.getId(),x.getRadiologyOrder().getRadiologyOrderNumber(),x.getImpression(),x.getStatus().name(),String.valueOf(x.getApprovedAt())));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> patientPrescriptions(String username,Pageable p){return page(prescriptions.search(patientId(username),null,p),x->item(x.getId(),x.getPrescriptionNumber(),x.getNotes(),x.getStatus().name(),String.valueOf(x.getIssuedAt())));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> patientBilling(String username,Pageable p){return page(claims.search(null,patientId(username),p),x->item(x.getId(),x.getClaimNumber(),"Outstanding: "+x.getPatientBalance(),x.getStatus(),String.valueOf(x.getCreatedAt())));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> patientNotifications(String username,Pageable p){return page(notifications.forRecipient(username,p),x->item(x.getId(),x.getChannel(),"Notification",x.getStatus(),String.valueOf(x.getScheduledAt())));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> doctorSchedule(String username,Pageable p){Long id=doctorId(username);return page(schedules.search(id,null,p),x->item(x.getId(),x.getDayOfWeek().name(),x.getClinic().getClinicName(),x.getStatus().name(),x.getEffectiveFrom().toString()));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> doctorPatients(String username,Pageable p){Long id=doctorId(username);return page(appointments.search(id,null,null,null,null,p),x->item(x.getPatient().getId(),x.getPatient().getPatientNumber(),x.getPatient().getFullName(),x.getStatus().name(),x.getAppointmentDate().toString()));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> doctorVisits(String username,Pageable p){return page(visits.search(null,doctorId(username),null,null,p),x->item(x.getId(),x.getVisitNumber(),x.getPatient().getFullName(),x.getStatus().name(),x.getVisitDate().toString()));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> doctorRecords(String username,Pageable p){Long doctorId=doctorId(username);return page(visits.search(null,doctorId,null,null,p),x->item(x.getMedicalRecord().getId(),x.getMedicalRecord().getRecordNumber(),x.getPatient().getFullName(),"ACCESSIBLE",x.getVisitDate().toString()));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> doctorLabOrders(String username,Pageable p){return page(labOrders.search(null,doctorId(username),null,null,p),x->item(x.getId(),x.getLabOrderNumber(),x.getPatient().getFullName(),x.getStatus().name(),x.getOrderDate().toString()));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> doctorRadiologyOrders(String username,Pageable p){return page(radiologyOrders.search(null,doctorId(username),null,null,p),x->item(x.getId(),x.getRadiologyOrderNumber(),x.getPatient().getFullName(),x.getStatus().name(),x.getOrderDate().toString()));}
 @Transactional(readOnly=true) public PageResponse<PortalItem> doctorPrescriptions(String username,Pageable p){return page(prescriptions.search(null,doctorId(username),p),x->item(x.getId(),x.getPrescriptionNumber(),x.getPatient().getFullName(),x.getStatus().name(),String.valueOf(x.getIssuedAt())));}
 private Long patientId(String username){PortalAccountLink l=linkFor(username);if(l.getPatient()==null)throw new BusinessException("PATIENT_PORTAL_NOT_LINKED","The authenticated user is not linked to a patient portal.");return l.getPatient().getId();}
 private Long doctorId(String username){PortalAccountLink l=linkFor(username);if(l.getDoctor()==null)throw new BusinessException("DOCTOR_PORTAL_NOT_LINKED","The authenticated user is not linked to a doctor portal.");return l.getDoctor().getId();}
 private PortalAccountLink linkFor(String u){return links.findByUserUsernameAndDeletedFalse(u).orElseThrow(()->new ResourceNotFoundException("Portal account link was not found."));}
 private Patient patient(Long id){return patients.findById(id).orElseThrow(()->nf("Patient"));}private Doctor doctor(Long id){return doctors.findById(id).orElseThrow(()->nf("Doctor"));}private ResourceNotFoundException nf(String x){return new ResourceNotFoundException(x+" was not found.");}
 private PortalLinkResponse link(PortalAccountLink x){return new PortalLinkResponse(x.getId(),x.getUser().getUsername(),x.getPatient()==null?null:x.getPatient().getId(),x.getDoctor()==null?null:x.getDoctor().getId());}private PortalItem item(Long id,String ref,String title,String status,String at){return new PortalItem(id,ref,title,status,at);}
 private <T> PageResponse<PortalItem> page(Page<T> x,Function<T,PortalItem> f){return new PageResponse<>(x.getContent().stream().map(f).toList(),x.getNumber(),x.getSize(),x.getTotalElements(),x.getTotalPages());}
}
