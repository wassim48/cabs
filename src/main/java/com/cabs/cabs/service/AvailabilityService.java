package com.cabs.cabs.service;

import com.cabs.cabs.dto.AvailabilityRequest;
import com.cabs.cabs.dto.AvailabilityResponse;

import java.time.DayOfWeek;
import java.util.List;

public interface AvailabilityService {

    AvailabilityResponse addAvailability(Long cabinetId, AvailabilityRequest request);

    List<AvailabilityResponse> getAvailabilities(Long cabinetId);

    AvailabilityResponse getAvailabilityForDay(Long cabinetId, DayOfWeek day);

    AvailabilityResponse updateAvailability(int availabilityId, AvailabilityRequest request);

    void deleteAvailability(int availabilityId);
}

