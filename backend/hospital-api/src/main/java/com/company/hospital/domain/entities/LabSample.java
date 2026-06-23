package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="LAB_SAMPLE")
public class LabSample extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="lab_sample_seq") @SequenceGenerator(name="lab_sample_seq",sequenceName="LAB_SAMPLE_SEQ",allocationSize=50) @Column(name="LAB_SAMPLE_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="LAB_ORDER_ID",nullable=false) private LabOrder labOrder;
    @Column(name="SAMPLE_NUMBER",nullable=false,unique=true,length=40) private String sampleNumber;
    @Column(name="SAMPLE_TYPE",length=120) private String sampleType;
    @Column(name="COLLECTED_AT",nullable=false) private Instant collectedAt;
    protected LabSample(){} public LabSample(LabOrder labOrder,String sampleNumber,String sampleType){this.labOrder=labOrder;this.sampleNumber=sampleNumber;this.sampleType=sampleType;this.collectedAt=Instant.now();}
    public Long getId(){return id;} public LabOrder getLabOrder(){return labOrder;} public String getSampleNumber(){return sampleNumber;} public String getSampleType(){return sampleType;} public Instant getCollectedAt(){return collectedAt;}
}

