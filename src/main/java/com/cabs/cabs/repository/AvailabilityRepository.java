package com.cabs.cabs.repository;

import com.cabs.cabs.entity.Availability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, Integer> {
    List<Availability> findByCabinetId(Long cabinetId);
    Optional<Availability> findByCabinetIdAndDay(Integer cabinetId, DayOfWeek day);
}
