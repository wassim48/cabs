package com.cabs.cabs.repository;

import com.cabs.cabs.entity.Reason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReasonRepository extends JpaRepository<Reason,Integer> {
    List<Reason> findByCabinetId(Long cabinetId);
}
