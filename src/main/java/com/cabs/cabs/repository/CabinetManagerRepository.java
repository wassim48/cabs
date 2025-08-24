package com.cabs.cabs.repository;


import com.cabs.cabs.entity.CabinetManager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CabinetManagerRepository extends JpaRepository<CabinetManager, UUID> {
    @Query("SELECT COUNT(cm) FROM CabinetManager cm WHERE cm.cabinet.id = :cabinetId")
    long getCountCabinetManagersByCabinet(@Param("cabinetId") Integer cabinetId);

}