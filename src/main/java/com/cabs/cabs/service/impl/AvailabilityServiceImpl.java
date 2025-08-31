package com.cabs.cabs.service.impl;

import com.cabs.cabs.dto.AvailabilityRequest;
import com.cabs.cabs.dto.AvailabilityResponse;
import com.cabs.cabs.entity.Availability;
import com.cabs.cabs.entity.Cabinet;
import com.cabs.cabs.repository.AvailabilityRepository;
import com.cabs.cabs.repository.CabinetRepository;
import com.cabs.cabs.service.AvailabilityService;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class AvailabilityServiceImpl implements AvailabilityService {

    private final AvailabilityRepository availabilityRepository;
    private final CabinetRepository cabinetRepository;

    public AvailabilityServiceImpl(AvailabilityRepository availabilityRepository,
                                   CabinetRepository cabinetRepository) {
        this.availabilityRepository = availabilityRepository;
        this.cabinetRepository = cabinetRepository;
    }

    @Override
    public boolean isCabinetOpenAt(Integer cabinetId, LocalDateTime dateTime) {
        DayOfWeek day = dateTime.getDayOfWeek();
        LocalTime time = dateTime.toLocalTime();

        Availability availability = getAvailabilityForCabinetAndDay(cabinetId, day);
        return isWithinWorkingHours(availability, time);
    }

    private Availability getAvailabilityForCabinetAndDay(Integer cabinetId, DayOfWeek day) {
        return availabilityRepository.findByCabinetIdAndDay(cabinetId, day).orElse(null);
    }

    private boolean isWithinWorkingHours(Availability availability, LocalTime time) {
        if (availability == null || !availability.getIsOpen()) {
            return false;
        }
        return !time.isBefore(availability.getStartTime()) && !time.isAfter(availability.getEndTime());
    }

    @Override
    public AvailabilityResponse addAvailability(Long cabinetId, AvailabilityRequest request) {
        Cabinet cabinet = cabinetRepository.findById(cabinetId)
                .orElseThrow(() -> new RuntimeException("Cabinet not found"));

        if (request.getEndTime().isBefore(request.getStartTime())) {
            throw new IllegalArgumentException("End time must be after start time");
        }

        Availability availability = new Availability(
                request.getDay(),
                request.getStartTime(),
                request.getEndTime(),
                request.isOpen(),
                cabinet
        );

        availabilityRepository.save(availability);
        return toResponse(availability);
    }

    @Override
    public List<AvailabilityResponse> getAvailabilities(Long cabinetId) {
        return availabilityRepository.findByCabinetId(cabinetId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public AvailabilityResponse getAvailabilityForDay(Integer cabinetId, DayOfWeek day) {
        // Return a "closed" response if no availability exists
        return availabilityRepository.findByCabinetIdAndDay(cabinetId, day)
                .map(this::toResponse)
                .orElse(new AvailabilityResponse(
                        null,         // id
                        day,          // day
                        null,         // startTime
                        null,         // endTime
                        false,        // isOpen
                        cabinetId // cabinetId
                ));
    }

    @Override
    public AvailabilityResponse updateAvailability(int availabilityId, AvailabilityRequest request) {
        Availability availability = availabilityRepository.findById(availabilityId)
                .orElseThrow(() -> new RuntimeException("Availability not found"));

        if (request.getEndTime().isBefore(request.getStartTime())) {
            throw new IllegalArgumentException("End time must be after start time");
        }

        availability.setStartTime(request.getStartTime());
        availability.setEndTime(request.getEndTime());
        availability.setIsOpen(request.isOpen());

        availabilityRepository.save(availability);
        return toResponse(availability);
    }

    @Override
    public void deleteAvailability(int availabilityId) {
        if (!availabilityRepository.existsById(availabilityId)) {
            throw new RuntimeException("Availability not found");
        }
        availabilityRepository.deleteById(availabilityId);
    }

    private AvailabilityResponse toResponse(Availability availability) {
        return new AvailabilityResponse(
                availability.getId(),
                availability.getDay(),
                availability.getStartTime(),
                availability.getEndTime(),
                availability.getIsOpen(),
                availability.getCabinet().getId()
        );
    }
}
