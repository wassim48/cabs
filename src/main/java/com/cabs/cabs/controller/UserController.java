package com.cabs.cabs.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.cabs.cabs.service.impl.AuthUserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cabs.cabs.entity.CabinetAdmin;
import com.cabs.cabs.entity.PlatformAdmin;
import com.cabs.cabs.entity.User;
import com.cabs.cabs.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {


    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    // GET all CabinetAdmins
    @GetMapping("/cabinet-admins")
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    public ResponseEntity<List<CabinetAdmin>> getAllCabinetAdmins() {
        List<CabinetAdmin> list = userService.FindAllCabinetAdmins();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.ok(list); // 200
    }

    // GET all PlatformAdmins
    @GetMapping("/platform-admins")
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    public ResponseEntity<List<PlatformAdmin>> getAllPlatformAdmins() {
        List<PlatformAdmin> list = userService.FindAllPlatformAdmins();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.ok(list); // 200
    }

    // GET all Users
    @GetMapping
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.findAllUsers();
        if (users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(users);
    }

    // DTOs for update and change password
    public record UpdateUserRequest(String fullName, String email, String phoneNumber) {}
    public record ChangePasswordRequest(String oldPassword, String newPassword) {}

    // PUT update user
    @PutMapping("/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable UUID userId, @RequestBody UpdateUserRequest request,
                                         @AuthenticationPrincipal AuthUserDetails actor) {
        if (actor == null || !userId.equals(actor.getUserId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        Optional<User> updated = userService.updateUser(userId, request.fullName(), request.email(), request.phoneNumber());
        if (updated.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated.get());
    }

    // PUT change password
    @PutMapping("/{userId}/change-password")
    public ResponseEntity<?> changePassword(@PathVariable UUID userId, @RequestBody ChangePasswordRequest request,
                                         @AuthenticationPrincipal AuthUserDetails actor) {
        if (actor == null || !userId.equals(actor.getUserId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        boolean success = userService.changePassword(userId, request.oldPassword(), request.newPassword());
        if (!success) {
            return ResponseEntity.badRequest().body("Invalid user or old password");
        }
        return ResponseEntity.ok("Password changed successfully");
    }


}
