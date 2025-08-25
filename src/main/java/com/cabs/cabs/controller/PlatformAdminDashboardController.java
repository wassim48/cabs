package com.cabs.cabs.controller;

import com.cabs.cabs.dto.CountResponse;
import com.cabs.cabs.service.PlatformAdminDashboardService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/platform-admin-dashboard")
public class PlatformAdminDashboardController {

    private final PlatformAdminDashboardService dashboardService;

    public PlatformAdminDashboardController(PlatformAdminDashboardService platformAdminDashboardService) {
        this.dashboardService = platformAdminDashboardService;
    }

    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/users")
    public long getCountUsers() {
        return dashboardService.GetCountUsers();
    }
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/cabinets")
    public long getCountCabinets() {return dashboardService.GetCountCabinets();}
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/clients")
    public long getCountClients() {
        return dashboardService.GetCountClients();
    }
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/appointments")
    public long GetCountAppointments() {
        return dashboardService.GetCountAppointments();
    }
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/cabinet-admins")
    public long GetCountCabinetAdmins() {
        return dashboardService.GetCountCabinetAdmins();
    }


    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/appointments/daily")
    public List<CountResponse> getAppointmentsDaily() {
        return dashboardService.getAppointmentsDaily();
    }

    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/appointments/monthly")
    public List<CountResponse> getAppointmentsMonthly() {
        return dashboardService.getAppointmentsMonthly();
    }
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/appointments/yearly")
    public List<CountResponse> getAppointmentsYearly() {
        return dashboardService.getAppointmentsYearly();
    }
    @PreAuthorize("hasRole('PLATFORM_ADMIN')")
    @GetMapping("/appointments/hourly")
    public List<CountResponse> getAppointmentsHourly() {
        return dashboardService.getAppointmentsHourly();
    }


}
