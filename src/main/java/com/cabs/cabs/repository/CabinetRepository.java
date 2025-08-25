<<<<<<< HEAD
package com.cabs.cabs.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cabs.cabs.entity.Cabinet;

@Repository
public interface CabinetRepository extends JpaRepository<Cabinet, Integer> {
}
=======
package com.cabs.cabs.repository;


import com.cabs.cabs.entity.Cabinet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CabinetRepository extends JpaRepository<Cabinet, Long> {
    // you can add custom queries later if needed
}
>>>>>>> 01555b8012fc5289172d4181ea63f199b7617d05
