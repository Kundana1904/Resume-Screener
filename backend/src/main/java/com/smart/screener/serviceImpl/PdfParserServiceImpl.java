package com.smart.screener.serviceImpl;

import com.smart.screener.exception.FileProcessingException;
import com.smart.screener.service.PdfParserService;
import com.smart.screener.util.PdfTextExtractor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class PdfParserServiceImpl implements PdfParserService {

    private static final Logger log = LoggerFactory.getLogger(PdfParserServiceImpl.class);

    @Override
    public String extractText(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new FileProcessingException("Uploaded file is empty");
        }

        String originalFilename = file.getOriginalFilename() != null ? file.getOriginalFilename().toLowerCase() : "";

        if (originalFilename.endsWith(".pdf")) {
            try {
                return PdfTextExtractor.extractTextFromPdf(file.getInputStream());
            } catch (IOException e) {
                log.error("Failed to read input stream from multipart PDF: {}", file.getOriginalFilename(), e);
                throw new FileProcessingException("Could not read uploaded PDF file", e);
            }
        } else if (originalFilename.endsWith(".txt") || originalFilename.endsWith(".md")) {
            try {
                return new String(file.getBytes(), StandardCharsets.UTF_8).trim();
            } catch (IOException e) {
                log.error("Failed to read text file: {}", file.getOriginalFilename(), e);
                throw new FileProcessingException("Could not read text resume file", e);
            }
        } else {
            throw new FileProcessingException("Unsupported file type. Please upload a .pdf, .txt, or .md file.");
        }
    }

    @Override
    public String extractText(String textContent) {
        return (textContent != null) ? textContent.trim() : "";
    }
}
