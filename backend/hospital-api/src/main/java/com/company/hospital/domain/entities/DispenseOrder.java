package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.DispenseOrderStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;

@Entity @Table(name="DISPENSE_ORDER")
public class DispenseOrder extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="dispense_order_seq") @SequenceGenerator(name="dispense_order_seq", sequenceName="DISPENSE_ORDER_SEQ", allocationSize=50) @Column(name="DISPENSE_ORDER_ID") private Long id;
    @Column(name="DISPENSE_ORDER_NUMBER", nullable=false, unique=true, length=40) private String dispenseOrderNumber;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="PRESCRIPTION_ID", nullable=false) private Prescription prescription;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="PATIENT_ID", nullable=false) private Patient patient;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="DOCTOR_ID", nullable=false) private Doctor doctor;
    @Column(name="DISPENSED_AT") private Instant dispensedAt;
    @Enumerated(EnumType.STRING) @Column(name="STATUS", nullable=false, length=30) private DispenseOrderStatus status;
    @OneToMany(mappedBy="dispenseOrder", cascade=CascadeType.ALL, orphanRemoval=true, fetch=FetchType.LAZY) private List<DispenseOrderItem> items = new ArrayList<>();
    protected DispenseOrder(){} public DispenseOrder(String dispenseOrderNumber, Prescription prescription){this.dispenseOrderNumber=dispenseOrderNumber;this.prescription=prescription;this.patient=prescription.getPatient();this.doctor=prescription.getDoctor();this.status=DispenseOrderStatus.CREATED;}
    public void addItem(DispenseOrderItem item){item.assignOrder(this);items.add(item);} public void markDispensed(){this.status=DispenseOrderStatus.DISPENSED;this.dispensedAt=Instant.now();}
    public Long getId(){return id;} public String getDispenseOrderNumber(){return dispenseOrderNumber;} public Prescription getPrescription(){return prescription;} public Patient getPatient(){return patient;} public Doctor getDoctor(){return doctor;} public Instant getDispensedAt(){return dispensedAt;} public DispenseOrderStatus getStatus(){return status;} public List<DispenseOrderItem> getItems(){return items;}
}

