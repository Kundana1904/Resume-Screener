package com.smart.screener;

import com.smart.screener.dto.*;
import com.smart.screener.entity.JobDescription;
import com.smart.screener.service.PdfParserService;
import com.smart.screener.service.ResumeExtractorService;
import com.smart.screener.service.LlmScreeningService;
import com.smart.screener.service.ScreenerService;
import com.smart.screener.serviceImpl.ResumeScreeningLlmServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SmartResumeScreenerApplicationTests {

    @Autowired
    private ScreenerService screenerService;

    @Autowired
    private ResumeExtractorService extractorService;

    @Autowired
    private PdfParserService pdfParserService;

    @Autowired
    private LlmScreeningService llmService;

    @Test
    @DisplayName("1. Spring Context & Injected Services Load Correctly")
    void contextLoads() {
        assertNotNull(screenerService, "ScreenerService must be injected");
        assertNotNull(extractorService, "ResumeExtractorService must be injected");
        assertNotNull(pdfParserService, "PdfParserService must be injected");
        assertNotNull(llmService, "LlmScreeningService must be injected");
    }

    @Test
    @DisplayName("2. Complete End-to-End Workflow: Job Creation -> Dynamic Screening -> Ranking -> Shortlisting")
    void testCompleteScreeningWorkflow() {
        // Step 1: Create Job
        JobResponseDto sampleJob = screenerService.loadSampleData();
        assertNotNull(sampleJob);
        assertNotNull(sampleJob.getId());
        assertEquals("Senior Full Stack Java & React Engineer", sampleJob.getTitle());

        // Step 2: Retrieve Results Summary
        AnalysisSummaryResponseDto results = screenerService.getResults(sampleJob.getId());
        assertNotNull(results);
        assertEquals(4, results.getTotalCandidates(), "Must process all 4 sample candidates");
        assertTrue(results.getShortlistedCount() >= 1, "Must identify shortlisted candidates");
        assertTrue(results.getAverageMatchScore() > 50, "Average match score should be computed dynamically");
        assertNotNull(results.getTopCandidateName(), "Top candidate name must be populated");
        assertTrue(results.getTopCandidateScore() >= 75, "Top candidate score should be >= 75");

        // Step 3: Verify Ranking Order is Strictly Descending
        List<ScreeningResultDto> candidateResults = results.getResults();
        for (int i = 0; i < candidateResults.size() - 1; i++) {
            ScreeningResultDto current = candidateResults.get(i);
            ScreeningResultDto next = candidateResults.get(i + 1);
            assertTrue(current.getMatchScore() >= next.getMatchScore(),
                    "Candidates must be ordered strictly by matchScore descending");
            assertEquals(i + 1, current.getRankNumber(), "Rank numbers must be sequential 1, 2, 3...");
            assertNotNull(current.getEngineUsed(), "Engine used must be transparently recorded");
            assertNotNull(current.getJustification(), "Recruiter justification must be provided");
            assertNotNull(current.getShortlistRecommendation(), "Shortlist recommendation must be provided");
        }

        // Step 4: Verify Candidate Detail View
        Long firstCandidateId = candidateResults.get(0).getCandidateResumeId();
        CandidateDetailDto detail = screenerService.getCandidateDetail(firstCandidateId);
        assertNotNull(detail);
        assertEquals(firstCandidateId, detail.getCandidateResumeId());
        assertFalse(detail.getExtractedSkills().isEmpty(), "Extracted skills must not be empty");
        assertNotNull(detail.getExperienceMatch(), "Experience match assessment must be present");
        assertNotNull(detail.getEducationMatch(), "Education match assessment must be present");

        // Step 5: Verify Manual Shortlist Override Toggle
        boolean initialStatus = detail.getIsShortlisted();
        ScreeningResultDto updatedResult = screenerService.toggleShortlist(firstCandidateId, !initialStatus);
        assertEquals(!initialStatus, updatedResult.getIsShortlisted(), "Shortlist status must flip on toggle");
        assertTrue(updatedResult.getManualOverride(), "Manual override flag must be set to true");
    }

    @Test
    @DisplayName("3. Test Arbitrary Unseen Resume (David Miller - Cloud & DevOps) with No Hardcoding")
    void testArbitraryUnseenCandidateResume() {
        // Create a dedicated JD for Cloud Engineer
        JobRequestDto cloudJob = JobRequestDto.builder()
                .title("Cloud Infrastructure & DevOps Lead")
                .description("Seeking a Cloud Engineer with deep expertise in AWS, Docker, Kubernetes, Terraform, CI/CD, and PostgreSQL.")
                .requiredSkills(List.of("AWS", "Docker", "Kubernetes", "Terraform", "CI/CD", "PostgreSQL", "Linux"))
                .minimumExperience(3)
                .build();

        JobResponseDto createdJob = screenerService.createJob(cloudJob);
        assertNotNull(createdJob.getId());

        // Novel resume text
        String novelResume = """
                David Miller
                Email: david.miller@email.com | Phone: +1-555-0812 | Austin, TX
                PROFESSIONAL SUMMARY
                Cloud Infrastructure and DevOps Engineer with 5+ years of experience designing automated deployment pipelines on AWS.
                TECHNICAL SKILLS
                AWS, Docker, Kubernetes, Terraform, CI/CD, GitHub Actions, Linux, PostgreSQL, Python, Bash
                WORK EXPERIENCE
                - Senior Cloud & DevOps Engineer at ScaleOps (2020-Present): Built Kubernetes clusters and Terraform infrastructure on AWS.
                - SRE at CloudWave (2018-2020): Automated CI/CD deployments.
                EDUCATION
                Bachelor of Science in Electrical and Computer Engineering - UT Austin (2018)
                """;

        MockMultipartFile mockFile = new MockMultipartFile(
                "files",
                "david_miller_cloud_devops.txt",
                "text/plain",
                novelResume.getBytes(StandardCharsets.UTF_8)
        );

        List<CandidateDetailDto> uploaded = screenerService.uploadResumes(createdJob.getId(), List.of(mockFile));
        assertEquals(1, uploaded.size());
        assertEquals("David Miller", uploaded.get(0).getCandidateName());
        assertTrue(uploaded.get(0).getExtractedSkills().contains("AWS"));
        assertTrue(uploaded.get(0).getExtractedSkills().contains("Docker"));
        assertTrue(uploaded.get(0).getExtractedSkills().contains("Kubernetes"));

        // Analyze
        AnalysisSummaryResponseDto analysis = screenerService.analyzeJobResumes(createdJob.getId());
        assertEquals(1, analysis.getTotalCandidates());
        ScreeningResultDto result = analysis.getResults().get(0);
        assertTrue(result.getMatchScore() >= 80, "David Miller should match the Cloud JD with a high score");
        assertTrue(result.getMatchedSkills().contains("AWS"));
        assertTrue(result.getMatchedSkills().contains("Docker"));
        assertTrue(result.getMatchedSkills().contains("Kubernetes"));
        assertEquals("RECOMMENDED", result.getShortlistRecommendation());
        assertTrue(result.getIsShortlisted());
    }

    @Test
    @DisplayName("4. Verify LLM Prompt Integrity & Anti-Hallucination Directives")
    void testLlmPromptIntegrity() {
        ResumeScreeningLlmServiceImpl impl = (ResumeScreeningLlmServiceImpl) llmService;
        JobDescription job = JobDescription.builder()
                .title("Software Engineer")
                .description("Build scalable web systems")
                .requiredSkills("Java, React")
                .minimumExperience(2)
                .build();

        CandidateExtractDto candidate = CandidateExtractDto.builder()
                .candidateName("John Doe")
                .skills(List.of("Java", "Spring Boot"))
                .experience(List.of("Software Engineer at TechCorp (2020-Present)"))
                .education(List.of("B.S. in Computer Science"))
                .rawText("John Doe - Software Engineer")
                .build();

        String prompt = impl.buildPrompt(job, candidate);
        assertTrue(prompt.contains("Do not invent any information that is not present in the resume"),
                "Prompt must contain strict anti-hallucination directive");
        assertTrue(prompt.contains("Return only valid JSON"), "Prompt must require JSON schema");
        assertTrue(prompt.contains("matchScore"), "Prompt schema must require matchScore");
        assertTrue(prompt.contains("matchedSkills"), "Prompt schema must require matchedSkills");
        assertTrue(prompt.contains("missingSkills"), "Prompt schema must require missingSkills");
        assertTrue(prompt.contains("justification"), "Prompt schema must require justification");
    }
}
