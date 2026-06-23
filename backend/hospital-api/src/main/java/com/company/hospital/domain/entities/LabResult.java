package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.LabResultStatus;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="LAB_RESULT")
public class LabResult extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="lab_result_seq") @SequenceGenerator(name="lab_result_seq",sequenceName="LAB_RESULT_SEQ",allocationSize=50) @Column(name="LAB_RESULT_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="LAB_ORDER_ITEM_ID",nullable=false) private LabOrderItem labOrderItem;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="LAB_SAMPLE_ID",nullable=false) private LabSample labSample;
    @Column(name="RESULT_VALUE",nullable=false,length=1000) private String resultValue;
    @Column(name="RESULT_NOTES",length=1000) private String resultNotes;
    @Enumerated(EnumType.STRING) @Column(name="STATUS",nullable=false,length=30) private LabResultStatus status;
    @Column(name="RECORDED_AT",nullable=false) private Instant recordedAt;
    @Column(name="APPROVED_AT") private Instant approvedAt;
    protected LabResult(){} public LabResult(LabOrderItem item,LabSample sample,String value,String notes){this.labOrderItem=item;this.labSample=sample;this.resultValue=value;this.resultNotes=notes;this.status=LabResultStatus.RECORDED;this.recordedAt=Instant.now();}
    public void approve(){this.status=LabResultStatus.APPROVED;this.approvedAt=Instant.now();} public Long getId(){return id;} public LabOrderItem getLabOrderItem(){return labOrderItem;} public LabSample getLabSample(){return labSample;} public String getResultValue(){return resultValue;} public String getResultNotes(){return resultNotes;} public LabResultStatus getStatus(){return status;} public Instant getRecordedAt(){return recordedAt;} public Instant getApprovedAt(){return approvedAt;}
}

