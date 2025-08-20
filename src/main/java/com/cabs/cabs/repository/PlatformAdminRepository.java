package com.cabs.cabs.repository;

import com.cabs.cabs.entity.PlatformAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface PlatformAdminRepository extends JpaRepository<PlatformAdmin, UUID> {
    // Inherits all basic CRUD methods from JpaRepository
    // findAll(), findById(), save(), deleteById(), etc.
}