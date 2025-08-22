package com.cabs.cabs.repository;


import com.cabs.cabs.entity.CabinetManager;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CabinetManagerRepository extends JpaRepository<CabinetManager, UUID> {

}