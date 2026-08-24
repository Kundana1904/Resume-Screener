package com.smart.screener.service;

import com.smart.screener.dto.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ScreenerService {
    JobResponseDto createJob(JobRequestDto request);
    List<JobResponseDto> getAllJobs();
    JobResponseDto getJobById(Long id);

    List<CandidateDetailDto> uploadResumes(Long jobId, List<MultipartFile> files);
    AnalysisSummaryResponseDto analyzeJobResumes(Long jobId);
    AnalysisSummaryResponseDto getResults(Long jobId);
    List<ScreeningResultDto> getRankedCandidates(Long jobId);
    List<ScreeningResultDto> getShortlistedCandidates(Long jobId);
    CandidateDetailDto getCandidateDetail(Long candidateId);
    ScreeningResultDto toggleShortlist(Long candidateId, Boolean isShortlisted);
    
    JobResponseDto loadSampleData();
}
