package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.EmploymentStatus;
import com.company.hospital.domain.enums.Gender;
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

import java.time.LocalDate;

@Entity
@Table(name = "STAFF")
public class Staff extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "staff_seq")
    @SequenceGenerator(name = "staff_seq", sequenceName = "STAFF_SEQ", allocationSize = 50)
    @Column(name = "STAFF_ID")
    private Long id;

    @Column(name = "STAFF_NUMBER", nullable = false, unique = true, length = 40)
    private String staffNumber;

    @Column(name = "FULL_NAME", nullable = false, length = 220)
    private String fullName;

    @Column(name = "NATIONAL_ID_PASSPORT_NO", nullable = false, unique = true, length = 80)
    private String nationalIdPassportNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "GENDER", nullable = false, length = 20)
    private Gender gender;

    @Column(name = "DATE_OF_BIRTH", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "PHONE_NUMBER", nullable = false, length = 40)
    private String phoneNumber;

    @Column(name = "EMAIL", length = 160)
    private String email;

    @Column(name = "ADDRESS", length = 500)
    private String address;

    @Column(name = "HIRE_DATE", nullable = false)
    private LocalDate hireDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "EMPLOYMENT_STATUS", nullable = false, length = 30)
    private EmploymentStatus employmentStatus;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "DEPARTMENT_ID", nullable = false)
    private Department department;

    @Column(name = "JOB_TITLE", nullable = false, length = 160)
    private String jobTitle;

    protected Staff() {
    }

    public Staff(String staffNumber, String fullName, String nationalIdPassportNumber, Gender gender, LocalDate dateOfBirth, String phoneNumber, String email, String address, LocalDate hireDate, EmploymentStatus employmentStatus, Department department, String jobTitle) {
        this.staffNumber = staffNumber;
        this.fullName = fullName;
        this.nationalIdPassportNumber = nationalIdPassportNumber;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.hireDate = hireDate;
        this.employmentStatus = employmentStatus;
        this.department = department;
        this.jobTitle = jobTitle;
    }

    public void update(String fullName, String nationalIdPassportNumber, Gender gender, LocalDate dateOfBirth, String phoneNumber, String email, String address, LocalDate hireDate, EmploymentStatus employmentStatus, Department department, String jobTitle) {
        this.fullName = fullName;
        this.nationalIdPassportNumber = nationalIdPassportNumber;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
        this.hireDate = hireDate;
        this.employmentStatus = employmentStatus;
        this.department = department;
        this.jobTitle = jobTitle;
    }

    public Long getId() {
        return id;
    }

    public String getStaffNumber() {
        return staffNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public String getNationalIdPassportNumber() {
        return nationalIdPassportNumber;
    }

    public Gender getGender() {
        return gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }

    public Department getDepartment() {
        return department;
    }

    public String getJobTitle() {
        return jobTitle;
    }
}

