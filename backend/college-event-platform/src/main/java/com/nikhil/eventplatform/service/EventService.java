package com.nikhil.eventplatform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nikhil.eventplatform.entity.Club;
import com.nikhil.eventplatform.entity.Event;
import com.nikhil.eventplatform.exception.ResourceNotFoundException;
import com.nikhil.eventplatform.repository.ClubRepository;
import com.nikhil.eventplatform.repository.EventRepository;

@Service
public class EventService {

    private final EventRepository eventRepository;

    private final ClubRepository clubRepository;

    public EventService(
            EventRepository eventRepository,
            ClubRepository clubRepository) {

        this.eventRepository = eventRepository;
        this.clubRepository = clubRepository;
    }

    public Event createEvent(
            Long clubId,
            Event event) {

        Club club = clubRepository
                .findById(clubId)

                .orElseThrow(() ->

                        new ResourceNotFoundException(
                                "Club not found"));

        event.setClub(club);

        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {

        return eventRepository.findAll();
    }

    public Event getEventById(
            Long id) {

        return eventRepository.findById(id)

                .orElseThrow(() ->

                        new ResourceNotFoundException(
                                "Event not found"));
    }

    public List<Event> getEventsByClub(
            Long clubId) {

        Club club = clubRepository
                .findById(clubId)

                .orElseThrow(() ->

                        new ResourceNotFoundException(
                                "Club not found"));

        return eventRepository
                .findByClub(club);
    }

    public void deleteEvent(
            Long id) {

        Event event =
                getEventById(id);

        eventRepository.delete(event);
    }
}