package com.smart.screener.util;

import com.smart.screener.exception.FileProcessingException;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class PdfTextExtractor {

    private static final Logger log = LoggerFactory.getLogger(PdfTextExtractor.class);

    public static String extractTextFromPdf(InputStream inputStream) {
        try (PDDocument document = Loader.loadPDF(inputStream.readAllBytes())) {
            if (document.isEncrypted()) {
                throw new FileProcessingException("PDF document is encrypted and cannot be parsed");
            }
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            if (text == null || text.trim().isEmpty()) {
                log.warn("Extracted empty text from PDF resume stream");
                return "";
            }
            return text.trim();
        } catch (IOException e) {
            log.error("Failed to parse PDF document: ", e);
            throw new FileProcessingException("Error extracting text from PDF resume: " + e.getMessage(), e);
        }
    }

    public static String extractTextFromPdf(File file) {
        if (!file.exists()) {
            throw new FileProcessingException("File not found at path: " + file.getAbsolutePath());
        }
        try (PDDocument document = Loader.loadPDF(file)) {
            if (document.isEncrypted()) {
                throw new FileProcessingException("PDF document is encrypted and cannot be parsed");
            }
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            return (text != null) ? text.trim() : "";
        } catch (IOException e) {
            log.error("Failed to parse PDF document: {}", file.getAbsolutePath(), e);
            throw new FileProcessingException("Error extracting text from PDF: " + e.getMessage(), e);
        }
    }
}
