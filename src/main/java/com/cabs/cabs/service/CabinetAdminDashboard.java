package com.cabs.cabs.service;

import com.cabs.cabs.dto.CountResponse;

import java.util.List;

public interface CabinetAdminDashboard {
    List<CountResponse> getAppointmentsByReason(Integer cabinetId);
    List<CountResponse> getAppointmentsByDay(Integer cabinetId);
    List<CountResponse> getAppointmentsByMonth(Integer cabinetId);
    List<CountResponse> getAppointmentsByYear(Integer cabinetId);
    List<CountResponse> getAppointmentsByHour(Integer cabinetId);
    long getCabinetManagersCount(Integer cabinetId);
}
