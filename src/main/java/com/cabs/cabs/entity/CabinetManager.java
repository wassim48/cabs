package com.cabs.cabs.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cabinet_managers")
public class CabinetManager extends User {

    @Column(name = "cabinet_id")
    private Integer cabinetId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cabinet_id", insertable = false, updatable = false)
    private Cabinet cabinet;

    // Constructors
    public CabinetManager() {
        super();
    }
    
    public CabinetManager(String fullName, String email, String password, String phoneNumber, Integer cabinetId) {
        super(fullName, email, password, phoneNumber);
        this.cabinetId = cabinetId;
    }

    // Getters and Setters
    public Integer getCabinetId() { return cabinetId; }
    public void setCabinetId(Integer cabinetId) { this.cabinetId = cabinetId; }
    
    public Cabinet getCabinet() { return cabinet; }
    public void setCabinet(Cabinet cabinet) { this.cabinet = cabinet; }
}
