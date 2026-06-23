package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.ClinicRoomStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "CLINIC_ROOM")
public class ClinicRoom extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "clinic_room_seq")
    @SequenceGenerator(name = "clinic_room_seq", sequenceName = "CLINIC_ROOM_SEQ", allocationSize = 50)
    @Column(name = "CLINIC_ROOM_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CLINIC_ID", nullable = false)
    private Clinic clinic;

    @Column(name = "ROOM_CODE", nullable = false, length = 50)
    private String roomCode;

    @Column(name = "ROOM_NAME", nullable = false, length = 120)
    private String roomName;

    @Column(name = "LOCATION", length = 200)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private ClinicRoomStatus status;

    protected ClinicRoom() {}

    public ClinicRoom(Clinic clinic, String roomCode, String roomName, String location, ClinicRoomStatus status) {
        this.clinic = clinic;
        this.roomCode = roomCode;
        this.roomName = roomName;
        this.location = location;
        this.status = status;
    }

    public void update(Clinic clinic, String roomCode, String roomName, String location, ClinicRoomStatus status) {
        this.clinic = clinic;
        this.roomCode = roomCode;
        this.roomName = roomName;
        this.location = location;
        this.status = status;
    }

    public Long getId() { return id; }
    public Clinic getClinic() { return clinic; }
    public String getRoomCode() { return roomCode; }
    public String getRoomName() { return roomName; }
    public String getLocation() { return location; }
    public ClinicRoomStatus getStatus() { return status; }
}

