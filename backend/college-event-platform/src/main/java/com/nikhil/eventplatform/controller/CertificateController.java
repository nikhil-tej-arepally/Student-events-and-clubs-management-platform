package com.nikhil.eventplatform.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.nikhil.eventplatform.entity.Attendance;
import com.nikhil.eventplatform.service.CertificateService;

@RestController
@RequestMapping("/certificates")
public class CertificateController {

    private final CertificateService
            certificateService;

    public CertificateController(
            CertificateService certificateService) {

        this.certificateService =
                certificateService;
    }

    @GetMapping("/my")
    public List<Attendance>
    getMyCertificates(

            Authentication authentication) {

        String email =
                authentication.getName();

        return certificateService
                .getEligibleCertificates(
                        email);
    }

    @GetMapping("/download/{eventId}")
    public ResponseEntity<byte[]>
    downloadCertificate(

            @PathVariable Long eventId,

            Authentication authentication)

            throws Exception {

        String email =
                authentication.getName();

        byte[] pdf =

                certificateService
                        .generateCertificateByEmail(
                                email,
                                eventId);

        return ResponseEntity.ok()

                .header(
                        "Content-Disposition",
                        "attachment; filename=certificate.pdf")

                .header(
                        "Content-Type",
                        "application/pdf")

                .body(pdf);
    }
}