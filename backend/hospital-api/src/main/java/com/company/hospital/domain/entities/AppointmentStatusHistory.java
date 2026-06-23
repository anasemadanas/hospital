package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.AppointmentStatus;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "APPOINTMENT_STATUS_HISTORY")
public class AppointmentStatusHistory extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "appointment_status_history_seq")
    @SequenceGenerator(name = "appointment_status_history_seq", sequenceName = "APPOINTMENT_STATUS_HISTORY_SEQ", allocationSize = 50)
    @Column(name = "STATUS_HISTORY_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "APPOINTMENT_ID", nullable = false)
    private Appointment appointment;

    @Enumerated(EnumType.STRING)
    @Column(name = "FROM_STATUS", length = 30)
    private AppointmentStatus fromStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "TO_STATUS", nullable = false, length = 30)
    private AppointmentStatus toStatus;

    @Column(name = "CHANGE_REASON", length = 500)
    private String changeReason;

    @Column(name = "CHANGED_AT", nullable = false)
    private Instant changedAt;

    protected AppointmentStatusHistory() {}

    public AppointmentStatusHistory(Appointment appointment, AppointmentStatus fromStatus, AppointmentStatus toStatus, String changeReason) {
        this.appointment = appointment; this.fromStatus = fromStatus; this.toStatus = toStatus; this.changeReason = changeReason; this.changedAt = Instant.now();
    }
}

