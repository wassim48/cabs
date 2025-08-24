package com.cabs.cabs.service;

import com.cabs.cabs.dto.CountResponse;

import java.util.List;

public interface PlatformAdminDashboardService {
    long GetCountUsers();
    long GetCountCabinets();
    long GetCountClients();
    long GetCountAppointments();
    long GetCountCabinetAdmins();
    List<CountResponse> getAppointmentsDaily();
    List<CountResponse> getAppointmentsMonthly();
    List<CountResponse> getAppointmentsYearly();
    List<CountResponse> getAppointmentsHourly();







}
