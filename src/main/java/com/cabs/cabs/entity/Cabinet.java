package com.cabs.cabs.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "Cabinet")
public class Cabinet {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "label", nullable = false)
    private String label;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "address")
    private String address;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "phone_number")
    private String phoneNumber;
    
    @Column(name = "logo")
    private String logo;
    
    @Column(name = "is_open")
    private Boolean isOpen = true;
    
    // Foreign Key to CabinetAdmin
    @Column(name = "cabinet_admin_id")
    private UUID cabinetAdminId;
    
    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cabinet_admin_id", insertable = false, updatable = false)
    private CabinetAdmin cabinetAdmin;
    
    @OneToMany(mappedBy = "cabinet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CabinetManager> cabinetManagers;
    
    @OneToMany(mappedBy = "cabinet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Appointment> appointments;
    
    @OneToMany(mappedBy = "cabinet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Availability> availabilities;
    
    @OneToMany(mappedBy = "cabinet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reason> reasons;
    
    @OneToMany(mappedBy = "cabinet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Favorite> favorites;
    
    @OneToMany(mappedBy = "cabinet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Rating> ratings;
    
    // Constructors
    public Cabinet() {}
    
    public Cabinet(String label, String address, String email, String phoneNumber) {
        this.label = label;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }
    
    public Boolean getIsOpen() { return isOpen; }
    public void setIsOpen(Boolean isOpen) { this.isOpen = isOpen; }
    
    public UUID getCabinetAdminId() { return cabinetAdminId; }
    public void setCabinetAdminId(UUID cabinetAdminId) { this.cabinetAdminId = cabinetAdminId; }
    
    public CabinetAdmin getCabinetAdmin() { return cabinetAdmin; }
    public void setCabinetAdmin(CabinetAdmin cabinetAdmin) { this.cabinetAdmin = cabinetAdmin; }
    
    public List<CabinetManager> getCabinetManagers() { return cabinetManagers; }
    public void setCabinetManagers(List<CabinetManager> cabinetManagers) { this.cabinetManagers = cabinetManagers; }
    
    public List<Appointment> getAppointments() { return appointments; }
    public void setAppointments(List<Appointment> appointments) { this.appointments = appointments; }
    
    public List<Availability> getAvailabilities() { return availabilities; }
    public void setAvailabilities(List<Availability> availabilities) { this.availabilities = availabilities; }
    
    public List<Reason> getReasons() { return reasons; }
    public void setReasons(List<Reason> reasons) { this.reasons = reasons; }
    
    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
    
    public List<Rating> getRatings() { return ratings; }
    public void setRatings(List<Rating> ratings) { this.ratings = ratings; }
}