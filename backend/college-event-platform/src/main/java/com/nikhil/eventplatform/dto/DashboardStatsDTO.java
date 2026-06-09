package com.nikhil.eventplatform.dto;

public class DashboardStatsDTO {

    private long users;

    private long clubs;

    private long events;

    private long registrations;

    private long attendance;

    public DashboardStatsDTO() {
    }

    public DashboardStatsDTO(
            long users,
            long clubs,
            long events,
            long registrations,
            long attendance) {

        this.users = users;
        this.clubs = clubs;
        this.events = events;
        this.registrations = registrations;
        this.attendance = attendance;
    }

    public long getUsers() {
        return users;
    }

    public long getClubs() {
        return clubs;
    }

    public long getEvents() {
        return events;
    }

    public long getRegistrations() {
        return registrations;
    }

    public long getAttendance() {
        return attendance;
    }
}