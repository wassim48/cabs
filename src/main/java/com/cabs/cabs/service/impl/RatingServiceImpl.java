package com.cabs.cabs.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cabs.cabs.entity.Rating;
import com.cabs.cabs.repository.RatingRepository;
import com.cabs.cabs.service.RatingService;

@Service
public class RatingServiceImpl implements RatingService {
    private final RatingRepository repository;

    public RatingServiceImpl(RatingRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Rating> getAll() {
        return repository.findAll();
    }

    @Override
    public Rating getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rating not found with id " + id));
    }

    @Override
    public Rating create(Rating rating) {
        return repository.save(rating);
    }

    @Override
    public Rating update(Integer id, Rating updated) {
        Rating rating = getById(id);
        rating.setValue(updated.getValue());
        rating.setStatus(updated.getStatus());
        rating.setFeedback(updated.getFeedback());
        rating.setCabinetId(updated.getCabinetId());
        return repository.save(rating);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public List<Rating> getByCabinetId(Long cabinetId) {
        return repository.findByCabinetId(cabinetId);
    }
}


