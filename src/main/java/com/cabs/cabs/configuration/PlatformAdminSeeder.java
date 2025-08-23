package com.cabs.cabs.configuration;

import com.cabs.cabs.entity.PlatformAdmin;
import com.cabs.cabs.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PlatformAdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public PlatformAdminSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only seed if there are no PlatformAdmins yet
        if (userRepository.findAll().stream().noneMatch(u -> u instanceof PlatformAdmin)) {

            for (int i = 1; i <= 4; i++) {
                PlatformAdmin admin = new PlatformAdmin(
                        "Admin " + i,                     // fullName
                        "admin" + i + "@example.com",     // email
                        passwordEncoder.encode("Admin123!"), // password
                        "0000000000"                        // phoneNumber (or random)
                );
                userRepository.save(admin);
            }

            System.out.println("Default 4 PlatformAdmin users created!");
        }
    }
}