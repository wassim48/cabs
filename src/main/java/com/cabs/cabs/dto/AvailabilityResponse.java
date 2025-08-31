package com.cabs.cabs.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class AvailabilityResponse {
    private Integer id;
    private DayOfWeek day;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean isOpen;
    private Integer cabinetId;

    public AvailabilityResponse(Integer id, DayOfWeek day, LocalTime startTime, LocalTime endTime, boolean isOpen, Integer cabinetId) {
        this.id = id;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isOpen = isOpen;
        this.cabinetId = cabinetId;
    }

    public Integer getId() { return id; }
    public DayOfWeek getDay() { return day; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public boolean isOpen() { return isOpen; }
    public Integer getCabinetId() { return cabinetId; }
}
