package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="DISPENSE_ORDER_ITEM")
public class DispenseOrderItem extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="dispense_order_item_seq") @SequenceGenerator(name="dispense_order_item_seq", sequenceName="DISPENSE_ORDER_ITEM_SEQ", allocationSize=50) @Column(name="DISPENSE_ORDER_ITEM_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="DISPENSE_ORDER_ID", nullable=false) private DispenseOrder dispenseOrder;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="MEDICINE_ID", nullable=false) private Medicine medicine;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="PHARMACY_STOCK_ID", nullable=false) private PharmacyStock stock;
    @Column(name="QUANTITY", nullable=false, precision=19, scale=4) private BigDecimal quantity;
    protected DispenseOrderItem(){} public DispenseOrderItem(Medicine medicine, PharmacyStock stock, BigDecimal quantity){this.medicine=medicine;this.stock=stock;this.quantity=quantity;}
    void assignOrder(DispenseOrder order){this.dispenseOrder=order;}
    public Long getId(){return id;} public Medicine getMedicine(){return medicine;} public PharmacyStock getStock(){return stock;} public BigDecimal getQuantity(){return quantity;}
}

