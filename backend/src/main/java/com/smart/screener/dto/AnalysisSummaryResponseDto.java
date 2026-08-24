package com.smart.screener.dto;

import java.util.List;

public class AnalysisSummaryResponseDto {
    private Long jobId;
    private String jobTitle;
    private Integer totalCandidates;
    private Integer shortlistedCount;
    private Integer averageMatchScore;
    private String topCandidateName;
    private Integer topCandidateScore;
    private List<ScreeningResultDto> results;

    public AnalysisSummaryResponseDto() {}

    public AnalysisSummaryResponseDto(Long jobId, String jobTitle, Integer totalCandidates, Integer shortlistedCount,
                                      Integer averageMatchScore, String topCandidateName, Integer topCandidateScore, List<ScreeningResultDto> results) {
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.totalCandidates = totalCandidates;
        this.shortlistedCount = shortlistedCount;
        this.averageMatchScore = averageMatchScore;
        this.topCandidateName = topCandidateName;
        this.topCandidateScore = topCandidateScore;
        this.results = results;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long jobId;
        private String jobTitle;
        private Integer totalCandidates;
        private Integer shortlistedCount;
        private Integer averageMatchScore;
        private String topCandidateName;
        private Integer topCandidateScore;
        private List<ScreeningResultDto> results;

        public Builder jobId(Long jobId) { this.jobId = jobId; return this; }
        public Builder jobTitle(String jobTitle) { this.jobTitle = jobTitle; return this; }
        public Builder totalCandidates(Integer totalCandidates) { this.totalCandidates = totalCandidates; return this; }
        public Builder shortlistedCount(Integer shortlistedCount) { this.shortlistedCount = shortlistedCount; return this; }
        public Builder averageMatchScore(Integer averageMatchScore) { this.averageMatchScore = averageMatchScore; return this; }
        public Builder topCandidateName(String topCandidateName) { this.topCandidateName = topCandidateName; return this; }
        public Builder topCandidateScore(Integer topCandidateScore) { this.topCandidateScore = topCandidateScore; return this; }
        public Builder results(List<ScreeningResultDto> results) { this.results = results; return this; }

        public AnalysisSummaryResponseDto build() {
            return new AnalysisSummaryResponseDto(jobId, jobTitle, totalCandidates, shortlistedCount, averageMatchScore, topCandidateName, topCandidateScore, results);
        }
    }

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public Integer getTotalCandidates() { return totalCandidates; }
    public void setTotalCandidates(Integer totalCandidates) { this.totalCandidates = totalCandidates; }
    public Integer getShortlistedCount() { return shortlistedCount; }
    public void setShortlistedCount(Integer shortlistedCount) { this.shortlistedCount = shortlistedCount; }
    public Integer getAverageMatchScore() { return averageMatchScore; }
    public void setAverageMatchScore(Integer averageMatchScore) { this.averageMatchScore = averageMatchScore; }
    public String getTopCandidateName() { return topCandidateName; }
    public void setTopCandidateName(String topCandidateName) { this.topCandidateName = topCandidateName; }
    public Integer getTopCandidateScore() { return topCandidateScore; }
    public void setTopCandidateScore(Integer topCandidateScore) { this.topCandidateScore = topCandidateScore; }
    public List<ScreeningResultDto> getResults() { return results; }
    public void setResults(List<ScreeningResultDto> results) { this.results = results; }
}
