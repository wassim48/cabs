package com.cabs.cabs.service.impl;

import com.cabs.cabs.entity.Appointment;
import com.cabs.cabs.repository.AppointmentRepository;
import com.cabs.cabs.service.AppointmentService;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final JavaMailSender mailSender;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository, JavaMailSender mailSender) {
        this.appointmentRepository = appointmentRepository;
        this.mailSender = mailSender;
    }

    @Override
    public List<Appointment> getAllAppointmenByCabinet(Integer cabinetId) {
        return appointmentRepository.findByCabinetId(cabinetId);
    }

    @Override
    public List<Appointment> getAllAppointmenByClient(UUID clientId) {
        return appointmentRepository.findByClientId(clientId);
    }


    @Override
    public Appointment trackAppointment(String trackingCode) {
        return appointmentRepository.findAll()
                .stream()
                .filter(a -> a.getTrackingCode().equals(trackingCode))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    @Override
    public Appointment cancelAppointment(Integer appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        appointment.setStatus("Cancelled");
        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment rescheduleAppointment(Integer appointmentId, Integer cabinetId, Integer reasonId, Date newDate) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        appointment.setCabinetId(cabinetId);
        appointment.setReasonId(reasonId);
        appointment.setCreatedAt(newDate);
        appointment.setStatus("Rescheduled");
        return appointmentRepository.save(appointment);
    }


    @Override
    public Appointment makeAppointment(Appointment appointment) {
        appointment.setStatus("Scheduled");
        appointment.setCreatedAt(new Date());
        return appointmentRepository.save(appointment);
    }

    @Override
    @Scheduled(cron = "0 0 8 * * ?")
    public void sendReminders() {
        Date now = new Date();
        long oneDayMillis = 24 * 60 * 60 * 1000;
        List<Appointment> upcoming = appointmentRepository.findAll()
                .stream()
                .filter(a -> a.getCreatedAt() != null
                        && a.getCreatedAt().getTime() - now.getTime() <= oneDayMillis
                        && a.getCreatedAt().after(now)
                        && !"Cancelled".equalsIgnoreCase(a.getStatus()))
                .toList();

        // TODO: Replace with Email/SMS service
        upcoming.forEach(a -> {
            System.out.println("Reminder: Appointment " + a.getId() +
                    " is scheduled at " + a.getCreatedAt());
        });
    }
}
