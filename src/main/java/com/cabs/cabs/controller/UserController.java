package com.cabs.cabs.controller;

import com.cabs.cabs.entity.CabinetAdmin;
import com.cabs.cabs.entity.CabinetManager;
import com.cabs.cabs.entity.PlatformAdmin;
import com.cabs.cabs.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {


    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    // GET all CabinetAdmins
    @GetMapping("/cabinet-admins")
    public ResponseEntity<List<CabinetAdmin>> getAllCabinetAdmins() {
        List<CabinetAdmin> list = userService.FindAllCabinetAdmins();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.ok(list); // 200
    }

    // GET all PlatformAdmins
    @GetMapping("/platform-admins")
    public ResponseEntity<List<PlatformAdmin>> getAllPlatformAdmins() {
        List<PlatformAdmin> list = userService.FindAllPlatformAdmins();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.ok(list); // 200
    }
}
