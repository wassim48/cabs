package com.cabs.cabs.controller;

import com.cabs.cabs.entity.Reason;
import com.cabs.cabs.service.ReasonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reasons")
public class ReasonController {

    private final ReasonService service;

    public ReasonController(ReasonService service) {
        this.service = service;
    }

    // Get all reasons
    @GetMapping
    public ResponseEntity<List<Reason>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // Get reason by id
    @GetMapping("/{id}")
    public ResponseEntity<Reason> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // Create reason
    @PostMapping
    public ResponseEntity<Reason> create(@RequestBody Reason reason) {
        return ResponseEntity.ok(service.create(reason));
    }

    // Update reason
    @PutMapping("/{id}")
    public ResponseEntity<Reason> update(@PathVariable Integer id, @RequestBody Reason reason) {
        return ResponseEntity.ok(service.update(id, reason));
    }

    // Delete reason
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cabinet/{cabinetId}")
    public ResponseEntity<List<Reason>> getByCabinet(@PathVariable Long cabinetId) {
        return ResponseEntity.ok(service.getByCabinetId(cabinetId));
    }
}
