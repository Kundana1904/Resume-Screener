package com.smart.screener.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "candidate_resumes")
public class CandidateResume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_id", nullable = false)
    private Long jobId;

    @Column(nullable = false, length = 255)
    private String fileName;

    @Column(length = 255)
    private String candidateName;

    @Column(length = 255)
    private String email;

    @Column(length = 50)
    private String phone;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String rawText;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String extractedSkills;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String extractedExperience;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String extractedEducation;

    @Column(nullable = false, updatable = false)
    private LocalDateTime uploadedAt;

    public CandidateResume() {}

    public CandidateResume(Long id, Long jobId, String fileName, String candidateName, String email, String phone,
                           String rawText, String extractedSkills, String extractedExperience, String extractedEducation, LocalDateTime uploadedAt) {
        this.id = id;
        this.jobId = jobId;
        this.fileName = fileName;
        this.candidateName = candidateName;
        this.email = email;
        this.phone = phone;
        this.rawText = rawText;
        this.extractedSkills = extractedSkills;
        this.extractedExperience = extractedExperience;
        this.extractedEducation = extractedEducation;
        this.uploadedAt = uploadedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (uploadedAt == null) {
            uploadedAt = LocalDateTime.now();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Long jobId;
        private String fileName;
        private String candidateName;
        private String email;
        private String phone;
        private String rawText;
        private String extractedSkills;
        private String extractedExperience;
        private String extractedEducation;
        private LocalDateTime uploadedAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder jobId(Long jobId) { this.jobId = jobId; return this; }
        public Builder fileName(String fileName) { this.fileName = fileName; return this; }
        public Builder candidateName(String candidateName) { this.candidateName = candidateName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder rawText(String rawText) { this.rawText = rawText; return this; }
        public Builder extractedSkills(String extractedSkills) { this.extractedSkills = extractedSkills; return this; }
        public Builder extractedExperience(String extractedExperience) { this.extractedExperience = extractedExperience; return this; }
        public Builder extractedEducation(String extractedEducation) { this.extractedEducation = extractedEducation; return this; }
        public Builder uploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; return this; }

        public CandidateResume build() {
            return new CandidateResume(id, jobId, fileName, candidateName, email, phone, rawText, extractedSkills, extractedExperience, extractedEducation, uploadedAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getRawText() { return rawText; }
    public void setRawText(String rawText) { this.rawText = rawText; }
    public String getExtractedSkills() { return extractedSkills; }
    public void setExtractedSkills(String extractedSkills) { this.extractedSkills = extractedSkills; }
    public String getExtractedExperience() { return extractedExperience; }
    public void setExtractedExperience(String extractedExperience) { this.extractedExperience = extractedExperience; }
    public String getExtractedEducation() { return extractedEducation; }
    public void setExtractedEducation(String extractedEducation) { this.extractedEducation = extractedEducation; }
    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }
}
