package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.NurseStatus;
import com.company.hospital.domain.enums.ShiftType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "NURSE")
public class Nurse extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "nurse_seq")
    @SequenceGenerator(name = "nurse_seq", sequenceName = "NURSE_SEQ", allocationSize = 50)
    @Column(name = "NURSE_ID")
    private Long id;

    @Column(name = "NURSE_NUMBER", nullable = false, unique = true, length = 40)
    private String nurseNumber;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "STAFF_ID", nullable = false, unique = true)
    private Staff staff;

    @Column(name = "NURSING_LICENSE_NUMBER", nullable = false, unique = true, length = 120)
    private String nursingLicenseNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ASSIGNED_DEPARTMENT_ID", nullable = false)
    private Department assignedDepartment;

    @Enumerated(EnumType.STRING)
    @Column(name = "SHIFT_TYPE", nullable = false, length = 30)
    private ShiftType shiftType;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private NurseStatus status;

    protected Nurse() {
    }

    public Nurse(String nurseNumber, Staff staff, String nursingLicenseNumber, Department assignedDepartment, ShiftType shiftType, NurseStatus status) {
        this.nurseNumber = nurseNumber;
        this.staff = staff;
        this.nursingLicenseNumber = nursingLicenseNumber;
        this.assignedDepartment = assignedDepartment;
        this.shiftType = shiftType;
        this.status = status;
    }

    public void update(String nursingLicenseNumber, Department assignedDepartment, ShiftType shiftType, NurseStatus status) {
        this.nursingLicenseNumber = nursingLicenseNumber;
        this.assignedDepartment = assignedDepartment;
        this.shiftType = shiftType;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getNurseNumber() {
        return nurseNumber;
    }

    public Staff getStaff() {
        return staff;
    }

    public String getNursingLicenseNumber() {
        return nursingLicenseNumber;
    }

    public Department getAssignedDepartment() {
        return assignedDepartment;
    }

    public ShiftType getShiftType() {
        return shiftType;
    }

    public NurseStatus getStatus() {
        return status;
    }
}

