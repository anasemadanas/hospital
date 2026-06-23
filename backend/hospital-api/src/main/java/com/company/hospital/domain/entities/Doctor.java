package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.DoctorStatus;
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

import java.math.BigDecimal;

@Entity
@Table(name = "DOCTOR")
public class Doctor extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "doctor_seq")
    @SequenceGenerator(name = "doctor_seq", sequenceName = "DOCTOR_SEQ", allocationSize = 50)
    @Column(name = "DOCTOR_ID")
    private Long id;

    @Column(name = "DOCTOR_NUMBER", nullable = false, unique = true, length = 40)
    private String doctorNumber;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "STAFF_ID", nullable = false, unique = true)
    private Staff staff;

    @Column(name = "SPECIALTY", nullable = false, length = 160)
    private String specialty;

    @Column(name = "MEDICAL_LICENSE_NUMBER", nullable = false, unique = true, length = 120)
    private String medicalLicenseNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CLINIC_DEPARTMENT_ID", nullable = false)
    private Department clinicDepartment;

    @Column(name = "CONSULTATION_FEE", precision = 19, scale = 4)
    private BigDecimal consultationFee;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private DoctorStatus status;

    protected Doctor() {
    }

    public Doctor(String doctorNumber, Staff staff, String specialty, String medicalLicenseNumber, Department clinicDepartment, BigDecimal consultationFee, DoctorStatus status) {
        this.doctorNumber = doctorNumber;
        this.staff = staff;
        this.specialty = specialty;
        this.medicalLicenseNumber = medicalLicenseNumber;
        this.clinicDepartment = clinicDepartment;
        this.consultationFee = consultationFee;
        this.status = status;
    }

    public void update(String specialty, String medicalLicenseNumber, Department clinicDepartment, BigDecimal consultationFee, DoctorStatus status) {
        this.specialty = specialty;
        this.medicalLicenseNumber = medicalLicenseNumber;
        this.clinicDepartment = clinicDepartment;
        this.consultationFee = consultationFee;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getDoctorNumber() {
        return doctorNumber;
    }

    public Staff getStaff() {
        return staff;
    }

    public String getSpecialty() {
        return specialty;
    }

    public String getMedicalLicenseNumber() {
        return medicalLicenseNumber;
    }

    public Department getClinicDepartment() {
        return clinicDepartment;
    }

    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    public DoctorStatus getStatus() {
        return status;
    }
}

