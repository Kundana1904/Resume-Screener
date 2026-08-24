package com.smart.screener.dto;

import java.time.LocalDateTime;
import java.util.List;

public class JobResponseDto {
    private Long id;
    private String title;
    private String description;
    private List<String> requiredSkills;
    private Integer minimumExperience;
    private LocalDateTime createdAt;
    private Integer totalCandidates;
    private Integer shortlistedCandidates;

    public JobResponseDto() {}

    public JobResponseDto(Long id, String title, String description, List<String> requiredSkills,
                          Integer minimumExperience, LocalDateTime createdAt, Integer totalCandidates, Integer shortlistedCandidates) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requiredSkills = requiredSkills;
        this.minimumExperience = minimumExperience;
        this.createdAt = createdAt;
        this.totalCandidates = totalCandidates;
        this.shortlistedCandidates = shortlistedCandidates;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String title;
        private String description;
        private List<String> requiredSkills;
        private Integer minimumExperience;
        private LocalDateTime createdAt;
        private Integer totalCandidates;
        private Integer shortlistedCandidates;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder requiredSkills(List<String> requiredSkills) { this.requiredSkills = requiredSkills; return this; }
        public Builder minimumExperience(Integer minimumExperience) { this.minimumExperience = minimumExperience; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder totalCandidates(Integer totalCandidates) { this.totalCandidates = totalCandidates; return this; }
        public Builder shortlistedCandidates(Integer shortlistedCandidates) { this.shortlistedCandidates = shortlistedCandidates; return this; }
        public JobResponseDto build() { return new JobResponseDto(id, title, description, requiredSkills, minimumExperience, createdAt, totalCandidates, shortlistedCandidates); }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<String> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<String> requiredSkills) { this.requiredSkills = requiredSkills; }
    public Integer getMinimumExperience() { return minimumExperience; }
    public void setMinimumExperience(Integer minimumExperience) { this.minimumExperience = minimumExperience; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Integer getTotalCandidates() { return totalCandidates; }
    public void setTotalCandidates(Integer totalCandidates) { this.totalCandidates = totalCandidates; }
    public Integer getShortlistedCandidates() { return shortlistedCandidates; }
    public void setShortlistedCandidates(Integer shortlistedCandidates) { this.shortlistedCandidates = shortlistedCandidates; }
}
