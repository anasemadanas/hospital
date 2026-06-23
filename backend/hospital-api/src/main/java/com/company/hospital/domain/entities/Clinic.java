package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.ClinicStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "CLINIC")
public class Clinic extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "clinic_seq")
    @SequenceGenerator(name = "clinic_seq", sequenceName = "CLINIC_SEQ", allocationSize = 50)
    @Column(name = "CLINIC_ID")
    private Long id;

    @Column(name = "CLINIC_CODE", nullable = false, unique = true, length = 50)
    private String clinicCode;

    @Column(name = "CLINIC_NAME", nullable = false, length = 180)
    private String clinicName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "DEPARTMENT_ID", nullable = false)
    private Department department;

    @Column(name = "LOCATION", length = 200)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private ClinicStatus status;

    protected Clinic() {}

    public Clinic(String clinicCode, String clinicName, Department department, String location, ClinicStatus status) {
        this.clinicCode = clinicCode;
        this.clinicName = clinicName;
        this.department = department;
        this.location = location;
        this.status = status;
    }

    public void update(String clinicCode, String clinicName, Department department, String location, ClinicStatus status) {
        this.clinicCode = clinicCode;
        this.clinicName = clinicName;
        this.department = department;
        this.location = location;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getClinicCode() { return clinicCode; }
    public String getClinicName() { return clinicName; }
    public Department getDepartment() { return department; }
    public String getLocation() { return location; }
    public ClinicStatus getStatus() { return status; }
}

