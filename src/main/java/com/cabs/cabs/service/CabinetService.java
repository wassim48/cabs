package com.cabs.cabs.service;

import com.cabs.cabs.entity.Cabinet;
import com.cabs.cabs.repository.CabinetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CabinetService {
    private final CabinetRepository repository;

    public CabinetService(CabinetRepository repository) {
        this.repository = repository;
    }

    public List<Cabinet> getAll() {
        return repository.findAll();
    }

    public Cabinet getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Cabinet not found with id " + id));
    }

    public Cabinet create(Cabinet cabinet) {
        return repository.save(cabinet);
    }

    public Cabinet update(Long id, Cabinet updated) {
        Cabinet cabinet = getById(id);
        cabinet.setLabel(updated.getLabel());
        cabinet.setStatus(updated.getStatus());
        cabinet.setAddress(updated.getAddress());
        cabinet.setEmail(updated.getEmail());
        cabinet.setPhoneNumber(updated.getPhoneNumber());
        cabinet.setLogo(updated.getLogo());
        cabinet.setIsOpen(updated.getIsOpen());
        return repository.save(cabinet);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
