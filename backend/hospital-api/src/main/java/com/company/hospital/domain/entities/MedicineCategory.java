package com.company.hospital.domain.entities;

import jakarta.persistence.*;

@Entity @Table(name="MEDICINE_CATEGORY")
public class MedicineCategory extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="medicine_category_seq") @SequenceGenerator(name="medicine_category_seq", sequenceName="MEDICINE_CATEGORY_SEQ", allocationSize=50) @Column(name="MEDICINE_CATEGORY_ID") private Long id;
    @Column(name="CATEGORY_CODE", nullable=false, unique=true, length=50) private String categoryCode;
    @Column(name="CATEGORY_NAME", nullable=false, length=160) private String categoryName;
    protected MedicineCategory(){} public MedicineCategory(String categoryCode,String categoryName){this.categoryCode=categoryCode;this.categoryName=categoryName;}
    public void update(String categoryCode,String categoryName){this.categoryCode=categoryCode;this.categoryName=categoryName;}
    public Long getId(){return id;} public String getCategoryCode(){return categoryCode;} public String getCategoryName(){return categoryName;}
}

