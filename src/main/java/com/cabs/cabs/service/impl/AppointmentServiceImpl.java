package com.cabs.cabs.service.impl;

import com.cabs.cabs.entity.Appointment;
import com.cabs.cabs.repository.AppointmentRepository;
import com.cabs.cabs.service.AppointmentService;
import com.cabs.cabs.service.AvailabilityService;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AvailabilityService availabilityService;
    private final JavaMailSender mailSender;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository, JavaMailSender mailSender,AvailabilityService availabilityService) {
        this.appointmentRepository = appointmentRepository;
        this.mailSender = mailSender;
        this.availabilityService = availabilityService;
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
        return appointmentRepository.findByTrackingCode(trackingCode)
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
    private boolean isTimeSlotAvailable(Integer cabinetId, Date scheduledAt) {
        // Check if any appointment exists at the same cabinet and time
        return !appointmentRepository.existsByCabinetIdAndScheduledAt(cabinetId, scheduledAt);
    }



    @Override
    public Appointment makeAppointment(Appointment appointment) {
        if (appointment.getScheduledAt() == null)
            throw new RuntimeException("Scheduled date is required");

        LocalDateTime ldt = appointment.getScheduledAt().toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();

        if (!availabilityService.isCabinetOpenAt(appointment.getCabinetId(), ldt))
            throw new RuntimeException("Cabinet is closed at the requested time");

        if (appointmentRepository.existsByCabinetIdAndScheduledAt(appointment.getCabinetId(), appointment.getScheduledAt()))
            throw new RuntimeException("Time slot is already booked");

        appointment.setCreatedAt(new Date());
        appointment.setStatus("Scheduled");

        // Generate tracking code
        appointment.setTrackingCode(generateTrackingCode());

        return appointmentRepository.save(appointment);
    }

    // Helper method to generate tracking code
    private String generateTrackingCode() {
        return "APT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }




    @Override
    @Scheduled(cron = "0 0 8 * * ?") // every day at 8 AM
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

        upcoming.forEach(this::sendEmailReminder);
    }

    private void sendEmailReminder(Appointment appointment) {
        if (appointment.getClient() == null || appointment.getClient().getEmail() == null) {
            return; // skip if client email not available
        }

        String to = appointment.getClient().getEmail();
        String subject = "Appointment Reminder - CABS";
        String text = "Hello " + appointment.getClient().getFullName() + ",\n\n" +
                "This is a reminder for your appointment scheduled at: " +
                appointment.getCreatedAt() + "\n\n" +
                "Tracking Code: " + appointment.getTrackingCode() + "\n\n" +
                "Thank you,\nCABS Team";

        try {
            var message = new org.springframework.mail.SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);

            mailSender.send(message);

            System.out.println("Email reminder sent to " + to + " for appointment " + appointment.getId());
        } catch (Exception e) {
            System.err.println("Failed to send email for appointment " + appointment.getId() + ": " + e.getMessage());
        }
    }

}
