package com.cabs.cabs.repository;

import com.cabs.cabs.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;
import java.util.List;


public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    // Daily (group by DATE)
    @Query("SELECT FUNCTION('DATE', a.createdAt), COUNT(a) " +
            "FROM Appointment a GROUP BY FUNCTION('DATE', a.createdAt) " +
            "ORDER BY FUNCTION('DATE', a.createdAt)")
    List<Object[]> getCountAppointmentsDaily();

    // Monthly (group by YEAR + MONTH)
    @Query("SELECT FUNCTION('YEAR', a.createdAt), FUNCTION('MONTH', a.createdAt), COUNT(a) " +
            "FROM Appointment a GROUP BY FUNCTION('YEAR', a.createdAt), FUNCTION('MONTH', a.createdAt) " +
            "ORDER BY FUNCTION('YEAR', a.createdAt), FUNCTION('MONTH', a.createdAt)")
    List<Object[]> getCountAppointmentsMonthly();

    // Yearly (group by YEAR)
    @Query("SELECT FUNCTION('YEAR', a.createdAt), COUNT(a) " +
            "FROM Appointment a GROUP BY FUNCTION('YEAR', a.createdAt) " +
            "ORDER BY FUNCTION('YEAR', a.createdAt)")
    List<Object[]> getCountAppointmentsYearly();

    // Hourly (group by HOUR)
    @Query("SELECT FUNCTION('HOUR', a.createdAt), COUNT(a) " +
            "FROM Appointment a GROUP BY FUNCTION('HOUR', a.createdAt) " +
            "ORDER BY FUNCTION('HOUR', a.createdAt)")
    List<Object[]> getCountAppointmentsHourly();

    // By Reason
    @Query("SELECT a.reason.name, COUNT(a) " +
            "FROM Appointment a " +
            "WHERE a.cabinet.id = :cabinetId " +
            "GROUP BY a.reason.name")
    List<Object[]> getCountAppointmentsByReasonByCabinet(@Param("cabinetId") Integer cabinetId);

    // By Day
    @Query("SELECT FUNCTION('DATE', a.createdAt), COUNT(a) " +
            "FROM Appointment a " +
            "WHERE a.cabinet.id = :cabinetId " +
            "GROUP BY FUNCTION('DATE', a.createdAt) " +
            "ORDER BY FUNCTION('DATE', a.createdAt)")
    List<Object[]> getCountAppointmentsByDayByCabinet(@Param("cabinetId") Integer cabinetId);

    // By Month
    @Query("SELECT FUNCTION('MONTH', a.createdAt), COUNT(a) " +
            "FROM Appointment a " +
            "WHERE a.cabinet.id = :cabinetId " +
            "GROUP BY FUNCTION('MONTH', a.createdAt) " +
            "ORDER BY FUNCTION('MONTH', a.createdAt)")
    List<Object[]> getCountAppointmentsByMonthByCabinet(@Param("cabinetId") Integer cabinetId);

    // By Year
    @Query("SELECT FUNCTION('YEAR', a.createdAt), COUNT(a) " +
            "FROM Appointment a " +
            "WHERE a.cabinet.id = :cabinetId " +
            "GROUP BY FUNCTION('YEAR', a.createdAt) " +
            "ORDER BY FUNCTION('YEAR', a.createdAt)")
    List<Object[]> getCountAppointmentsByYearByCabinet(@Param("cabinetId") Integer cabinetId);

    // By Hour
    @Query("SELECT FUNCTION('HOUR', a.createdAt), COUNT(a) " +
            "FROM Appointment a " +
            "WHERE a.cabinet.id = :cabinetId " +
            "GROUP BY FUNCTION('HOUR', a.createdAt) " +
            "ORDER BY FUNCTION('HOUR', a.createdAt)")
    List<Object[]> getCountAppointmentsByHourByCabinet(@Param("cabinetId") Integer cabinetId);

}

