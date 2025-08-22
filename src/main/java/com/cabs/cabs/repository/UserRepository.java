package com.cabs.cabs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cabs.cabs.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByEmail(String email);
}
