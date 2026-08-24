-- ==========================================================
-- AI Resume Analyzer - Database Schema
-- Compatible with MySQL 8.x and H2 (MySQL Mode)
-- ==========================================================

DROP TABLE IF EXISTS screening_results;
DROP TABLE IF EXISTS candidate_resumes;
DROP TABLE IF EXISTS job_descriptions;

CREATE TABLE job_descriptions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    required_skills VARCHAR(1000),
    minimum_experience INT DEFAULT 2,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE candidate_resumes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    candidate_name VARCHAR(255),
    email VARCHAR(255),
    phone VARCHAR(50),
    raw_text TEXT,
    extracted_skills TEXT,
    extracted_experience TEXT,
    extracted_education TEXT,
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_candidate_job FOREIGN KEY (job_id) REFERENCES job_descriptions(id) ON DELETE CASCADE
);

CREATE TABLE screening_results (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_id BIGINT NOT NULL,
    candidate_resume_id BIGINT NOT NULL,
    candidate_name VARCHAR(255),
    file_name VARCHAR(255),
    match_score INT NOT NULL,
    rank_number INT,
    shortlist_recommendation VARCHAR(50),
    shortlist_status VARCHAR(50),
    is_shortlisted BOOLEAN DEFAULT FALSE,
    manual_override BOOLEAN DEFAULT FALSE,
    shortlist_reason TEXT,
    matched_skills TEXT,
    missing_skills TEXT,
    experience_match TEXT,
    education_match TEXT,
    strengths TEXT,
    gaps TEXT,
    justification TEXT,
    screened_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_result_job FOREIGN KEY (job_id) REFERENCES job_descriptions(id) ON DELETE CASCADE,
    CONSTRAINT fk_result_candidate FOREIGN KEY (candidate_resume_id) REFERENCES candidate_resumes(id) ON DELETE CASCADE
);

CREATE INDEX idx_screening_job_score ON screening_results(job_id, match_score DESC);
CREATE INDEX idx_candidate_job ON candidate_resumes(job_id);
