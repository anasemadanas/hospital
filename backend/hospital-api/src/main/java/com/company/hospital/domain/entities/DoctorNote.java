package com.company.hospital.domain.entities;

import jakarta.persistence.*;

@Entity @Table(name="DOCTOR_NOTE")
public class DoctorNote extends AuditableEntity {
    @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="doctor_note_seq") @SequenceGenerator(name="doctor_note_seq", sequenceName="DOCTOR_NOTE_SEQ", allocationSize=50) @Column(name="DOCTOR_NOTE_ID") private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="VISIT_ID", nullable=false) private Visit visit;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="DOCTOR_ID", nullable=false) private Doctor doctor;
    @Column(name="NOTE_TEXT", nullable=false, length=4000) private String noteText;
    protected DoctorNote(){} public DoctorNote(Visit visit, Doctor doctor, String noteText){this.visit=visit;this.doctor=doctor;this.noteText=noteText;}
    public Long getId(){return id;} public Visit getVisit(){return visit;} public Doctor getDoctor(){return doctor;} public String getNoteText(){return noteText;}
}

