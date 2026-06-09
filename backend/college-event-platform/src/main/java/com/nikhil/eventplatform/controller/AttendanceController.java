package com.nikhil.eventplatform.controller;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.nikhil.eventplatform.entity.Attendance;
import com.nikhil.eventplatform.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService
            attendanceService;

    public AttendanceController(
            AttendanceService attendanceService) {

        this.attendanceService =
                attendanceService;
    }

    @PreAuthorize(
    	    "hasAnyRole('ADMIN','CLUB_COORDINATOR')"
    	)
    @PostMapping(
            "/user/{userId}/event/{eventId}")
    public Attendance markAttendance(

            @PathVariable Long userId,

            @PathVariable Long eventId) {

        return attendanceService
                .markAttendance(
                        userId,
                        eventId);
    }
    
    @GetMapping("/my")
    public List<Attendance>
    getMyAttendance(

            Authentication authentication) {

        String email =
                authentication.getName();

        return attendanceService
                .getAttendanceForStudent(
                        email);
    }
    
   
   
    @GetMapping("/event/{eventId}")
    public List<Attendance>
    getAttendanceForEvent(

            @PathVariable Long eventId) {

        return attendanceService
                .getAttendanceForEvent(
                        eventId);
    }
}