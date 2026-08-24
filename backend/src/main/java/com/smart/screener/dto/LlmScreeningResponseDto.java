package com.smart.screener.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LlmScreeningResponseDto {
    private Integer matchScore;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private String experienceMatch;
    private String educationMatch;
    private List<String> strengths;
    private List<String> gaps;
    private String justification;
    private String shortlistRecommendation;
    private String shortlistReason;
    private String engineUsed;

    public LlmScreeningResponseDto() {}

    public LlmScreeningResponseDto(Integer matchScore, List<String> matchedSkills, List<String> missingSkills,
                                   String experienceMatch, String educationMatch, List<String> strengths,
                                   List<String> gaps, String justification, String shortlistRecommendation,
                                   String shortlistReason, String engineUsed) {
        this.matchScore = matchScore;
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
        this.experienceMatch = experienceMatch;
        this.educationMatch = educationMatch;
        this.strengths = strengths;
        this.gaps = gaps;
        this.justification = justification;
        this.shortlistRecommendation = shortlistRecommendation;
        this.shortlistReason = shortlistReason;
        this.engineUsed = engineUsed;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Integer matchScore;
        private List<String> matchedSkills;
        private List<String> missingSkills;
        private String experienceMatch;
        private String educationMatch;
        private List<String> strengths;
        private List<String> gaps;
        private String justification;
        private String shortlistRecommendation;
        private String shortlistReason;
        private String engineUsed;

        public Builder matchScore(Integer matchScore) { this.matchScore = matchScore; return this; }
        public Builder matchedSkills(List<String> matchedSkills) { this.matchedSkills = matchedSkills; return this; }
        public Builder missingSkills(List<String> missingSkills) { this.missingSkills = missingSkills; return this; }
        public Builder experienceMatch(String experienceMatch) { this.experienceMatch = experienceMatch; return this; }
        public Builder educationMatch(String educationMatch) { this.educationMatch = educationMatch; return this; }
        public Builder strengths(List<String> strengths) { this.strengths = strengths; return this; }
        public Builder gaps(List<String> gaps) { this.gaps = gaps; return this; }
        public Builder justification(String justification) { this.justification = justification; return this; }
        public Builder shortlistRecommendation(String shortlistRecommendation) { this.shortlistRecommendation = shortlistRecommendation; return this; }
        public Builder shortlistReason(String shortlistReason) { this.shortlistReason = shortlistReason; return this; }
        public Builder engineUsed(String engineUsed) { this.engineUsed = engineUsed; return this; }

        public LlmScreeningResponseDto build() {
            return new LlmScreeningResponseDto(matchScore, matchedSkills, missingSkills, experienceMatch, educationMatch, strengths, gaps, justification, shortlistRecommendation, shortlistReason, engineUsed);
        }
    }

    public Integer getMatchScore() { return matchScore; }
    public void setMatchScore(Integer matchScore) { this.matchScore = matchScore; }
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
    public String getShortlistRecommendation() { return shortlistRecommendation; }
    public void setShortlistRecommendation(String shortlistRecommendation) { this.shortlistRecommendation = shortlistRecommendation; }
    public String getShortlistReason() { return shortlistReason; }
    public void setShortlistReason(String shortlistReason) { this.shortlistReason = shortlistReason; }
    public String getEngineUsed() { return engineUsed; }
    public void setEngineUsed(String engineUsed) { this.engineUsed = engineUsed; }
}
