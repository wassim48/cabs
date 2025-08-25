package com.cabs.cabs.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cabs.cabs.entity.CabinetAdmin;
import com.cabs.cabs.entity.PlatformAdmin;
import com.cabs.cabs.entity.User;
import com.cabs.cabs.repository.CabinetAdminRepository;
import com.cabs.cabs.repository.PlatformAdminRepository;
import com.cabs.cabs.repository.UserRepository;
import com.cabs.cabs.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final CabinetAdminRepository cabinetAdminRepository;
    private final PlatformAdminRepository platformAdminRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(CabinetAdminRepository cabinetAdminRepository,
                           PlatformAdminRepository platformAdminRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.cabinetAdminRepository = cabinetAdminRepository;
        this.platformAdminRepository = platformAdminRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<CabinetAdmin> FindAllCabinetAdmins() {
        return cabinetAdminRepository.findAll();
    }

    @Override
    public List<PlatformAdmin> FindAllPlatformAdmins() {
        return platformAdminRepository.findAll();
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> updateUser(UUID userId, String fullName, String email, String phoneNumber) {
        return userRepository.findById(userId).map(user -> {
            if (fullName != null && !fullName.isBlank()) {
                user.setFullName(fullName);
            }
            if (email != null && !email.isBlank()) {
                user.setEmail(email);
            }
            if (phoneNumber != null && !phoneNumber.isBlank()) {
                user.setPhoneNumber(phoneNumber);
            }
            return userRepository.save(user);
        });
    }

    @Override
    public boolean changePassword(UUID userId, String oldPassword, String newPassword) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isEmpty()) {
            return false;
        }
        User user = optionalUser.get();
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return false;
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return true;
    }
}
