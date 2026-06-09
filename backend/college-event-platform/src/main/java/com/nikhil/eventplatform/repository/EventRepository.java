package com.nikhil.eventplatform.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nikhil.eventplatform.entity.Club;
import com.nikhil.eventplatform.entity.Event;

public interface EventRepository
        extends JpaRepository<Event, Long> {

    List<Event> findByClub(
            Club club);
}