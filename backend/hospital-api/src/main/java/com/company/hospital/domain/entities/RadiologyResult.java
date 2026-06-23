package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.RadiologyResultStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;

@Entity @Table(name="RADIOLOGY_RESULT")
public class RadiologyResult extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="radiology_result_seq") @SequenceGenerator(name="radiology_result_seq",sequenceName="RADIOLOGY_RESULT_SEQ",allocationSize=50) @Column(name="RADIOLOGY_RESULT_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="RADIOLOGY_ORDER_ID",nullable=false) private RadiologyOrder radiologyOrder;
    @Column(name="REPORT_TEXT",nullable=false,length=4000) private String reportText;
    @Column(name="IMPRESSION",length=2000) private String impression;
    @Enumerated(EnumType.STRING) @Column(name="STATUS",nullable=false,length=30) private RadiologyResultStatus status;
    @Column(name="RECORDED_AT",nullable=false) private Instant recordedAt;
    @Column(name="APPROVED_AT") private Instant approvedAt;
    @OneToMany(mappedBy="radiologyResult",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.LAZY) private List<RadiologyImageReference> imageReferences=new ArrayList<>();
    protected RadiologyResult(){} public RadiologyResult(RadiologyOrder order,String report,String impression){this.radiologyOrder=order;this.reportText=report;this.impression=impression;this.status=RadiologyResultStatus.RECORDED;this.recordedAt=Instant.now();}
    public void addImage(RadiologyImageReference ref){ref.assignResult(this);imageReferences.add(ref);} public void approve(){this.status=RadiologyResultStatus.APPROVED;this.approvedAt=Instant.now();}
    public Long getId(){return id;} public RadiologyOrder getRadiologyOrder(){return radiologyOrder;} public String getReportText(){return reportText;} public String getImpression(){return impression;} public RadiologyResultStatus getStatus(){return status;} public Instant getRecordedAt(){return recordedAt;} public Instant getApprovedAt(){return approvedAt;} public List<RadiologyImageReference> getImageReferences(){return imageReferences;}
}

