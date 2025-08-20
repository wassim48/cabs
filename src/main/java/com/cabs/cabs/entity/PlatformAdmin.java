package com.cabs.cabs.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "platform_admins")
public class PlatformAdmin extends User {
    
    // Constructors
    public PlatformAdmin() {
        super();
    }
    
    public PlatformAdmin(String fullName, String email, String password, String phoneNumber) {
        super(fullName, email, password, phoneNumber);
    }
}
