package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="VITAL_SIGNS")
public class VitalSigns extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="vital_signs_seq") @SequenceGenerator(name="vital_signs_seq", sequenceName="VITAL_SIGNS_SEQ", allocationSize=50) @Column(name="VITAL_SIGNS_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="VISIT_ID", nullable=false) private Visit visit;
    @Column(name="RECORDED_AT", nullable=false) private Instant recordedAt;
    @Column(name="TEMPERATURE", precision=5, scale=2) private BigDecimal temperature;
    @Column(name="SYSTOLIC_BP") private Integer systolicBloodPressure;
    @Column(name="DIASTOLIC_BP") private Integer diastolicBloodPressure;
    @Column(name="HEART_RATE") private Integer heartRate;
    @Column(name="RESPIRATORY_RATE") private Integer respiratoryRate;
    @Column(name="OXYGEN_SATURATION") private Integer oxygenSaturation;
    @Column(name="WEIGHT", precision=7, scale=2) private BigDecimal weight;
    @Column(name="HEIGHT", precision=7, scale=2) private BigDecimal height;
    protected VitalSigns(){} public VitalSigns(Visit visit, BigDecimal temperature, Integer systolicBloodPressure, Integer diastolicBloodPressure, Integer heartRate, Integer respiratoryRate, Integer oxygenSaturation, BigDecimal weight, BigDecimal height){this.visit=visit;this.recordedAt=Instant.now();this.temperature=temperature;this.systolicBloodPressure=systolicBloodPressure;this.diastolicBloodPressure=diastolicBloodPressure;this.heartRate=heartRate;this.respiratoryRate=respiratoryRate;this.oxygenSaturation=oxygenSaturation;this.weight=weight;this.height=height;}
    public Long getId(){return id;} public Visit getVisit(){return visit;} public Instant getRecordedAt(){return recordedAt;} public BigDecimal getTemperature(){return temperature;} public Integer getSystolicBloodPressure(){return systolicBloodPressure;} public Integer getDiastolicBloodPressure(){return diastolicBloodPressure;} public Integer getHeartRate(){return heartRate;} public Integer getRespiratoryRate(){return respiratoryRate;} public Integer getOxygenSaturation(){return oxygenSaturation;} public BigDecimal getWeight(){return weight;} public BigDecimal getHeight(){return height;}
}

