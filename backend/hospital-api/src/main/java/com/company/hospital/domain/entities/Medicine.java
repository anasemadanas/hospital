package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.MedicineStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="MEDICINE")
public class Medicine extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="medicine_seq") @SequenceGenerator(name="medicine_seq", sequenceName="MEDICINE_SEQ", allocationSize=50) @Column(name="MEDICINE_ID") private Long id;
    @Column(name="MEDICINE_CODE", nullable=false, unique=true, length=60) private String medicineCode;
    @Column(name="MEDICINE_NAME", nullable=false, length=220) private String medicineName;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="MEDICINE_CATEGORY_ID", nullable=false) private MedicineCategory category;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="MEDICINE_UNIT_ID", nullable=false) private MedicineUnit unit;
    @Column(name="GENERIC_NAME", length=220) private String genericName;
    @Column(name="STRENGTH", length=120) private String strength;
    @Column(name="MINIMUM_STOCK", nullable=false, precision=19, scale=4) private BigDecimal minimumStock;
    @Enumerated(EnumType.STRING) @Column(name="STATUS", nullable=false, length=30) private MedicineStatus status;
    protected Medicine(){} public Medicine(String medicineCode,String medicineName,MedicineCategory category,MedicineUnit unit,String genericName,String strength,BigDecimal minimumStock,MedicineStatus status){this.medicineCode=medicineCode;this.medicineName=medicineName;this.category=category;this.unit=unit;this.genericName=genericName;this.strength=strength;this.minimumStock=minimumStock;this.status=status;}
    public void update(String medicineCode,String medicineName,MedicineCategory category,MedicineUnit unit,String genericName,String strength,BigDecimal minimumStock,MedicineStatus status){this.medicineCode=medicineCode;this.medicineName=medicineName;this.category=category;this.unit=unit;this.genericName=genericName;this.strength=strength;this.minimumStock=minimumStock;this.status=status;}
    public Long getId(){return id;} public String getMedicineCode(){return medicineCode;} public String getMedicineName(){return medicineName;} public MedicineCategory getCategory(){return category;} public MedicineUnit getUnit(){return unit;} public String getGenericName(){return genericName;} public String getStrength(){return strength;} public BigDecimal getMinimumStock(){return minimumStock;} public MedicineStatus getStatus(){return status;}
}

