package com.smart.screener.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CandidateDetailDto {
    private Long candidateResumeId;
    private Long jobId;
    private String jobTitle;
    private String candidateName;
    private String email;
    private String phone;
    private String fileName;
    private LocalDateTime uploadedAt;

    private List<String> extractedSkills;
    private List<String> extractedExperience;
    private List<String> extractedEducation;
    private String rawResumeText;

    private List<String> jobRequiredSkills;
    private Integer jobMinimumExperience;
    private String jobDescriptionText;

    private Long screeningResultId;
    private Integer matchScore;
    private Integer rankNumber;
    private String shortlistRecommendation;
    private String shortlistStatus;
    private Boolean isShortlisted;
    private Boolean manualOverride;
    private String engineUsed;
    private String shortlistReason;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private String experienceMatch;
    private String educationMatch;
    private List<String> strengths;
    private List<String> gaps;
    private String justification;
    private LocalDateTime screenedAt;

    public CandidateDetailDto() {}

    public CandidateDetailDto(Long candidateResumeId, Long jobId, String jobTitle, String candidateName, String email,
                              String phone, String fileName, LocalDateTime uploadedAt, List<String> extractedSkills,
                              List<String> extractedExperience, List<String> extractedEducation, String rawResumeText,
                              List<String> jobRequiredSkills, Integer jobMinimumExperience, String jobDescriptionText,
                              Long screeningResultId, Integer matchScore, Integer rankNumber, String shortlistRecommendation,
                              String shortlistStatus, Boolean isShortlisted, Boolean manualOverride, String engineUsed, String shortlistReason,
                              List<String> matchedSkills, List<String> missingSkills, String experienceMatch,
                              String educationMatch, List<String> strengths, List<String> gaps, String justification,
                              LocalDateTime screenedAt) {
        this.candidateResumeId = candidateResumeId;
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.candidateName = candidateName;
        this.email = email;
        this.phone = phone;
        this.fileName = fileName;
        this.uploadedAt = uploadedAt;
        this.extractedSkills = extractedSkills;
        this.extractedExperience = extractedExperience;
        this.extractedEducation = extractedEducation;
        this.rawResumeText = rawResumeText;
        this.jobRequiredSkills = jobRequiredSkills;
        this.jobMinimumExperience = jobMinimumExperience;
        this.jobDescriptionText = jobDescriptionText;
        this.screeningResultId = screeningResultId;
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

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long candidateResumeId;
        private Long jobId;
        private String jobTitle;
        private String candidateName;
        private String email;
        private String phone;
        private String fileName;
        private LocalDateTime uploadedAt;
        private List<String> extractedSkills;
        private List<String> extractedExperience;
        private List<String> extractedEducation;
        private String rawResumeText;
        private List<String> jobRequiredSkills;
        private Integer jobMinimumExperience;
        private String jobDescriptionText;
        private Long screeningResultId;
        private Integer matchScore;
        private Integer rankNumber;
        private String shortlistRecommendation;
        private String shortlistStatus;
        private Boolean isShortlisted;
        private Boolean manualOverride;
        private String engineUsed;
        private String shortlistReason;
        private List<String> matchedSkills;
        private List<String> missingSkills;
        private String experienceMatch;
        private String educationMatch;
        private List<String> strengths;
        private List<String> gaps;
        private String justification;
        private LocalDateTime screenedAt;

        public Builder candidateResumeId(Long candidateResumeId) { this.candidateResumeId = candidateResumeId; return this; }
        public Builder jobId(Long jobId) { this.jobId = jobId; return this; }
        public Builder jobTitle(String jobTitle) { this.jobTitle = jobTitle; return this; }
        public Builder candidateName(String candidateName) { this.candidateName = candidateName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder fileName(String fileName) { this.fileName = fileName; return this; }
        public Builder uploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; return this; }
        public Builder extractedSkills(List<String> extractedSkills) { this.extractedSkills = extractedSkills; return this; }
        public Builder extractedExperience(List<String> extractedExperience) { this.extractedExperience = extractedExperience; return this; }
        public Builder extractedEducation(List<String> extractedEducation) { this.extractedEducation = extractedEducation; return this; }
        public Builder rawResumeText(String rawResumeText) { this.rawResumeText = rawResumeText; return this; }
        public Builder jobRequiredSkills(List<String> jobRequiredSkills) { this.jobRequiredSkills = jobRequiredSkills; return this; }
        public Builder jobMinimumExperience(Integer jobMinimumExperience) { this.jobMinimumExperience = jobMinimumExperience; return this; }
        public Builder jobDescriptionText(String jobDescriptionText) { this.jobDescriptionText = jobDescriptionText; return this; }
        public Builder screeningResultId(Long screeningResultId) { this.screeningResultId = screeningResultId; return this; }
        public Builder matchScore(Integer matchScore) { this.matchScore = matchScore; return this; }
        public Builder rankNumber(Integer rankNumber) { this.rankNumber = rankNumber; return this; }
        public Builder shortlistRecommendation(String shortlistRecommendation) { this.shortlistRecommendation = shortlistRecommendation; return this; }
        public Builder shortlistStatus(String shortlistStatus) { this.shortlistStatus = shortlistStatus; return this; }
        public Builder isShortlisted(Boolean isShortlisted) { this.isShortlisted = isShortlisted; return this; }
        public Builder manualOverride(Boolean manualOverride) { this.manualOverride = manualOverride; return this; }
        public Builder engineUsed(String engineUsed) { this.engineUsed = engineUsed; return this; }
        public Builder shortlistReason(String shortlistReason) { this.shortlistReason = shortlistReason; return this; }
        public Builder matchedSkills(List<String> matchedSkills) { this.matchedSkills = matchedSkills; return this; }
        public Builder missingSkills(List<String> missingSkills) { this.missingSkills = missingSkills; return this; }
        public Builder experienceMatch(String experienceMatch) { this.experienceMatch = experienceMatch; return this; }
        public Builder educationMatch(String educationMatch) { this.educationMatch = educationMatch; return this; }
        public Builder strengths(List<String> strengths) { this.strengths = strengths; return this; }
        public Builder gaps(List<String> gaps) { this.gaps = gaps; return this; }
        public Builder justification(String justification) { this.justification = justification; return this; }
        public Builder screenedAt(LocalDateTime screenedAt) { this.screenedAt = screenedAt; return this; }

        public CandidateDetailDto build() {
            return new CandidateDetailDto(candidateResumeId, jobId, jobTitle, candidateName, email, phone, fileName, uploadedAt,
                    extractedSkills, extractedExperience, extractedEducation, rawResumeText, jobRequiredSkills, jobMinimumExperience,
                    jobDescriptionText, screeningResultId, matchScore, rankNumber, shortlistRecommendation, shortlistStatus,
                    isShortlisted, manualOverride, engineUsed, shortlistReason, matchedSkills, missingSkills, experienceMatch, educationMatch,
                    strengths, gaps, justification, screenedAt);
        }
    }

    public Long getCandidateResumeId() { return candidateResumeId; }
    public void setCandidateResumeId(Long candidateResumeId) { this.candidateResumeId = candidateResumeId; }
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }
    public List<String> getExtractedSkills() { return extractedSkills; }
    public void setExtractedSkills(List<String> extractedSkills) { this.extractedSkills = extractedSkills; }
    public List<String> getExtractedExperience() { return extractedExperience; }
    public void setExtractedExperience(List<String> extractedExperience) { this.extractedExperience = extractedExperience; }
    public List<String> getExtractedEducation() { return extractedEducation; }
    public void setExtractedEducation(List<String> extractedEducation) { this.extractedEducation = extractedEducation; }
    public String getRawResumeText() { return rawResumeText; }
    public void setRawResumeText(String rawResumeText) { this.rawResumeText = rawResumeText; }
    public List<String> getJobRequiredSkills() { return jobRequiredSkills; }
    public void setJobRequiredSkills(List<String> jobRequiredSkills) { this.jobRequiredSkills = jobRequiredSkills; }
    public Integer getJobMinimumExperience() { return jobMinimumExperience; }
    public void setJobMinimumExperience(Integer jobMinimumExperience) { this.jobMinimumExperience = jobMinimumExperience; }
    public String getJobDescriptionText() { return jobDescriptionText; }
    public void setJobDescriptionText(String jobDescriptionText) { this.jobDescriptionText = jobDescriptionText; }
    public Long getScreeningResultId() { return screeningResultId; }
    public void setScreeningResultId(Long screeningResultId) { this.screeningResultId = screeningResultId; }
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
    public List<String> getMatchedSkills() { return matchedSkills; }
    public void setMatchedSkills(List<String> matchedSkills) { this.matchedSkills = matchedSkills; }
    public List<String> getMissingSkills() { return missingSkills; }
    public void setMissingSkills(List<String> missingSkills) { this.missingSkills = missingSkills; }
    public String getExperienceMatch() { return experienceMatch; }
    public void setExperienceMatch(String experienceMatch) { this.experienceMatch = experienceMatch; }
    public String getEducationMatch() { return educationMatch; }
    public void setEducationMatch(String educationMatch) { this.educationMatch = educationMatch; }
    public List<String> getStrengths() { return strengths; }
    public void setStrengths(List<String> strengths) { this.strengths = strengths; }
    public List<String> getGaps() { return gaps; }
    public void setGaps(List<String> gaps) { this.gaps = gaps; }
    public String getJustification() { return justification; }
    public void setJustification(String justification) { this.justification = justification; }
    public LocalDateTime getScreenedAt() { return screenedAt; }
    public void setScreenedAt(LocalDateTime screenedAt) { this.screenedAt = screenedAt; }
}
