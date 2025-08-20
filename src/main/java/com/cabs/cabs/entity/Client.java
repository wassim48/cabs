package com.cabs.cabs.entity;

import jakarta.persistence.*;
import java.util.List;
import com.cabs.cabs.entity.Favorite;
import com.cabs.cabs.entity.Appointment;


@Entity
@Table(name = "Client")
public class Client extends User {
    
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Appointment> appointments;
    
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Favorite> favorites;
    
    // Constructors
    public Client() {
        super();
    }
    
    public Client(String fullName, String email, String password, String phoneNumber) {
        super(fullName, email, password, phoneNumber);
    }
    
    // Getters and Setters
    public List<Appointment> getAppointments() { return appointments; }
    public void setAppointments(List<Appointment> appointments) { this.appointments = appointments; }
    
    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
}