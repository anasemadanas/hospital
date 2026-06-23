package com.company.hospital.domain.entities;

import jakarta.persistence.*;

@Entity @Table(name="MEDICINE_UNIT")
public class MedicineUnit extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="medicine_unit_seq") @SequenceGenerator(name="medicine_unit_seq", sequenceName="MEDICINE_UNIT_SEQ", allocationSize=50) @Column(name="MEDICINE_UNIT_ID") private Long id;
    @Column(name="UNIT_CODE", nullable=false, unique=true, length=50) private String unitCode;
    @Column(name="UNIT_NAME", nullable=false, length=120) private String unitName;
    protected MedicineUnit(){} public MedicineUnit(String unitCode,String unitName){this.unitCode=unitCode;this.unitName=unitName;}
    public void update(String unitCode,String unitName){this.unitCode=unitCode;this.unitName=unitName;}
    public Long getId(){return id;} public String getUnitCode(){return unitCode;} public String getUnitName(){return unitName;}
}

