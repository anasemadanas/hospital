package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.ReminderStatus;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "APPOINTMENT_REMINDER")
public class AppointmentReminder extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "appointment_reminder_seq")
    @SequenceGenerator(name = "appointment_reminder_seq", sequenceName = "APPOINTMENT_REMINDER_SEQ", allocationSize = 50)
    @Column(name = "APPOINTMENT_REMINDER_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "APPOINTMENT_ID", nullable = false)
    private Appointment appointment;

    @Column(name = "PHONE_NUMBER", nullable = false, length = 40)
    private String phoneNumber;

    @Column(name = "MESSAGE", nullable = false, length = 500)
    private String message;

    @Column(name = "SCHEDULED_AT", nullable = false)
    private Instant scheduledAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private ReminderStatus status;

    protected AppointmentReminder() {}

    public AppointmentReminder(Appointment appointment, String phoneNumber, String message, Instant scheduledAt) {
        this.appointment = appointment; this.phoneNumber = phoneNumber; this.message = message; this.scheduledAt = scheduledAt; this.status = ReminderStatus.PENDING;
    }
}

