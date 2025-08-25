package com.cabs.cabs.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cabs.cabs.entity.Cabinet;

@Repository
public interface CabinetRepository extends JpaRepository<Cabinet, Integer> {
}
