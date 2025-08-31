package com.cabs.cabs.controller;

import com.cabs.cabs.dto.AvailabilityRequest;
import com.cabs.cabs.dto.AvailabilityResponse;
import com.cabs.cabs.service.AvailabilityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.List;


@PreAuthorize("hasRole('CABINET_ADMIN')")
@RestController
@RequestMapping("/api/cabinets/{cabinetId}/availabilities")
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }


    @PostMapping
    public AvailabilityResponse addAvailability(
            @PathVariable Long cabinetId,
            @Valid @RequestBody AvailabilityRequest request) {
        return availabilityService.addAvailability(cabinetId, request);
    }

    @GetMapping
    public List<AvailabilityResponse> getAvailabilities(@PathVariable Long cabinetId) {
        return availabilityService.getAvailabilities(cabinetId);
    }

    @GetMapping("/{day}")
    public AvailabilityResponse getAvailabilityForDay(
            @PathVariable Integer cabinetId,
            @PathVariable DayOfWeek day) {
        return availabilityService.getAvailabilityForDay(cabinetId, day);
    }

    @PutMapping("/{availabilityId}")
    public AvailabilityResponse updateAvailability(
            @PathVariable int availabilityId,
            @RequestBody AvailabilityRequest request) {
        return availabilityService.updateAvailability(availabilityId, request);
    }

    @DeleteMapping("/{availabilityId}")
    public ResponseEntity<Void> deleteAvailability(@PathVariable int availabilityId) {
        availabilityService.deleteAvailability(availabilityId);
        return ResponseEntity.noContent().build();
    }
}
