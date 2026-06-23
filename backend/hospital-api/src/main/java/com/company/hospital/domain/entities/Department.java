package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.DepartmentStatus;
import com.company.hospital.domain.enums.DepartmentType;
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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "DEPARTMENT")
public class Department extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "department_seq")
    @SequenceGenerator(name = "department_seq", sequenceName = "DEPARTMENT_SEQ", allocationSize = 50)
    @Column(name = "DEPARTMENT_ID")
    private Long id;

    @Column(name = "DEPARTMENT_CODE", nullable = false, unique = true, length = 50)
    private String departmentCode;

    @Column(name = "DEPARTMENT_NAME", nullable = false, length = 180)
    private String departmentName;

    @Enumerated(EnumType.STRING)
    @Column(name = "DEPARTMENT_TYPE", nullable = false, length = 40)
    private DepartmentType departmentType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PARENT_DEPARTMENT_ID")
    private Department parentDepartment;

    @Column(name = "LOCATION", length = 200)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private DepartmentStatus status;

    protected Department() {
    }

    public Department(String departmentCode, String departmentName, DepartmentType departmentType, Department parentDepartment, String location, DepartmentStatus status) {
        this.departmentCode = departmentCode;
        this.departmentName = departmentName;
        this.departmentType = departmentType;
        this.parentDepartment = parentDepartment;
        this.location = location;
        this.status = status;
    }

    public void update(String departmentCode, String departmentName, DepartmentType departmentType, Department parentDepartment, String location, DepartmentStatus status) {
        this.departmentCode = departmentCode;
        this.departmentName = departmentName;
        this.departmentType = departmentType;
        this.parentDepartment = parentDepartment;
        this.location = location;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public DepartmentType getDepartmentType() {
        return departmentType;
    }

    public Department getParentDepartment() {
        return parentDepartment;
    }

    public String getLocation() {
        return location;
    }

    public DepartmentStatus getStatus() {
        return status;
    }
}

