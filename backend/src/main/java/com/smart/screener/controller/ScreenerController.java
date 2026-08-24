package com.smart.screener.controller;

import com.smart.screener.dto.*;
import com.smart.screener.service.ScreenerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/screener")
@Tag(name = "AI Resume Analyzer", description = "Endpoints for Job Management, Multi-Resume Upload, Semantic LLM Screening, Candidate Ranking, and Shortlisting")
@CrossOrigin(origins = "*")
public class ScreenerController {

    private final ScreenerService screenerService;

    public ScreenerController(ScreenerService screenerService) {
        this.screenerService = screenerService;
    }

    @PostMapping("/jobs")
    @Operation(summary = "Create a new Job Description for screening")
    public ResponseEntity<JobResponseDto> createJob(@Valid @RequestBody JobRequestDto request) {
        return new ResponseEntity<>(screenerService.createJob(request), HttpStatus.CREATED);
    }

    @GetMapping("/jobs")
    @Operation(summary = "Get all Job Descriptions")
    public ResponseEntity<List<JobResponseDto>> getAllJobs() {
        return ResponseEntity.ok(screenerService.getAllJobs());
    }

    @GetMapping("/jobs/{id}")
    @Operation(summary = "Get Job Description by ID")
    public ResponseEntity<JobResponseDto> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(screenerService.getJobById(id));
    }

    @PostMapping(value = "/resumes", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload multiple candidate resumes (PDF, TXT, MD) for a Job")
    public ResponseEntity<List<CandidateDetailDto>> uploadResumes(
            @RequestParam("jobId") Long jobId,
            @RequestParam("files") List<MultipartFile> files) {
        return new ResponseEntity<>(screenerService.uploadResumes(jobId, files), HttpStatus.CREATED);
    }

    @PostMapping("/analyze")
    @Operation(summary = "Execute LLM Semantic Screening and Rank all candidates for a Job")
    public ResponseEntity<AnalysisSummaryResponseDto> analyzeResumes(@RequestBody Map<String, Long> payload) {
        Long jobId = payload.get("jobId");
        if (jobId == null) {
            throw new IllegalArgumentException("jobId is required in request body");
        }
        return ResponseEntity.ok(screenerService.analyzeJobResumes(jobId));
    }

    @GetMapping("/results/{jobId}")
    @Operation(summary = "Get all screening results and summary metrics for a Job")
    public ResponseEntity<AnalysisSummaryResponseDto> getResults(@PathVariable Long jobId) {
        return ResponseEntity.ok(screenerService.getResults(jobId));
    }

    @GetMapping("/results/{jobId}/ranked")
    @Operation(summary = "Get ranked list of candidates sorted by matchScore descending")
    public ResponseEntity<List<ScreeningResultDto>> getRankedCandidates(@PathVariable Long jobId) {
        return ResponseEntity.ok(screenerService.getRankedCandidates(jobId));
    }

    @GetMapping("/results/{jobId}/shortlisted")
    @Operation(summary = "Get shortlisted candidates for a Job")
    public ResponseEntity<List<ScreeningResultDto>> getShortlistedCandidates(@PathVariable Long jobId) {
        return ResponseEntity.ok(screenerService.getShortlistedCandidates(jobId));
    }

    @GetMapping("/candidate/{candidateId}")
    @Operation(summary = "Get detailed candidate information, extracted sections, and LLM evaluation")
    public ResponseEntity<CandidateDetailDto> getCandidateDetail(@PathVariable Long candidateId) {
        return ResponseEntity.ok(screenerService.getCandidateDetail(candidateId));
    }

    /**
     * Toggle shortlist status via JSON body: {"isShortlisted": true}
     * Also accepts query param: ?shortlisted=true for convenience
     */
    @PatchMapping("/candidate/{candidateId}/shortlist")
    @Operation(summary = "Manually toggle / override candidate shortlist status")
    public ResponseEntity<ScreeningResultDto> toggleShortlist(
            @PathVariable Long candidateId,
            @RequestParam(value = "shortlisted", required = false) Boolean shortlistedParam,
            @RequestBody(required = false) Map<String, Boolean> payload) {
        // Prefer request body, fall back to query param
        Boolean isShortlisted = null;
        if (payload != null && payload.containsKey("isShortlisted")) {
            isShortlisted = payload.get("isShortlisted");
        } else if (shortlistedParam != null) {
            isShortlisted = shortlistedParam;
        }
        return ResponseEntity.ok(screenerService.toggleShortlist(candidateId, isShortlisted));
    }

    @PostMapping("/sample-data")
    @Operation(summary = "Load comprehensive sample Job Description and 4 ranked candidate profiles for instant 1-click testing")
    public ResponseEntity<JobResponseDto> loadSampleData() {
        return ResponseEntity.ok(screenerService.loadSampleData());
    }
}
