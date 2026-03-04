package com.bot.telegram.repository;

import com.bot.telegram.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByClientId(Long userId);
    List<Appointment> findByMasterId(Long userId);


}
