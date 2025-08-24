package com.cabs.cabs.controller;

import com.cabs.cabs.dto.CountResponse;
import com.cabs.cabs.service.CabinetAdminDashboard;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cabinet-admin-dashboard")
public class CabinetAdminDashboardController {

    private final CabinetAdminDashboard dashboardService;

    public CabinetAdminDashboardController(CabinetAdminDashboard dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/{cabinetId}/appointments-by-reason")
    public List<CountResponse> getAppointmentsByReason(@PathVariable Integer cabinetId) {
        return dashboardService.getAppointmentsByReason(cabinetId);
    }

    @GetMapping("/{cabinetId}/appointments-by-day")
    public List<CountResponse> getAppointmentsByDay(@PathVariable Integer cabinetId) {
        return dashboardService.getAppointmentsByDay(cabinetId);
    }

    @GetMapping("/{cabinetId}/appointments-by-month")
    public List<CountResponse> getAppointmentsByMonth(@PathVariable Integer cabinetId) {
        return dashboardService.getAppointmentsByMonth(cabinetId);
    }

    @GetMapping("/{cabinetId}/appointments-by-year")
    public List<CountResponse> getAppointmentsByYear(@PathVariable Integer cabinetId) {
        return dashboardService.getAppointmentsByYear(cabinetId);
    }

    @GetMapping("/{cabinetId}/appointments-by-hour")
    public List<CountResponse> getAppointmentsByHour(@PathVariable Integer cabinetId) {
        return dashboardService.getAppointmentsByHour(cabinetId);
    }

    @GetMapping("/{cabinetId}/managers-count")
    public long getCabinetManagersCount(@PathVariable Integer cabinetId) {
        return dashboardService.getCabinetManagersCount(cabinetId);
    }
}
