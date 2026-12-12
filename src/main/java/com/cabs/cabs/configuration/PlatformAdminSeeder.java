package com.cabs.cabs.configuration;

import com.cabs.cabs.entity.PlatformAdmin;
import com.cabs.cabs.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "cabs.bootstrap-admin.enabled", havingValue = "true")
public class PlatformAdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String email;
    private final String password;

    public PlatformAdminSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder,
            @Value("${CABS_BOOTSTRAP_ADMIN_EMAIL}") String email,
            @Value("${CABS_BOOTSTRAP_ADMIN_PASSWORD}") String password) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.email = email;
        this.password = password;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findAll().stream().anyMatch(PlatformAdmin.class::isInstance)) {
            return;
        }
        if (email.isBlank() || password.length() < 12) {
            throw new IllegalArgumentException("Bootstrap needs an administrator email and a password of at least 12 characters");
        }
        userRepository.save(new PlatformAdmin("Platform administrator", email, passwordEncoder.encode(password), null));
    }
}
