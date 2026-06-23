package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="PHARMACY_LOW_STOCK_ALERT")
public class PharmacyLowStockAlert extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="pharmacy_low_stock_alert_seq") @SequenceGenerator(name="pharmacy_low_stock_alert_seq", sequenceName="PHARMACY_LOW_STOCK_ALERT_SEQ", allocationSize=50) @Column(name="LOW_STOCK_ALERT_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="MEDICINE_ID", nullable=false) private Medicine medicine;
    @Column(name="CURRENT_QUANTITY", nullable=false, precision=19, scale=4) private BigDecimal currentQuantity;
    @Column(name="MINIMUM_STOCK", nullable=false, precision=19, scale=4) private BigDecimal minimumStock;
    @Column(name="ALERT_AT", nullable=false) private Instant alertAt;
    protected PharmacyLowStockAlert(){} public PharmacyLowStockAlert(Medicine medicine, BigDecimal currentQuantity){this.medicine=medicine;this.currentQuantity=currentQuantity;this.minimumStock=medicine.getMinimumStock();this.alertAt=Instant.now();}
}

