-- ==========================================================
-- AI Resume Analyzer - Seed Data (Optional baseline)
-- ==========================================================

INSERT INTO job_descriptions (id, title, description, required_skills, minimum_experience, created_at)
VALUES (
    1,
    'Senior Full Stack Java & React Engineer',
    'We are seeking an experienced Full Stack Engineer to lead modern microservice architecture and responsive React frontend applications. The ideal candidate has deep expertise in Spring Boot, REST APIs, React, TypeScript, Docker, SQL, and AWS cloud environments.',
    'Java, Spring Boot, React, TypeScript, REST API, SQL, Docker, AWS',
    4,
    CURRENT_TIMESTAMP
);
