package com.smart.screener.serviceImpl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smart.screener.dto.*;
import com.smart.screener.entity.*;
import com.smart.screener.exception.ResourceNotFoundException;
import com.smart.screener.repository.*;
import com.smart.screener.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class ScreenerServiceImpl implements ScreenerService {

    private static final Logger log = LoggerFactory.getLogger(ScreenerServiceImpl.class);

    private final JobDescriptionRepository jobRepository;
    private final CandidateResumeRepository resumeRepository;
    private final ScreeningResultRepository resultRepository;
    private final PdfParserService pdfParserService;
    private final ResumeExtractorService extractorService;
    private final LlmScreeningService llmService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ScreenerServiceImpl(
            JobDescriptionRepository jobRepository,
            CandidateResumeRepository resumeRepository,
            ScreeningResultRepository resultRepository,
            PdfParserService pdfParserService,
            ResumeExtractorService extractorService,
            LlmScreeningService llmService) {
        this.jobRepository = jobRepository;
        this.resumeRepository = resumeRepository;
        this.resultRepository = resultRepository;
        this.pdfParserService = pdfParserService;
        this.extractorService = extractorService;
        this.llmService = llmService;
    }

    @Override
    public JobResponseDto createJob(JobRequestDto request) {
        String requiredSkillsString = request.getRequiredSkills() != null
                ? String.join(", ", request.getRequiredSkills())
                : "";

        JobDescription job = JobDescription.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .requiredSkills(requiredSkillsString)
                .minimumExperience(request.getMinimumExperience() != null ? request.getMinimumExperience() : 2)
                .build();

        JobDescription saved = jobRepository.save(job);
        return mapJobToDto(saved);
    }

    @Override
    public List<JobResponseDto> getAllJobs() {
        return jobRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::mapJobToDto)
                .collect(Collectors.toList());
    }

    @Override
    public JobResponseDto getJobById(Long id) {
        JobDescription job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job Description not found with id: " + id));
        return mapJobToDto(job);
    }

    @Override
    public List<CandidateDetailDto> uploadResumes(Long jobId, List<MultipartFile> files) {
        JobDescription job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        List<CandidateDetailDto> uploadedCandidates = new ArrayList<>();

        for (MultipartFile file : files) {
            String rawText = pdfParserService.extractText(file);
            CandidateExtractDto extract = extractorService.extractStructuredData(rawText, file.getOriginalFilename());

            CandidateResume resume = CandidateResume.builder()
                    .jobId(job.getId())
                    .fileName(file.getOriginalFilename())
                    .candidateName(extract.getCandidateName())
                    .email(extract.getEmail())
                    .phone(extract.getPhone())
                    .rawText(rawText)
                    .extractedSkills(writeJson(extract.getSkills()))
                    .extractedExperience(writeJson(extract.getExperience()))
                    .extractedEducation(writeJson(extract.getEducation()))
                    .build();

            CandidateResume saved = resumeRepository.save(resume);
            uploadedCandidates.add(mapCandidateToDetail(saved, job, null));
        }

        return uploadedCandidates;
    }

    @Override
    public AnalysisSummaryResponseDto analyzeJobResumes(Long jobId) {
        JobDescription job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        List<CandidateResume> candidates = resumeRepository.findByJobId(jobId);
        if (candidates.isEmpty()) {
            throw new ResourceNotFoundException("No candidate resumes found for this Job Description. Please upload resumes first.");
        }

        // Delete prior results for fresh screening
        resultRepository.deleteByJobId(jobId);

        List<ScreeningResult> results = new ArrayList<>();

        for (CandidateResume candidate : candidates) {
            CandidateExtractDto extract = CandidateExtractDto.builder()
                    .candidateName(candidate.getCandidateName())
                    .email(candidate.getEmail())
                    .phone(candidate.getPhone())
                    .skills(readJsonList(candidate.getExtractedSkills()))
                    .experience(readJsonList(candidate.getExtractedExperience()))
                    .education(readJsonList(candidate.getExtractedEducation()))
                    .rawText(candidate.getRawText())
                    .build();

            LlmScreeningResponseDto llmResp = llmService.screenCandidate(job, extract);

            boolean isShortlisted = "RECOMMENDED".equalsIgnoreCase(llmResp.getShortlistRecommendation()) ||
                    (llmResp.getMatchScore() != null && llmResp.getMatchScore() >= 75);

            String status = isShortlisted ? "SHORTLISTED" :
                    ("CONSIDER".equalsIgnoreCase(llmResp.getShortlistRecommendation()) ? "CONSIDER" : "NOT SHORTLISTED");

            ScreeningResult res = ScreeningResult.builder()
                    .jobId(job.getId())
                    .candidateResumeId(candidate.getId())
                    .candidateName(candidate.getCandidateName())
                    .fileName(candidate.getFileName())
                    .matchScore(llmResp.getMatchScore())
                    .shortlistRecommendation(llmResp.getShortlistRecommendation())
                    .shortlistStatus(status)
                    .isShortlisted(isShortlisted)
                    .manualOverride(false)
                    .engineUsed(llmResp.getEngineUsed())
                    .shortlistReason(llmResp.getShortlistReason())
                    .matchedSkills(writeJson(llmResp.getMatchedSkills()))
                    .missingSkills(writeJson(llmResp.getMissingSkills()))
                    .experienceMatch(llmResp.getExperienceMatch())
                    .educationMatch(llmResp.getEducationMatch())
                    .strengths(writeJson(llmResp.getStrengths()))
                    .gaps(writeJson(llmResp.getGaps()))
                    .justification(llmResp.getJustification())
                    .screenedAt(LocalDateTime.now())
                    .build();

            results.add(res);
        }

        // Sort descending by matchScore for ranking assignment
        results.sort((a, b) -> Integer.compare(b.getMatchScore(), a.getMatchScore()));

        for (int i = 0; i < results.size(); i++) {
            results.get(i).setRankNumber(i + 1);
        }

        List<ScreeningResult> savedResults = resultRepository.saveAll(results);
        return buildSummary(job, savedResults);
    }

    @Override
    public AnalysisSummaryResponseDto getResults(Long jobId) {
        JobDescription job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));
        List<ScreeningResult> results = resultRepository.findByJobIdOrderByMatchScoreDesc(jobId);
        return buildSummary(job, results);
    }

    @Override
    public List<ScreeningResultDto> getRankedCandidates(Long jobId) {
        return resultRepository.findByJobIdOrderByMatchScoreDesc(jobId).stream()
                .map(this::mapResultToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ScreeningResultDto> getShortlistedCandidates(Long jobId) {
        return resultRepository.findByJobIdAndIsShortlistedTrueOrderByMatchScoreDesc(jobId).stream()
                .map(this::mapResultToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CandidateDetailDto getCandidateDetail(Long candidateId) {
        CandidateResume candidate = resumeRepository.findById(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found with id: " + candidateId));
        JobDescription job = jobRepository.findById(candidate.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Associated Job not found with id: " + candidate.getJobId()));
        ScreeningResult result = resultRepository.findByCandidateResumeId(candidateId).orElse(null);

        return mapCandidateToDetail(candidate, job, result);
    }

    @Override
    public ScreeningResultDto toggleShortlist(Long candidateId, Boolean isShortlisted) {
        ScreeningResult result = resultRepository.findByCandidateResumeId(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException("Screening result not found for candidate id: " + candidateId));

        boolean newStatus = (isShortlisted != null) ? isShortlisted : !result.getIsShortlisted();
        result.setIsShortlisted(newStatus);
        result.setShortlistStatus(newStatus ? "SHORTLISTED" : "NOT SHORTLISTED");
        result.setManualOverride(true);
        result.setShortlistReason((newStatus ? "[Recruiter Approved] " : "[Recruiter Declined] ") + result.getShortlistReason());

        ScreeningResult saved = resultRepository.save(result);
        return mapResultToDto(saved);
    }

    @Override
    public JobResponseDto loadSampleData() {
        JobRequestDto sampleJob = JobRequestDto.builder()
                .title("Senior Full Stack Java & React Engineer")
                .description("We are seeking an experienced Full Stack Engineer to lead modern microservice architecture and responsive React frontend applications. The ideal candidate has deep expertise in Spring Boot, REST APIs, React, TypeScript, Docker, SQL, and AWS cloud environments.")
                .requiredSkills(List.of("Java", "Spring Boot", "React", "TypeScript", "REST API", "SQL", "Docker", "AWS"))
                .minimumExperience(4)
                .build();

        JobResponseDto createdJob = createJob(sampleJob);
        Long jobId = createdJob.getId();

        // Sample candidate raw resumes - Extracted dynamically through ResumeExtractorService
        String alexRaw = """
                Alex Chen
                Email: alex.chen@email.com | Phone: +1-555-0192 | Seattle, WA
                PROFESSIONAL SUMMARY
                Senior Full Stack Engineer with 6+ years of end-to-end software development experience specializing in Java, Spring Boot microservices, React, TypeScript, and AWS cloud infrastructures.
                TECHNICAL SKILLS
                Java, Spring Boot, React, TypeScript, REST API, SQL, Docker, AWS, Microservices, PostgreSQL, Git, Maven
                PROFESSIONAL EXPERIENCE
                - Lead Full Stack Engineer at FinTech Corp (2021-Present): Designed Spring Boot microservices and React dashboards.
                - Senior Backend Developer at CloudSoft (2018-2021): Built high-throughput REST APIs and PostgreSQL pipelines.
                EDUCATION
                Bachelor of Science in Computer Science - University of Washington (2018)
                """;

        String priyaRaw = """
                Priya Sharma
                Email: priya.sharma@email.com | Phone: +1-555-0144 | San Jose, CA
                PROFESSIONAL SUMMARY
                Frontend Engineer with 5+ years of experience crafting interactive user interfaces using React, JavaScript, TypeScript, and Tailwind CSS.
                TECHNICAL SKILLS
                React, JavaScript, TypeScript, Tailwind CSS, HTML, CSS, Next.js, Redux, REST API, Webpack, Jest
                WORK EXPERIENCE
                - Senior Frontend Developer at WebCraft (2020-Present): Developed high-performance React UI components.
                - Frontend Engineer at StudioDesign (2018-2020): Created mobile-responsive dashboards.
                EDUCATION
                Bachelor of Technology in Information Technology - IIT Delhi (2018)
                """;

        String marcusRaw = """
                Marcus Johnson
                Email: marcus.j@email.com | Phone: +1-555-0188 | Atlanta, GA
                PROFESSIONAL SUMMARY
                Backend Software Engineer with 7 years of specialized experience in Java, Spring Boot, Hibernate, MySQL, and Kafka streaming.
                TECHNICAL SKILLS
                Java, Spring Boot, Hibernate, SQL, MySQL, REST API, Kafka, Microservices, JUnit, Mockito, Linux
                WORK EXPERIENCE
                - Senior Backend Engineer at Enterprise Systems (2019-Present): Engineered Spring Boot REST APIs and Kafka streaming.
                - Junior Java Developer (2017-2019): Maintained relational databases and JPA queries.
                EDUCATION
                Master of Science in Software Engineering - Georgia Tech (2017)
                """;

        String emilyRaw = """
                Emily Davis
                Email: emily.davis@email.com | Phone: +1-555-0123 | Boston, MA
                PROFESSIONAL SUMMARY
                Motivated Junior Software Developer with a background in Python, Flask, JavaScript, and HTML/CSS.
                TECHNICAL SKILLS
                Python, Flask, HTML, CSS, JavaScript, Git, SQLite
                EXPERIENCE
                - Junior Web Developer Intern at CodeHub (2023-2024): Built Flask prototypes and landing pages.
                EDUCATION
                Bachelor of Science in Mathematics - Boston University (2023)
                """;

        createDynamicCandidate(jobId, "alex_chen_senior_fullstack.txt", alexRaw);
        createDynamicCandidate(jobId, "priya_sharma_react_frontend.txt", priyaRaw);
        createDynamicCandidate(jobId, "marcus_johnson_java_backend.txt", marcusRaw);
        createDynamicCandidate(jobId, "emily_davis_junior_dev.txt", emilyRaw);

        // Run dynamic screening through LLM / Semantic engine
        analyzeJobResumes(jobId);
        return getJobById(jobId);
    }

    private void createDynamicCandidate(Long jobId, String fileName, String rawText) {
        CandidateExtractDto extract = extractorService.extractStructuredData(rawText, fileName);
        CandidateResume res = CandidateResume.builder()
                .jobId(jobId)
                .candidateName(extract.getCandidateName())
                .email(extract.getEmail())
                .phone(extract.getPhone())
                .fileName(fileName)
                .extractedSkills(writeJson(extract.getSkills()))
                .extractedExperience(writeJson(extract.getExperience()))
                .extractedEducation(writeJson(extract.getEducation()))
                .rawText(rawText)
                .build();
        resumeRepository.save(res);
    }

    private AnalysisSummaryResponseDto buildSummary(JobDescription job, List<ScreeningResult> results) {
        int total = results.size();
        int shortlisted = (int) results.stream().filter(r -> Boolean.TRUE.equals(r.getIsShortlisted())).count();
        double avgScore = total > 0 ? results.stream().mapToInt(ScreeningResult::getMatchScore).average().orElse(0.0) : 0.0;
        ScreeningResult top = results.isEmpty() ? null : results.get(0);

        return AnalysisSummaryResponseDto.builder()
                .jobId(job.getId())
                .jobTitle(job.getTitle())
                .totalCandidates(total)
                .shortlistedCount(shortlisted)
                .averageMatchScore((int) Math.round(avgScore))
                .topCandidateName(top != null ? top.getCandidateName() : "N/A")
                .topCandidateScore(top != null ? top.getMatchScore() : 0)
                .results(results.stream().map(this::mapResultToDto).collect(Collectors.toList()))
                .build();
    }

    private JobResponseDto mapJobToDto(JobDescription job) {
        List<String> skills = (job.getRequiredSkills() != null && !job.getRequiredSkills().isEmpty())
                ? Arrays.asList(job.getRequiredSkills().split(",\\s*"))
                : Collections.emptyList();

        List<CandidateResume> candidates = resumeRepository.findByJobId(job.getId());
        List<ScreeningResult> shortlisted = resultRepository.findByJobIdAndIsShortlistedTrueOrderByMatchScoreDesc(job.getId());

        return JobResponseDto.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .requiredSkills(skills)
                .minimumExperience(job.getMinimumExperience())
                .createdAt(job.getCreatedAt())
                .totalCandidates(candidates.size())
                .shortlistedCandidates(shortlisted.size())
                .build();
    }

    private ScreeningResultDto mapResultToDto(ScreeningResult res) {
        return ScreeningResultDto.builder()
                .id(res.getId())
                .jobId(res.getJobId())
                .candidateResumeId(res.getCandidateResumeId())
                .candidateName(res.getCandidateName())
                .fileName(res.getFileName())
                .matchScore(res.getMatchScore())
                .rankNumber(res.getRankNumber())
                .shortlistRecommendation(res.getShortlistRecommendation())
                .shortlistStatus(res.getShortlistStatus())
                .isShortlisted(res.getIsShortlisted())
                .manualOverride(res.getManualOverride())
                .engineUsed(res.getEngineUsed())
                .shortlistReason(res.getShortlistReason())
                .matchedSkills(readJsonList(res.getMatchedSkills()))
                .missingSkills(readJsonList(res.getMissingSkills()))
                .experienceMatch(res.getExperienceMatch())
                .educationMatch(res.getEducationMatch())
                .strengths(readJsonList(res.getStrengths()))
                .gaps(readJsonList(res.getGaps()))
                .justification(res.getJustification())
                .screenedAt(res.getScreenedAt())
                .build();
    }

    private CandidateDetailDto mapCandidateToDetail(CandidateResume candidate, JobDescription job, ScreeningResult result) {
        List<String> jobSkills = (job.getRequiredSkills() != null && !job.getRequiredSkills().isEmpty())
                ? Arrays.asList(job.getRequiredSkills().split(",\\s*"))
                : Collections.emptyList();

        CandidateDetailDto.Builder builder = CandidateDetailDto.builder()
                .candidateResumeId(candidate.getId())
                .jobId(job.getId())
                .jobTitle(job.getTitle())
                .candidateName(candidate.getCandidateName())
                .email(candidate.getEmail())
                .phone(candidate.getPhone())
                .fileName(candidate.getFileName())
                .uploadedAt(candidate.getUploadedAt())
                .extractedSkills(readJsonList(candidate.getExtractedSkills()))
                .extractedExperience(readJsonList(candidate.getExtractedExperience()))
                .extractedEducation(readJsonList(candidate.getExtractedEducation()))
                .rawResumeText(candidate.getRawText())
                .jobRequiredSkills(jobSkills)
                .jobMinimumExperience(job.getMinimumExperience())
                .jobDescriptionText(job.getDescription());

        if (result != null) {
            builder.screeningResultId(result.getId())
                    .matchScore(result.getMatchScore())
                    .rankNumber(result.getRankNumber())
                    .shortlistRecommendation(result.getShortlistRecommendation())
                    .shortlistStatus(result.getShortlistStatus())
                    .isShortlisted(result.getIsShortlisted())
                    .manualOverride(result.getManualOverride())
                    .engineUsed(result.getEngineUsed())
                    .shortlistReason(result.getShortlistReason())
                    .matchedSkills(readJsonList(result.getMatchedSkills()))
                    .missingSkills(readJsonList(result.getMissingSkills()))
                    .experienceMatch(result.getExperienceMatch())
                    .educationMatch(result.getEducationMatch())
                    .strengths(readJsonList(result.getStrengths()))
                    .gaps(readJsonList(result.getGaps()))
                    .justification(result.getJustification())
                    .screenedAt(result.getScreenedAt());
        }

        return builder.build();
    }

    private String writeJson(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj != null ? obj : Collections.emptyList());
        } catch (JsonProcessingException e) {
            log.error("JSON serialization error: ", e);
            return "[]";
        }
    }

    private List<String> readJsonList(String json) {
        if (json == null || json.trim().isEmpty()) return Collections.emptyList();
        try {
            return objectMapper.readValue(json, new TypeReference<List<String>>() {});
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
