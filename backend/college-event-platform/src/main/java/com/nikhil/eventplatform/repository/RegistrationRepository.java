package com.nikhil.eventplatform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nikhil.eventplatform.entity.Event;
import com.nikhil.eventplatform.entity.Registration;
import com.nikhil.eventplatform.entity.User;

public interface RegistrationRepository
        extends JpaRepository<Registration, Long> {

    List<Registration> findByUser(
            User user);

    List<Registration> findByEvent(
            Event event);

    Optional<Registration> findByUserAndEvent(
            User user,
            Event event);
}