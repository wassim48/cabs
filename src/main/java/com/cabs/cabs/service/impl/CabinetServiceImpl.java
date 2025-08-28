package com.cabs.cabs.service.impl;

import com.cabs.cabs.entity.Cabinet;
import com.cabs.cabs.repository.CabinetRepository;
import com.cabs.cabs.service.CabinetService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CabinetServiceImpl implements CabinetService {
    private final CabinetRepository repository;

    public CabinetServiceImpl(CabinetRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Cabinet> getAll() {
        return repository.findAll();
    }

    @Override
    public Cabinet getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cabinet not found with id " + id));
    }

    @Override
    public Cabinet create(Cabinet cabinet) {
        return repository.save(cabinet);
    }

    @Override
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

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
