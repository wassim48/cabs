package com.cabs.cabs.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.cabs.cabs.entity.CabinetAdmin;
import com.cabs.cabs.entity.PlatformAdmin;
import com.cabs.cabs.entity.User;


public interface UserService {

    List<CabinetAdmin> FindAllCabinetAdmins();
    List<PlatformAdmin> FindAllPlatformAdmins();

    // Users
    List<User> findAllUsers();
    Optional<User> updateUser(UUID userId, String fullName, String email, String phoneNumber);
    boolean changePassword(UUID userId, String oldPassword, String newPassword);

}
