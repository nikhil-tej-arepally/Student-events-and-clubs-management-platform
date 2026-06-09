package com.nikhil.eventplatform.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.nikhil.eventplatform.entity.Registration;
import com.nikhil.eventplatform.service.RegistrationService;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    private final RegistrationService
            registrationService;

    public RegistrationController(
            RegistrationService registrationService) {

        this.registrationService =
                registrationService;
    }

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping(
            "/user/{userId}/event/{eventId}")
    public Registration registerStudent(

            @PathVariable Long userId,

            @PathVariable Long eventId) {

        return registrationService
                .registerStudent(
                        userId,
                        eventId);
    }

    @GetMapping("/event/{eventId}")
    public List<Registration>
    getRegistrationsForEvent(

            @PathVariable Long eventId) {

        return registrationService
                .getRegistrationsForEvent(
                        eventId);
    }

    @GetMapping("/user/{userId}")
    public List<Registration>
    getRegistrationsForUser(

            @PathVariable Long userId) {

        return registrationService
                .getRegistrationsForUser(
                        userId);
    }
}