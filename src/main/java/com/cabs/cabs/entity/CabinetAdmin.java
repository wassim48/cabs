package com.cabs.cabs.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "CabinetsAdmin")
public class CabinetAdmin extends User {
    
    @OneToMany(mappedBy = "cabinetAdmin", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Cabinet> cabinets;
    
    // Constructors
    public CabinetAdmin() {
        super();
    }
    
    public CabinetAdmin(String fullName, String email, String password, String phoneNumber) {
        super(fullName, email, password, phoneNumber);
    }
    
    // Getters and Setters
    public List<Cabinet> getCabinets() { return cabinets; }
    public void setCabinets(List<Cabinet> cabinets) { this.cabinets = cabinets; }
}
