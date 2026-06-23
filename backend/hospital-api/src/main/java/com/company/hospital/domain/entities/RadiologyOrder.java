package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.RadiologyOrderStatus;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="RADIOLOGY_ORDER")
public class RadiologyOrder extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="radiology_order_seq") @SequenceGenerator(name="radiology_order_seq",sequenceName="RADIOLOGY_ORDER_SEQ",allocationSize=50) @Column(name="RADIOLOGY_ORDER_ID") private Long id;
    @Column(name="RADIOLOGY_ORDER_NUMBER",nullable=false,unique=true,length=40) private String radiologyOrderNumber;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="PATIENT_ID",nullable=false) private Patient patient;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="DOCTOR_ID",nullable=false) private Doctor doctor;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="VISIT_ID") private Visit visit;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="RADIOLOGY_EXAM_ID",nullable=false) private RadiologyExam exam;
    @Column(name="ORDER_DATE",nullable=false) private LocalDate orderDate;
    @Enumerated(EnumType.STRING) @Column(name="STATUS",nullable=false,length=30) private RadiologyOrderStatus status;
    @Column(name="CLINICAL_NOTES",length=1000) private String clinicalNotes;
    protected RadiologyOrder(){} public RadiologyOrder(String no,Patient p,Doctor d,Visit v,RadiologyExam exam,String notes){this.radiologyOrderNumber=no;this.patient=p;this.doctor=d;this.visit=v;this.exam=exam;this.clinicalNotes=notes;this.orderDate=LocalDate.now();this.status=RadiologyOrderStatus.ORDERED;}
    public void changeStatus(RadiologyOrderStatus s){this.status=s;} public Long getId(){return id;} public String getRadiologyOrderNumber(){return radiologyOrderNumber;} public Patient getPatient(){return patient;} public Doctor getDoctor(){return doctor;} public Visit getVisit(){return visit;} public RadiologyExam getExam(){return exam;} public LocalDate getOrderDate(){return orderDate;} public RadiologyOrderStatus getStatus(){return status;} public String getClinicalNotes(){return clinicalNotes;}
}

