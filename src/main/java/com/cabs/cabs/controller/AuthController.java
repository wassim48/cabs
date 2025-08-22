package com.cabs.cabs.controller;

import com.cabs.cabs.configuration.JwtUtils;
import com.cabs.cabs.entity.Client;
import com.cabs.cabs.entity.CabinetAdmin;
import com.cabs.cabs.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService authUserDetailsService;
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager,
                          UserDetailsService authUserDetailsService,
                          JwtUtils jwtUtils,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.authUserDetailsService = authUserDetailsService;
        this.jwtUtils = jwtUtils;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // DTOs
    public static record LoginRequest(String email, String password) {}
    public static record LoginResponse(String token) {}
    public static record RegisterRequest(String fullName, String email, String password, String phoneNumber) {}

    // -------------------- REGISTER CLIENT --------------------
    @PostMapping("/register/client")
    public ResponseEntity<?> registerClient(@RequestBody RegisterRequest request) {
        if (userRepository.findByEmail(request.email()) != null) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        Client newClient = new Client(
                request.fullName(),
                request.email(),
                passwordEncoder.encode(request.password()),
                request.phoneNumber()
        );

        userRepository.save(newClient);
        return ResponseEntity.ok("Client registered successfully");
    }

    // -------------------- REGISTER CABINET ADMIN --------------------
    @PostMapping("/register/cabinet-admin")
    public ResponseEntity<?> registerCabinetAdmin(@RequestBody RegisterRequest request) {
        if (userRepository.findByEmail(request.email()) != null) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        CabinetAdmin newCabinetAdmin = new CabinetAdmin(
                request.fullName(),
                request.email(),
                passwordEncoder.encode(request.password()),
                request.phoneNumber()
        );

        userRepository.save(newCabinetAdmin);
        return ResponseEntity.ok("Cabinet Admin registered successfully");
    }

    // -------------------- LOGIN --------------------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // 1. Authenticate credentials
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.email(),
                            request.password()
                    )
            );

            // 2. Load UserDetails
            UserDetails userDetails = authUserDetailsService.loadUserByUsername(request.email());

            String role = userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .findFirst().orElse("ROLE_USER");

            // 3. Generate JWT
            String token = jwtUtils.generateToken(userDetails.getUsername(), role);

            // 4. Return token
            return ResponseEntity.ok(new LoginResponse(token));

        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
    }




    @GetMapping("/test/client")
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<String> testClient() {
        return ResponseEntity.ok("Hello, Client! You have access.");
    }

    @GetMapping("/test/cabinet-admin")
    @PreAuthorize("hasRole('CABINET_ADMIN')")
    public ResponseEntity<String> testCabinetAdmin() {
        return ResponseEntity.ok("Hello, Cabinet Admin! You have access.");
    }

    @GetMapping("/test/cabinet-manager")
    @PreAuthorize("hasRole('CABINET_MANAGER')")
    public ResponseEntity<String> testCabinetManager() {
        return ResponseEntity.ok("Hello, Cabinet Manager! You have access.");
    }

    @GetMapping("/test/platform-admin")
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    public ResponseEntity<String> testPlatformAdmin() {
        return ResponseEntity.ok("Hello, Platform Admin! You have access.");
    }

    @GetMapping("/test/all")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<String> testAllUsers() {
        return ResponseEntity.ok("Hello, any authenticated user! You have access.");
    }
}
