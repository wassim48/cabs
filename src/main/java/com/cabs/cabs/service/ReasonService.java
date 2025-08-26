package com.cabs.cabs.service;

import com.cabs.cabs.entity.Reason;
import com.cabs.cabs.repository.ReasonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReasonService {
    private final ReasonRepository repository;

    public ReasonService(ReasonRepository repository) {
        this.repository = repository;
    }

    public List<Reason> getAll() {
        return repository.findAll();
    }

    public Reason getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reason not found with id " + id));
    }

    public Reason create(Reason reason) {
        return repository.save(reason);
    }

    public Reason update(Integer id, Reason updated) {
        Reason reason = getById(id);
        reason.setLabel(updated.getLabel());
        reason.setDuration(updated.getDuration());
        reason.setCabinetId(updated.getCabinetId());
        return repository.save(reason);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    public List<Reason> getByCabinetId(Long cabinetId) {
        return repository.findByCabinetId(cabinetId);
    }
}
