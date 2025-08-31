package com.cabs.cabs.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "Appointment")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "status")
    private String status;

    @Column(name = "client_id")
    private UUID clientId;

    @Column(name = "cabinet_id")
    private Integer cabinetId;

    @Column(name = "tracking_code")
    private String trackingCode;

    @Column(name = "reason_id")
    private Integer reasonId;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;

    @Column(name = "scheduled_at", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date scheduledAt;   // <-- the date/time of the appointment

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", insertable = false, updatable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cabinet_id", insertable = false, updatable = false)
    private Cabinet cabinet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reason_id", insertable = false, updatable = false)
    private Reason reason;

    // Constructors
    public Appointment() {}

    public Appointment(String status, UUID clientId, Integer cabinetId, String trackingCode, Integer reasonId, Date scheduledAt) {
        this.status = status;
        this.clientId = clientId;
        this.cabinetId = cabinetId;
        this.trackingCode = trackingCode;
        this.reasonId = reasonId;
        this.createdAt = new Date();
        this.scheduledAt = scheduledAt;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public UUID getClientId() { return clientId; }
    public void setClientId(UUID clientId) { this.clientId = clientId; }

    public Integer getCabinetId() { return cabinetId; }
    public void setCabinetId(Integer cabinetId) { this.cabinetId = cabinetId; }

    public String getTrackingCode() { return trackingCode; }
    public void setTrackingCode(String trackingCode) { this.trackingCode = trackingCode; }

    public Integer getReasonId() { return reasonId; }
    public void setReasonId(Integer reasonId) { this.reasonId = reasonId; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public Cabinet getCabinet() { return cabinet; }
    public void setCabinet(Cabinet cabinet) { this.cabinet = cabinet; }

    public Reason getReason() { return reason; }
    public void setReason(Reason reason) { this.reason = reason; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(Date scheduledAt) { this.scheduledAt = scheduledAt; }
}
