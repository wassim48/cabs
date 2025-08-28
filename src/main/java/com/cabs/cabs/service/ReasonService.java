package com.cabs.cabs.service;

import com.cabs.cabs.entity.Reason;

import java.util.List;

public interface ReasonService {
    List<Reason> getAll();
    Reason getById(Integer id);
    Reason create(Reason reason);
    Reason update(Integer id, Reason updated);
    void delete(Integer id);
    List<Reason> getByCabinetId(Long cabinetId);
}
