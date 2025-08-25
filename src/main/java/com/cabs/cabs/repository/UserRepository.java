package com.cabs.cabs.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cabs.cabs.entity.User;

public interface UserRepository extends JpaRepository<User, UUID> {

	User findByEmail(String email);
}
