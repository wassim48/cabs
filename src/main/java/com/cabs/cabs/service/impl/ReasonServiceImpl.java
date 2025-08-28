package com.cabs.cabs.service.impl;

import com.cabs.cabs.entity.Reason;
import com.cabs.cabs.repository.ReasonRepository;
import com.cabs.cabs.service.ReasonService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReasonServiceImpl implements ReasonService {
    private final ReasonRepository repository;

    public ReasonServiceImpl(ReasonRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Reason> getAll() {
        return repository.findAll();
    }

    @Override
    public Reason getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reason not found with id " + id));
    }

    @Override
    public Reason create(Reason reason) {
        return repository.save(reason);
    }

    @Override
    public Reason update(Integer id, Reason updated) {
        Reason reason = getById(id);
        reason.setLabel(updated.getLabel());
        reason.setDuration(updated.getDuration());
        reason.setCabinetId(updated.getCabinetId());
        return repository.save(reason);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public List<Reason> getByCabinetId(Long cabinetId) {
        return repository.findByCabinetId(cabinetId);
    }
}
