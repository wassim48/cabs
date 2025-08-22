package com.cabs.cabs.repository;

import com.cabs.cabs.entity.CabinetAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CabinetAdminRepository extends JpaRepository<CabinetAdmin, UUID>{

}
