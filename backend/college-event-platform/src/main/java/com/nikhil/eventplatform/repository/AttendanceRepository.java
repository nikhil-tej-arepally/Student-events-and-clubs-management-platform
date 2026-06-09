package com.nikhil.eventplatform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nikhil.eventplatform.entity.Attendance;
import com.nikhil.eventplatform.entity.Event;
import com.nikhil.eventplatform.entity.User;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

    List<Attendance> findByEvent(
            Event event);

    List<Attendance> findByUser(
            User user);

    Optional<Attendance>
    findByUserAndEvent(
            User user,
            Event event);
    
}