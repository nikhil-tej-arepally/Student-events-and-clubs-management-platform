package com.nikhil.eventplatform.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nikhil.eventplatform.entity.Event;
import com.nikhil.eventplatform.entity.Registration;
import com.nikhil.eventplatform.entity.User;
import com.nikhil.eventplatform.exception.ResourceNotFoundException;
import com.nikhil.eventplatform.repository.EventRepository;
import com.nikhil.eventplatform.repository.RegistrationRepository;
import com.nikhil.eventplatform.repository.UserRepository;

@Service
public class RegistrationService {

    private final RegistrationRepository
            registrationRepository;

    private final UserRepository
            userRepository;

    private final EventRepository
            eventRepository;

    public RegistrationService(
            RegistrationRepository registrationRepository,
            UserRepository userRepository,
            EventRepository eventRepository) {

        this.registrationRepository =
                registrationRepository;

        this.userRepository =
                userRepository;

        this.eventRepository =
                eventRepository;
    }

    public Registration registerStudent(
            Long userId,
            Long eventId) {

        User user = userRepository.findById(userId)

                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        Event event = eventRepository.findById(eventId)

                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event not found"));

        if (registrationRepository
                .findByUserAndEvent(user, event)
                .isPresent()) {

            throw new RuntimeException(
                    "Already registered");
        }

        Registration registration =
                new Registration();

        registration.setUser(user);

        registration.setEvent(event);

        registration.setRegistrationDate(
                LocalDateTime.now());

        return registrationRepository
                .save(registration);
    }

    public List<Registration>
    getRegistrationsForEvent(
            Long eventId) {

        Event event =
                eventRepository.findById(eventId)

                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Event not found"));

        return registrationRepository
                .findByEvent(event);
    }

    public List<Registration>
    getRegistrationsForUser(
            Long userId) {

        User user =
                userRepository.findById(userId)

                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "User not found"));

        return registrationRepository
                .findByUser(user);
    }
}