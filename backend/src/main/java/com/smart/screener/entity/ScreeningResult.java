package com.smart.screener.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "screening_results")
public class ScreeningResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_id", nullable = false)
    private Long jobId;

    @Column(name = "candidate_resume_id", nullable = false)
    private Long candidateResumeId;

    @Column(length = 255)
    private String candidateName;

    @Column(length = 255)
    private String fileName;

    @Column(nullable = false)
    private Integer matchScore;

    private Integer rankNumber;

    @Column(length = 50)
    private String shortlistRecommendation;

    @Column(length = 50)
    private String shortlistStatus;

    private Boolean isShortlisted;

    private Boolean manualOverride;

    @Column(length = 100)
    private String engineUsed;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String shortlistReason;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String matchedSkills;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String missingSkills;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String experienceMatch;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String educationMatch;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String strengths;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String gaps;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String justification;

    @Column(nullable = false)
    private LocalDateTime screenedAt;

    public ScreeningResult() {}

    public ScreeningResult(Long id, Long jobId, Long candidateResumeId, String candidateName, String fileName,
                           Integer matchScore, Integer rankNumber, String shortlistRecommendation, String shortlistStatus,
                           Boolean isShortlisted, Boolean manualOverride, String engineUsed, String shortlistReason, String matchedSkills,
                           String missingSkills, String experienceMatch, String educationMatch, String strengths, String gaps,
                           String justification, LocalDateTime screenedAt) {
        this.id = id;
        this.jobId = jobId;
        this.candidateResumeId = candidateResumeId;
        this.candidateName = candidateName;
        this.fileName = fileName;
        this.matchScore = matchScore;
        this.rankNumber = rankNumber;
        this.shortlistRecommendation = shortlistRecommendation;
        this.shortlistStatus = shortlistStatus;
        this.isShortlisted = isShortlisted;
        this.manualOverride = manualOverride;
        this.engineUsed = engineUsed;
        this.shortlistReason = shortlistReason;
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
        this.experienceMatch = experienceMatch;
        this.educationMatch = educationMatch;
        this.strengths = strengths;
        this.gaps = gaps;
        this.justification = justification;
        this.screenedAt = screenedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (screenedAt == null) {
            screenedAt = LocalDateTime.now();
        }
        if (manualOverride == null) {
            manualOverride = false;
        }
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Long jobId;
        private Long candidateResumeId;
        private String candidateName;
        private String fileName;
        private Integer matchScore;
        private Integer rankNumber;
        private String shortlistRecommendation;
        private String shortlistStatus;
        private Boolean isShortlisted;
        private Boolean manualOverride;
        private String engineUsed;
        private String shortlistReason;
        private String matchedSkills;
        private String missingSkills;
        private String experienceMatch;
        private String educationMatch;
        private String strengths;
        private String gaps;
        private String justification;
        private LocalDateTime screenedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder jobId(Long jobId) { this.jobId = jobId; return this; }
        public Builder candidateResumeId(Long candidateResumeId) { this.candidateResumeId = candidateResumeId; return this; }
        public Builder candidateName(String candidateName) { this.candidateName = candidateName; return this; }
        public Builder fileName(String fileName) { this.fileName = fileName; return this; }
        public Builder matchScore(Integer matchScore) { this.matchScore = matchScore; return this; }
        public Builder rankNumber(Integer rankNumber) { this.rankNumber = rankNumber; return this; }
        public Builder shortlistRecommendation(String shortlistRecommendation) { this.shortlistRecommendation = shortlistRecommendation; return this; }
        public Builder shortlistStatus(String shortlistStatus) { this.shortlistStatus = shortlistStatus; return this; }
        public Builder isShortlisted(Boolean isShortlisted) { this.isShortlisted = isShortlisted; return this; }
        public Builder manualOverride(Boolean manualOverride) { this.manualOverride = manualOverride; return this; }
        public Builder engineUsed(String engineUsed) { this.engineUsed = engineUsed; return this; }
        public Builder shortlistReason(String shortlistReason) { this.shortlistReason = shortlistReason; return this; }
        public Builder matchedSkills(String matchedSkills) { this.matchedSkills = matchedSkills; return this; }
        public Builder missingSkills(String missingSkills) { this.missingSkills = missingSkills; return this; }
        public Builder experienceMatch(String experienceMatch) { this.experienceMatch = experienceMatch; return this; }
        public Builder educationMatch(String educationMatch) { this.educationMatch = educationMatch; return this; }
        public Builder strengths(String strengths) { this.strengths = strengths; return this; }
        public Builder gaps(String gaps) { this.gaps = gaps; return this; }
        public Builder justification(String justification) { this.justification = justification; return this; }
        public Builder screenedAt(LocalDateTime screenedAt) { this.screenedAt = screenedAt; return this; }

        public ScreeningResult build() {
            return new ScreeningResult(id, jobId, candidateResumeId, candidateName, fileName, matchScore, rankNumber,
                    shortlistRecommendation, shortlistStatus, isShortlisted, manualOverride, engineUsed, shortlistReason, matchedSkills,
                    missingSkills, experienceMatch, educationMatch, strengths, gaps, justification, screenedAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public Long getCandidateResumeId() { return candidateResumeId; }
    public void setCandidateResumeId(Long candidateResumeId) { this.candidateResumeId = candidateResumeId; }
    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public Integer getMatchScore() { return matchScore; }
    public void setMatchScore(Integer matchScore) { this.matchScore = matchScore; }
    public Integer getRankNumber() { return rankNumber; }
    public void setRankNumber(Integer rankNumber) { this.rankNumber = rankNumber; }
    public String getShortlistRecommendation() { return shortlistRecommendation; }
    public void setShortlistRecommendation(String shortlistRecommendation) { this.shortlistRecommendation = shortlistRecommendation; }
    public String getShortlistStatus() { return shortlistStatus; }
    public void setShortlistStatus(String shortlistStatus) { this.shortlistStatus = shortlistStatus; }
    public Boolean getIsShortlisted() { return isShortlisted; }
    public void setIsShortlisted(Boolean isShortlisted) { this.isShortlisted = isShortlisted; }
    public Boolean getManualOverride() { return manualOverride; }
    public void setManualOverride(Boolean manualOverride) { this.manualOverride = manualOverride; }
    public String getEngineUsed() { return engineUsed; }
    public void setEngineUsed(String engineUsed) { this.engineUsed = engineUsed; }
    public String getShortlistReason() { return shortlistReason; }
    public void setShortlistReason(String shortlistReason) { this.shortlistReason = shortlistReason; }
    public String getMatchedSkills() { return matchedSkills; }
    public void setMatchedSkills(String matchedSkills) { this.matchedSkills = matchedSkills; }
    public String getMissingSkills() { return missingSkills; }
    public void setMissingSkills(String missingSkills) { this.missingSkills = missingSkills; }
    public String getExperienceMatch() { return experienceMatch; }
    public void setExperienceMatch(String experienceMatch) { this.experienceMatch = experienceMatch; }
    public String getEducationMatch() { return educationMatch; }
    public void setEducationMatch(String educationMatch) { this.educationMatch = educationMatch; }
    public String getStrengths() { return strengths; }
    public void setStrengths(String strengths) { this.strengths = strengths; }
    public String getGaps() { return gaps; }
    public void setGaps(String gaps) { this.gaps = gaps; }
    public String getJustification() { return justification; }
    public void setJustification(String justification) { this.justification = justification; }
    public LocalDateTime getScreenedAt() { return screenedAt; }
    public void setScreenedAt(LocalDateTime screenedAt) { this.screenedAt = screenedAt; }
}
