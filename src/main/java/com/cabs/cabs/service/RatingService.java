package com.cabs.cabs.service;

import java.util.List;
 
 import com.cabs.cabs.entity.Rating;
 
 public interface RatingService {
     List<Rating> getAll();
 
     Rating getById(Integer id);
 
     Rating create(Rating rating);
 
     Rating update(Integer id, Rating updated);
 
     void delete(Integer id);
 
     List<Rating> getByCabinetId(Long cabinetId);
 }
 
 
