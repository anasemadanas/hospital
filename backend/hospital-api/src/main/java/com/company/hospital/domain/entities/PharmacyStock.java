package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="PHARMACY_STOCK")
public class PharmacyStock extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="pharmacy_stock_seq") @SequenceGenerator(name="pharmacy_stock_seq", sequenceName="PHARMACY_STOCK_SEQ", allocationSize=50) @Column(name="PHARMACY_STOCK_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="MEDICINE_ID", nullable=false) private Medicine medicine;
    @Column(name="BATCH_NUMBER", nullable=false, length=120) private String batchNumber;
    @Column(name="EXPIRY_DATE", nullable=false) private LocalDate expiryDate;
    @Column(name="QUANTITY", nullable=false, precision=19, scale=4) private BigDecimal quantity;
    protected PharmacyStock(){} public PharmacyStock(Medicine medicine,String batchNumber,LocalDate expiryDate,BigDecimal quantity){this.medicine=medicine;this.batchNumber=batchNumber;this.expiryDate=expiryDate;this.quantity=quantity;}
    public void add(BigDecimal qty){this.quantity=this.quantity.add(qty);} public void subtract(BigDecimal qty){this.quantity=this.quantity.subtract(qty);} public void setQuantity(BigDecimal quantity){this.quantity=quantity;}
    public Long getId(){return id;} public Medicine getMedicine(){return medicine;} public String getBatchNumber(){return batchNumber;} public LocalDate getExpiryDate(){return expiryDate;} public BigDecimal getQuantity(){return quantity;}
}

