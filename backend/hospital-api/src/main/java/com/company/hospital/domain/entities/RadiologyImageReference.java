package com.company.hospital.domain.entities;

import jakarta.persistence.*;

@Entity @Table(name="RADIOLOGY_IMAGE_REFERENCE")
public class RadiologyImageReference extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="radiology_image_reference_seq") @SequenceGenerator(name="radiology_image_reference_seq",sequenceName="RADIOLOGY_IMAGE_REFERENCE_SEQ",allocationSize=50) @Column(name="IMAGE_REFERENCE_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="RADIOLOGY_RESULT_ID",nullable=false) private RadiologyResult radiologyResult;
    @Column(name="REFERENCE_TYPE",nullable=false,length=60) private String referenceType;
    @Column(name="EXTERNAL_REFERENCE",nullable=false,length=500) private String externalReference;
    @Column(name="DESCRIPTION",length=500) private String description;
    protected RadiologyImageReference(){} public RadiologyImageReference(String type,String externalReference,String description){this.referenceType=type;this.externalReference=externalReference;this.description=description;}
    void assignResult(RadiologyResult result){this.radiologyResult=result;} public Long getId(){return id;} public String getReferenceType(){return referenceType;} public String getExternalReference(){return externalReference;} public String getDescription(){return description;}
}

