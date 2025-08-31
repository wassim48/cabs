package com.cabs.cabs.controller;

import com.cabs.cabs.entity.Appointment;
import com.cabs.cabs.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/by-cabinet/{cabinetId}")
    public ResponseEntity<List<Appointment>> getByCabinet(@PathVariable Integer cabinetId) {
        List<Appointment> appointments = appointmentService.getAllAppointmenByCabinet(cabinetId);
        return ResponseEntity.ok(appointments);
    }

    @GetMapping("/by-client/{clientId}")
    public ResponseEntity<List<Appointment>> getByClient(@PathVariable UUID clientId) {
        List<Appointment> appointments = appointmentService.getAllAppointmenByClient(clientId);
        return ResponseEntity.ok(appointments);
    }

    @GetMapping("/track/{trackingCode}")
    public ResponseEntity<Appointment> track(@PathVariable String trackingCode) {
        Appointment appointment = appointmentService.trackAppointment(trackingCode);
        return ResponseEntity.ok(appointment);
    }

    @PreAuthorize("hasAuthority('ROLE_CLIENT')")
    @PostMapping
    public ResponseEntity<Appointment> make(@RequestBody Appointment appointment) {
        Appointment created = appointmentService.makeAppointment(appointment);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<Appointment> cancel(@PathVariable Integer id) {
        Appointment cancelled = appointmentService.cancelAppointment(id);
        return ResponseEntity.ok(cancelled);
    }

    @PutMapping("/reschedule/{id}")
    public ResponseEntity<Appointment> reschedule(
            @PathVariable Integer id,
            @RequestParam Integer cabinetId,
            @RequestParam Integer reasonId,
            @RequestParam Long newDateMillis
    ) {
        Date newDate = new Date(newDateMillis);
        Appointment updated = appointmentService.rescheduleAppointment(id, cabinetId, reasonId, newDate);
        return ResponseEntity.ok(updated);
    }
}
