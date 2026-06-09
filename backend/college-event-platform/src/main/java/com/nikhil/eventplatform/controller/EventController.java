package com.nikhil.eventplatform.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.nikhil.eventplatform.entity.Event;
import com.nikhil.eventplatform.service.EventService;

@RestController
public class EventController {

    private final EventService eventService;

    public EventController(
            EventService eventService) {

        this.eventService = eventService;
    }

    @PreAuthorize(
    	    "hasAnyRole('ADMIN','COORDINATOR')"
    	)
    @PostMapping("/clubs/{clubId}/events")
    public Event createEvent(

            @PathVariable Long clubId,

            @RequestBody Event event) {

        return eventService.createEvent(
                clubId,
                event);
    }

    @GetMapping("/events")
    public List<Event> getAllEvents() {

        return eventService.getAllEvents();
    }

    @GetMapping("/events/{id}")
    public Event getEventById(

            @PathVariable Long id) {

        return eventService.getEventById(id);
    }

    @GetMapping("/clubs/{clubId}/events")
    public List<Event> getEventsByClub(

            @PathVariable Long clubId) {

        return eventService
                .getEventsByClub(clubId);
    }

    @PreAuthorize(
    	    "hasAnyRole('ADMIN','COORDINATOR')"
    	)
    	@DeleteMapping("/events/{id}")
    public String deleteEvent(

            @PathVariable Long id) {

        eventService.deleteEvent(id);

        return "Event deleted successfully";
    }
}