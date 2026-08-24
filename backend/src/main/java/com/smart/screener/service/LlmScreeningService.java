package com.smart.screener.service;

import com.smart.screener.dto.CandidateExtractDto;
import com.smart.screener.dto.LlmScreeningResponseDto;
import com.smart.screener.entity.JobDescription;

public interface LlmScreeningService {
    LlmScreeningResponseDto screenCandidate(JobDescription job, CandidateExtractDto candidate);
}
