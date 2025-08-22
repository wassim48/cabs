package com.cabs.cabs.repository;

import com.cabs.cabs.entity.PlatformAdmin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PlatformAdminRepository extends JpaRepository<PlatformAdmin, UUID> {
    // Inherits all basic CRUD methods from JpaRepository
}