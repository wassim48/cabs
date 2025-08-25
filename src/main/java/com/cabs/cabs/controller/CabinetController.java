package com.cabs.cabs.controller;
import com.cabs.cabs.entity.Cabinet;
import com.cabs.cabs.service.CabinetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cabinets")
public class CabinetController {
    private final CabinetService service;

    public CabinetController(CabinetService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Cabinet>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cabinet> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<Cabinet> create(@RequestBody Cabinet cabinet) {
        return ResponseEntity.ok(service.create(cabinet));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cabinet> update(@PathVariable Integer id, @RequestBody Cabinet cabinet) {
        return ResponseEntity.ok(service.update(id, cabinet));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
