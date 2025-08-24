package com.cabs.cabs.repository;


import com.cabs.cabs.entity.Cabinet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CabinetRepository extends JpaRepository<Cabinet, Long> {
    // you can add custom queries later if needed
}
