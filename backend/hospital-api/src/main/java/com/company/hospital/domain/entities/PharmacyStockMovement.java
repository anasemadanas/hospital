package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.StockMovementType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="PHARMACY_STOCK_MOVEMENT")
public class PharmacyStockMovement extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="pharmacy_stock_movement_seq") @SequenceGenerator(name="pharmacy_stock_movement_seq", sequenceName="PHARMACY_STOCK_MOVEMENT_SEQ", allocationSize=50) @Column(name="STOCK_MOVEMENT_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="PHARMACY_STOCK_ID", nullable=false) private PharmacyStock stock;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="MEDICINE_ID", nullable=false) private Medicine medicine;
    @Enumerated(EnumType.STRING) @Column(name="MOVEMENT_TYPE", nullable=false, length=30) private StockMovementType movementType;
    @Column(name="QUANTITY", nullable=false, precision=19, scale=4) private BigDecimal quantity;
    @Column(name="MOVEMENT_AT", nullable=false) private Instant movementAt;
    @Column(name="REFERENCE", length=120) private String reference;
    @Column(name="NOTES", length=500) private String notes;
    protected PharmacyStockMovement(){} public PharmacyStockMovement(PharmacyStock stock, StockMovementType movementType, BigDecimal quantity, String reference, String notes){this.stock=stock;this.medicine=stock.getMedicine();this.movementType=movementType;this.quantity=quantity;this.movementAt=Instant.now();this.reference=reference;this.notes=notes;}
    public Long getId(){return id;} public PharmacyStock getStock(){return stock;} public Medicine getMedicine(){return medicine;} public StockMovementType getMovementType(){return movementType;} public BigDecimal getQuantity(){return quantity;} public Instant getMovementAt(){return movementAt;} public String getReference(){return reference;} public String getNotes(){return notes;}
}

