package com.smart.screener.service;

import com.smart.screener.dto.CandidateExtractDto;

public interface ResumeExtractorService {
    CandidateExtractDto extractStructuredData(String rawText, String fallbackFileName);
}
