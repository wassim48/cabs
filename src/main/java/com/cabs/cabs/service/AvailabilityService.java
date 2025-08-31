package com.cabs.cabs.service;

import com.cabs.cabs.dto.AvailabilityRequest;
import com.cabs.cabs.dto.AvailabilityResponse;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;

public interface AvailabilityService {

    AvailabilityResponse addAvailability(Long cabinetId, AvailabilityRequest request);

    List<AvailabilityResponse> getAvailabilities(Long cabinetId);

    AvailabilityResponse getAvailabilityForDay(Integer cabinetId, DayOfWeek day);

    AvailabilityResponse updateAvailability(int availabilityId, AvailabilityRequest request);

    boolean isCabinetOpenAt(Integer cabinetId, LocalDateTime dateTime);


    void deleteAvailability(int availabilityId);
}

