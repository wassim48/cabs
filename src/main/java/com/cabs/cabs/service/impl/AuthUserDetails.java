package com.cabs.cabs.service.impl;

import com.cabs.cabs.entity.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class AuthUserDetails implements UserDetails {
    private final User user;

    public AuthUserDetails(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        String role = switch (user) {
            case Client c          -> "ROLE_CLIENT";
            case CabinetAdmin ca   -> "ROLE_CABINET_ADMIN";
            case CabinetManager cm -> "ROLE_CABINET_MANAGER";
            case PlatformAdmin pa  -> "ROLE_PLATFORM_ADMIN";
            default                -> "ROLE_USER";
        };

        return List.of(new SimpleGrantedAuthority(role));
    }


    public UUID getUserId() { return user.getId(); }

    @Override
    public String getPassword() { return user.getPassword(); }

    @Override
    public String getUsername() { return user.getEmail(); } // 👈 use email

    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return true; }
}
