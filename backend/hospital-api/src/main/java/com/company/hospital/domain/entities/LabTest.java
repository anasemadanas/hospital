package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="LAB_TEST")
public class LabTest extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="lab_test_seq") @SequenceGenerator(name="lab_test_seq",sequenceName="LAB_TEST_SEQ",allocationSize=50) @Column(name="LAB_TEST_ID") private Long id;
    @Column(name="TEST_CODE",nullable=false,unique=true,length=60) private String testCode;
    @Column(name="TEST_NAME",nullable=false,length=220) private String testName;
    @Column(name="SAMPLE_TYPE",length=120) private String sampleType;
    @Column(name="REFERENCE_RANGE",length=200) private String referenceRange;
    @Column(name="PRICE",precision=19,scale=4) private BigDecimal price;
    @Column(name="ACTIVE",nullable=false) private boolean active=true;
    protected LabTest(){} public LabTest(String testCode,String testName,String sampleType,String referenceRange,BigDecimal price){this.testCode=testCode;this.testName=testName;this.sampleType=sampleType;this.referenceRange=referenceRange;this.price=price;}
    public void update(String testCode,String testName,String sampleType,String referenceRange,BigDecimal price,boolean active){this.testCode=testCode;this.testName=testName;this.sampleType=sampleType;this.referenceRange=referenceRange;this.price=price;this.active=active;}
    public Long getId(){return id;} public String getTestCode(){return testCode;} public String getTestName(){return testName;} public String getSampleType(){return sampleType;} public String getReferenceRange(){return referenceRange;} public BigDecimal getPrice(){return price;} public boolean isActive(){return active;}
}

