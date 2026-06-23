package com.company.hospital.domain.entities;

import jakarta.persistence.*;

@Entity @Table(name="LAB_ORDER_ITEM")
public class LabOrderItem extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="lab_order_item_seq") @SequenceGenerator(name="lab_order_item_seq",sequenceName="LAB_ORDER_ITEM_SEQ",allocationSize=50) @Column(name="LAB_ORDER_ITEM_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="LAB_ORDER_ID",nullable=false) private LabOrder labOrder;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="LAB_TEST_ID",nullable=false) private LabTest labTest;
    protected LabOrderItem(){} public LabOrderItem(LabTest labTest){this.labTest=labTest;} void assignOrder(LabOrder order){this.labOrder=order;}
    public Long getId(){return id;} public LabOrder getLabOrder(){return labOrder;} public LabTest getLabTest(){return labTest;}
}

