package com.smart.screener.service;

import org.springframework.web.multipart.MultipartFile;

public interface PdfParserService {
    String extractText(MultipartFile file);
    String extractText(String textContent);
}
