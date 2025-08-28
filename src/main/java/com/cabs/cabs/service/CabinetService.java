package com.cabs.cabs.service;

import com.cabs.cabs.entity.Cabinet;

import java.util.List;

public interface CabinetService {
    List<Cabinet> getAll();
    Cabinet getById(Long id);
    Cabinet create(Cabinet cabinet);
    Cabinet update(Long id, Cabinet updated);
    void delete(Long id);
}
