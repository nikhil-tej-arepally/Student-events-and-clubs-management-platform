package com.nikhil.eventplatform.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nikhil.eventplatform.entity.Attendance;
import com.nikhil.eventplatform.entity.Event;
import com.nikhil.eventplatform.entity.User;
import com.nikhil.eventplatform.exception.ResourceNotFoundException;
import com.nikhil.eventplatform.repository.AttendanceRepository;
import com.nikhil.eventplatform.repository.EventRepository;
import com.nikhil.eventplatform.repository.UserRepository;

@Service
public class AttendanceService {

    private final AttendanceRepository
            attendanceRepository;

    private final UserRepository
            userRepository;

    private final EventRepository
            eventRepository;

    public AttendanceService(
            AttendanceRepository attendanceRepository,
            UserRepository userRepository,
            EventRepository eventRepository) {

        this.attendanceRepository =
                attendanceRepository;

        this.userRepository =
                userRepository;

        this.eventRepository =
                eventRepository;
    }
    

    public Attendance markAttendance(
            Long userId,
            Long eventId) {

        User user = userRepository
                .findById(userId)

                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        Event event = eventRepository
                .findById(eventId)

                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event not found"));

        if(attendanceRepository
                .findByUserAndEvent(
                        user,
                        event)

                .isPresent()) {

            throw new RuntimeException(
                    "Attendance already marked");
        }

        Attendance attendance =
                new Attendance();

        attendance.setUser(user);

        attendance.setEvent(event);

        attendance.setPresent(true);

        attendance.setMarkedAt(
                LocalDateTime.now());

        return attendanceRepository
                .save(attendance);
    }
    
    
    
    public List<Attendance>
    getAttendanceForStudent(
            String email) {

        User user =
                userRepository

                        .findByEmail(email)

                        .orElseThrow(() ->

                                new ResourceNotFoundException(
                                        "User not found"));

        return attendanceRepository
                .findByUser(user);
    }

    public List<Attendance>
    getAttendanceForEvent(
            Long eventId) {

        Event event =
                eventRepository.findById(
                        eventId)

                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Event not found"));

        return attendanceRepository
                .findByEvent(event);
    }
}