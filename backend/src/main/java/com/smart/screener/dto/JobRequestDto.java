package com.smart.screener.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class JobRequestDto {

    @NotBlank(message = "Job title is required")
    private String title;

    @NotBlank(message = "Job description is required")
    private String description;

    private List<String> requiredSkills;
    private Integer minimumExperience;

    public JobRequestDto() {}

    public JobRequestDto(String title, String description, List<String> requiredSkills, Integer minimumExperience) {
        this.title = title;
        this.description = description;
        this.requiredSkills = requiredSkills;
        this.minimumExperience = minimumExperience;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String title;
        private String description;
        private List<String> requiredSkills;
        private Integer minimumExperience;

        public Builder title(String title) { this.title = title; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder requiredSkills(List<String> requiredSkills) { this.requiredSkills = requiredSkills; return this; }
        public Builder minimumExperience(Integer minimumExperience) { this.minimumExperience = minimumExperience; return this; }
        public JobRequestDto build() { return new JobRequestDto(title, description, requiredSkills, minimumExperience); }
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<String> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<String> requiredSkills) { this.requiredSkills = requiredSkills; }
    public Integer getMinimumExperience() { return minimumExperience; }
    public void setMinimumExperience(Integer minimumExperience) { this.minimumExperience = minimumExperience; }
}
