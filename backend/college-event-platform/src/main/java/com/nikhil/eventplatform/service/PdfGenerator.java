package com.nikhil.eventplatform.service;

import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class PdfGenerator {

    public byte[] generateCertificatePdf(

            String studentName,

            String eventName)

            throws Exception {

        Document document =
                new Document();

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        PdfWriter.getInstance(
                document,
                out);

        document.open();

        document.add(
                new Paragraph(
                        "Certificate of Participation"));

        document.add(
                new Paragraph(" "));

        document.add(
                new Paragraph(
                        "This certifies that "
                                + studentName));

        document.add(
                new Paragraph(
                        "successfully attended"));

        document.add(
                new Paragraph(
                        eventName));

        document.close();

        return out.toByteArray();
    }
}