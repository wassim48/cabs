package com.cabs.cabs.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "favorites")
public class Favorite {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "client_id")
    private UUID clientId;
    
    @Column(name = "cabinet_id")
    private Integer cabinetId;
    
    @Column(name = "added_on")
    private LocalDateTime addedOn;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", insertable = false, updatable = false)
    private Client client;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cabinet_id", insertable = false, updatable = false)
    private Cabinet cabinet;
    
    // Constructors
    public Favorite() {}
    
    public Favorite(UUID clientId, Integer cabinetId, LocalDateTime addedOn) {
        this.clientId = clientId;
        this.cabinetId = cabinetId;
        this.addedOn = addedOn;
    }
    
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public UUID getClientId() { return clientId; }
    public void setClientId(UUID clientId) { this.clientId = clientId; }
    
    public Integer getCabinetId() { return cabinetId; }
    public void setCabinetId(Integer cabinetId) { this.cabinetId = cabinetId; }
    
    public LocalDateTime getAddedOn() { return addedOn; }
    public void setAddedOn(LocalDateTime addedOn) { this.addedOn = addedOn; }
    
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    
    public Cabinet getCabinet() { return cabinet; }
    public void setCabinet(Cabinet cabinet) { this.cabinet = cabinet; }
}