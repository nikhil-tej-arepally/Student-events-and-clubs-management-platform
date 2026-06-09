package com.nikhil.eventplatform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nikhil.eventplatform.service.QRCodeService;

@RestController
@RequestMapping("/qr")
public class QRController {

    private final QRCodeService
            qrCodeService;

    public QRController(
            QRCodeService qrCodeService) {

        this.qrCodeService =
                qrCodeService;
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<byte[]>
    generateEventQR(

            @PathVariable Long eventId)

            throws Exception {

        String qrData =
                "ATTENDANCE_EVENT_"
                        + eventId;

        byte[] qrImage =
                qrCodeService
                        .generateQRCode(
                                qrData);

        return ResponseEntity.ok()

                .header(
                        "Content-Type",
                        "image/png")

                .body(qrImage);
    }
}