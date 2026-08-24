package com.smart.screener.dto;

import java.util.List;

public class CandidateExtractDto {
    private String candidateName;
    private String email;
    private String phone;
    private List<String> skills;
    private List<String> experience;
    private List<String> education;
    private String rawText;

    public CandidateExtractDto() {}

    public CandidateExtractDto(String candidateName, String email, String phone, List<String> skills,
                               List<String> experience, List<String> education, String rawText) {
        this.candidateName = candidateName;
        this.email = email;
        this.phone = phone;
        this.skills = skills;
        this.experience = experience;
        this.education = education;
        this.rawText = rawText;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String candidateName;
        private String email;
        private String phone;
        private List<String> skills;
        private List<String> experience;
        private List<String> education;
        private String rawText;

        public Builder candidateName(String candidateName) { this.candidateName = candidateName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder skills(List<String> skills) { this.skills = skills; return this; }
        public Builder experience(List<String> experience) { this.experience = experience; return this; }
        public Builder education(List<String> education) { this.education = education; return this; }
        public Builder rawText(String rawText) { this.rawText = rawText; return this; }
        public CandidateExtractDto build() { return new CandidateExtractDto(candidateName, email, phone, skills, experience, education, rawText); }
    }

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
    public List<String> getExperience() { return experience; }
    public void setExperience(List<String> experience) { this.experience = experience; }
    public List<String> getEducation() { return education; }
    public void setEducation(List<String> education) { this.education = education; }
    public String getRawText() { return rawText; }
    public void setRawText(String rawText) { this.rawText = rawText; }
}
