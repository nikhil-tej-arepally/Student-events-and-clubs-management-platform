package com.nikhil.eventplatform.service;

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
public class CertificateService {

    private final AttendanceRepository
            attendanceRepository;

    private final UserRepository
            userRepository;

    private final EventRepository
            eventRepository;
    
    private final PdfGenerator pdfGenerator;

    public CertificateService(

            AttendanceRepository attendanceRepository,

            UserRepository userRepository,

            EventRepository eventRepository, PdfGenerator pdfGenerator) {

        this.attendanceRepository =
                attendanceRepository;

        this.userRepository =
                userRepository;

        this.eventRepository =
                eventRepository;
        this.pdfGenerator=pdfGenerator;
    }

    public byte[] generateCertificate(

            Long userId,

            Long eventId) throws Exception{

        User user =
                userRepository.findById(
                        userId)

                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "User not found"));

        Event event =
                eventRepository.findById(
                        eventId)

                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Event not found"));

        Attendance attendance =
                attendanceRepository

                        .findByUserAndEvent(
                                user,
                                event)

                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Attendance not found"));

        if(!attendance.isPresent()) {

            throw new RuntimeException(
                    "Student absent");
        }

        return pdfGenerator
                .generateCertificatePdf(
                        user.getName(),
                        event.getTitle());
    }
    
    public List<Attendance>
    getEligibleCertificates(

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

    public byte[]
    generateCertificateByEmail(

            String email,

            Long eventId)

            throws Exception {

        User user =
                userRepository

                        .findByEmail(email)

                        .orElseThrow(() ->

                                new ResourceNotFoundException(
                                        "User not found"));

        return generateCertificate(
                user.getId(),
                eventId);
    }
}