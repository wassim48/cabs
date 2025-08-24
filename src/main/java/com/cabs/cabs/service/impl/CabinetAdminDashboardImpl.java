package com.cabs.cabs.service.impl;

import com.cabs.cabs.dto.CountResponse;
import com.cabs.cabs.repository.AppointmentRepository;
import com.cabs.cabs.repository.CabinetManagerRepository;
import com.cabs.cabs.service.CabinetAdminDashboard;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CabinetAdminDashboardImpl implements CabinetAdminDashboard {

    private final AppointmentRepository  appointmentRepository;
    private final CabinetManagerRepository  cabinetManagerRepository;

    public CabinetAdminDashboardImpl(AppointmentRepository appointmentRepository, CabinetManagerRepository cabinetManagerRepository) {
        this.appointmentRepository = appointmentRepository;
        this.cabinetManagerRepository = cabinetManagerRepository;
    }

    private List<CountResponse> mapResults(List<Object[]> results, String labelPrefix) {
        return results.stream()
                .map(r -> new CountResponse(
                        labelPrefix + (r[0] != null ? r[0].toString() : "Unknown"),
                        ((Number) r[1]).longValue()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public List<CountResponse> getAppointmentsByReason(Integer cabinetId) {
        return mapResults(appointmentRepository.getCountAppointmentsByReasonByCabinet(cabinetId), "");
    }

    @Override
    public List<CountResponse> getAppointmentsByDay(Integer cabinetId) {
        return mapResults(appointmentRepository.getCountAppointmentsByDayByCabinet(cabinetId), "Day ");
    }

    @Override
    public List<CountResponse> getAppointmentsByMonth(Integer cabinetId) {
        return mapResults(appointmentRepository.getCountAppointmentsByMonthByCabinet(cabinetId), "Month ");
    }

    @Override
    public List<CountResponse> getAppointmentsByYear(Integer cabinetId) {
        return mapResults(appointmentRepository.getCountAppointmentsByYearByCabinet(cabinetId), "Year ");
    }

    @Override
    public List<CountResponse> getAppointmentsByHour(Integer cabinetId) {
        return mapResults(appointmentRepository.getCountAppointmentsByHourByCabinet(cabinetId), "Hour ");
    }

    @Override
    public long getCabinetManagersCount(Integer cabinetId) {
        return cabinetManagerRepository.getCountCabinetManagersByCabinet(cabinetId);
    }

}
