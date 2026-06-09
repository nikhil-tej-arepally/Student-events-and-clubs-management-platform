package com.nikhil.eventplatform.service;

import org.springframework.stereotype.Service;

import com.nikhil.eventplatform.dto.DashboardStatsDTO;
import com.nikhil.eventplatform.repository.AttendanceRepository;
import com.nikhil.eventplatform.repository.ClubRepository;
import com.nikhil.eventplatform.repository.EventRepository;
import com.nikhil.eventplatform.repository.RegistrationRepository;
import com.nikhil.eventplatform.repository.UserRepository;

@Service
public class DashboardService {

    private final UserRepository userRepository;

    private final ClubRepository clubRepository;

    private final EventRepository eventRepository;

    private final RegistrationRepository registrationRepository;

    private final AttendanceRepository attendanceRepository;

    public DashboardService(
            UserRepository userRepository,
            ClubRepository clubRepository,
            EventRepository eventRepository,
            RegistrationRepository registrationRepository,
            AttendanceRepository attendanceRepository) {

        this.userRepository = userRepository;
        this.clubRepository = clubRepository;
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
        this.attendanceRepository = attendanceRepository;
    }

    public DashboardStatsDTO getStats() {

        return new DashboardStatsDTO(

                userRepository.count(),

                clubRepository.count(),

                eventRepository.count(),

                registrationRepository.count(),

                attendanceRepository.count()
        );
    }
}