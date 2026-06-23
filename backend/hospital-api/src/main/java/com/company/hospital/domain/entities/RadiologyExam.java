package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="RADIOLOGY_EXAM")
public class RadiologyExam extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="radiology_exam_seq") @SequenceGenerator(name="radiology_exam_seq",sequenceName="RADIOLOGY_EXAM_SEQ",allocationSize=50) @Column(name="RADIOLOGY_EXAM_ID") private Long id;
    @Column(name="EXAM_CODE",nullable=false,unique=true,length=60) private String examCode;
    @Column(name="EXAM_NAME",nullable=false,length=220) private String examName;
    @Column(name="MODALITY",nullable=false,length=80) private String modality;
    @Column(name="PRICE",precision=19,scale=4) private BigDecimal price;
    @Column(name="ACTIVE",nullable=false) private boolean active=true;
    protected RadiologyExam(){} public RadiologyExam(String code,String name,String modality,BigDecimal price){this.examCode=code;this.examName=name;this.modality=modality;this.price=price;}
    public void update(String code,String name,String modality,BigDecimal price,boolean active){this.examCode=code;this.examName=name;this.modality=modality;this.price=price;this.active=active;}
    public Long getId(){return id;} public String getExamCode(){return examCode;} public String getExamName(){return examName;} public String getModality(){return modality;} public BigDecimal getPrice(){return price;} public boolean isActive(){return active;}
}

