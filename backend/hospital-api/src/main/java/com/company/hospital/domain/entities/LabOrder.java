package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.LabOrderStatus;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;

@Entity @Table(name="LAB_ORDER")
public class LabOrder extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="lab_order_seq") @SequenceGenerator(name="lab_order_seq",sequenceName="LAB_ORDER_SEQ",allocationSize=50) @Column(name="LAB_ORDER_ID") private Long id;
    @Column(name="LAB_ORDER_NUMBER",nullable=false,unique=true,length=40) private String labOrderNumber;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="PATIENT_ID",nullable=false) private Patient patient;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="DOCTOR_ID",nullable=false) private Doctor doctor;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="VISIT_ID") private Visit visit;
    @Column(name="ORDER_DATE",nullable=false) private LocalDate orderDate;
    @Enumerated(EnumType.STRING) @Column(name="STATUS",nullable=false,length=30) private LabOrderStatus status;
    @OneToMany(mappedBy="labOrder",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.LAZY) private List<LabOrderItem> items=new ArrayList<>();
    protected LabOrder(){} public LabOrder(String no,Patient p,Doctor d,Visit v){this.labOrderNumber=no;this.patient=p;this.doctor=d;this.visit=v;this.orderDate=LocalDate.now();this.status=LabOrderStatus.ORDERED;}
    public void addItem(LabOrderItem item){item.assignOrder(this);items.add(item);} public void changeStatus(LabOrderStatus status){this.status=status;}
    public Long getId(){return id;} public String getLabOrderNumber(){return labOrderNumber;} public Patient getPatient(){return patient;} public Doctor getDoctor(){return doctor;} public Visit getVisit(){return visit;} public LocalDate getOrderDate(){return orderDate;} public LabOrderStatus getStatus(){return status;} public List<LabOrderItem> getItems(){return items;}
}

