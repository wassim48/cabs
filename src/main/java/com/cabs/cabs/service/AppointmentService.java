package com.cabs.cabs.service;

import com.cabs.cabs.entity.Appointment;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface AppointmentService {

    List<Appointment> getAllAppointmenByCabinet(Integer cabinetId);
    List<Appointment> getAllAppointmenByClient(UUID clientId);
    Appointment trackAppointment(String trackingCode);
    Appointment cancelAppointment(Integer appointmentId);
    Appointment rescheduleAppointment(Integer appointmentId, Integer cabinetId, Integer reasonId, Date newDate);
    Appointment makeAppointment(Appointment appointment);
    void sendReminders();
}
