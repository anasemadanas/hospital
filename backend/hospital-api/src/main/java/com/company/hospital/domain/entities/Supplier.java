package com.company.hospital.domain.entities;

import jakarta.persistence.*;

@Entity @Table(name="SUPPLIER")
public class Supplier extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="supplier_seq") @SequenceGenerator(name="supplier_seq", sequenceName="SUPPLIER_SEQ", allocationSize=50) @Column(name="SUPPLIER_ID") private Long id;
    @Column(name="SUPPLIER_CODE", nullable=false, unique=true, length=50) private String supplierCode;
    @Column(name="SUPPLIER_NAME", nullable=false, length=180) private String supplierName;
    @Column(name="PHONE_NUMBER", length=40) private String phoneNumber;
    @Column(name="EMAIL", length=160) private String email;
    @Column(name="ADDRESS", length=500) private String address;
    protected Supplier(){} public Supplier(String supplierCode,String supplierName,String phoneNumber,String email,String address){this.supplierCode=supplierCode;this.supplierName=supplierName;this.phoneNumber=phoneNumber;this.email=email;this.address=address;}
    public void update(String supplierCode,String supplierName,String phoneNumber,String email,String address){this.supplierCode=supplierCode;this.supplierName=supplierName;this.phoneNumber=phoneNumber;this.email=email;this.address=address;}
    public Long getId(){return id;} public String getSupplierCode(){return supplierCode;} public String getSupplierName(){return supplierName;} public String getPhoneNumber(){return phoneNumber;} public String getEmail(){return email;} public String getAddress(){return address;}
}

