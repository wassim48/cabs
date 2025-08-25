package com.cabs.cabs.service.impl;

import com.cabs.cabs.dto.CountResponse;
import com.cabs.cabs.repository.*;
import com.cabs.cabs.service.PlatformAdminDashboardService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlatformAdminDashboardImpl implements PlatformAdminDashboardService {

    private final UserRepository userRepository;
    private final ClientRepository clientRepository;
    private final AppointmentRepository appointmentRepository;
    private final CabinetAdminRepository cabinetAdminRepository;
    private final CabinetRepository cabinetRepository;

    public PlatformAdminDashboardImpl(UserRepository userRepository, ClientRepository clientRepository, AppointmentRepository appointmentRepository, CabinetAdminRepository cabinetAdminRepository, CabinetRepository cabinetRepository) {
        this.userRepository = userRepository;
        this.clientRepository = clientRepository;
        this.appointmentRepository = appointmentRepository;
        this.cabinetAdminRepository = cabinetAdminRepository;
        this.cabinetRepository = cabinetRepository;
    }
    @Override
    public long GetCountUsers()
    {
       return userRepository.count();
    }
    @Override
    public long GetCountCabinets() {return cabinetRepository.count();}
    @Override
    public long GetCountClients()
    {
        return clientRepository.count();
    }
    @Override
    public long GetCountAppointments()
    {
        return appointmentRepository.count();
    }
    @Override
    public long GetCountCabinetAdmins()
    {
        return cabinetAdminRepository.count();
    }

    @Override
    public List<CountResponse> getAppointmentsDaily() {
        return appointmentRepository.getCountAppointmentsDaily()
                .stream()
                .map(r -> new CountResponse(r[0].toString(), (Long) r[1]))
                .toList();
    }
    @Override
    public List<CountResponse> getAppointmentsMonthly() {
        return appointmentRepository.getCountAppointmentsMonthly()
                .stream()
                .map(r -> new CountResponse(r[0].toString(), (Long) r[1]))
                .toList();
    }
    @Override
    public List<CountResponse> getAppointmentsYearly() {
        return appointmentRepository.getCountAppointmentsYearly()
                .stream()
                .map(r -> new CountResponse(r[0].toString(), (Long) r[1]))
                .toList();
    }
    @Override
    public List<CountResponse> getAppointmentsHourly() {
        return appointmentRepository.getCountAppointmentsHourly()
                .stream()
                .map(r -> new CountResponse(r[0].toString(), (Long) r[1]))
                .toList();
    }



}
