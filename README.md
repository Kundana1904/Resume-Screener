# AI Resume Analyzer

> **An AI-powered recruitment assistant and semantic resume screening platform that parses resumes, evaluates candidate skills and experience against job descriptions, computes match scores, identifies skill gaps, and ranks candidates for recruiter shortlisting.**

---

## 📌 Project Overview

**AI Resume Analyzer** is an intelligent candidate evaluation and resume screening application built to streamline modern technical hiring. Recruiter workloads often involve sifting through hundreds of resumes across multiple formats. AI Resume Analyzer automates candidate information extraction, compares candidate qualifications semantically against target job descriptions, computes composite match scores, highlights matched vs. missing skills, provides actionable recruiter reasoning, and automates candidate ranking with 1-click shortlist controls.

---

## 🎯 Problem Statement

Traditional keyword-based Applicant Tracking Systems (ATS) suffer from critical limitations:
- **Keyword Rigidity**: Candidates with equivalent synonyms (e.g., `PostgreSQL` vs `Relational Database`, `React.js` vs `React`) may be erroneously filtered out.
- **Lack of Holistic Context**: Pure keyword counts ignore candidate seniority, hands-on experience duration, and degree relevance.
- **Manual Screening Fatigue**: Reviewing extensive multi-page resumes across PDF and text formats is time-consuming and error-prone.

**AI Resume Analyzer** solves these challenges by combining document parsing (Apache PDFBox), generative AI semantic analysis (Google Gemini), a high-fidelity local semantic fallback engine, and an interactive recruiter dashboard.

---

## 🚀 Objectives

1. **Automated Multi-Format Ingestion**: Ingest multi-page resumes in PDF, TXT, and Markdown formats.
2. **Entity & Section Extraction**: Automatically extract candidate names, contact details (email, phone), technical skills, work history, and academic qualifications.
3. **Semantic Matching**: Evaluate candidate competencies against target job requirements beyond keyword matching.
4. **Transparent Scoring & Recommendations**: Assign a 0–100 match score with intuitive recommendation tiers (*Excellent Match*, *Good Match*, *Needs Improvement*).
5. **Skill Gap Analysis**: Provide immediate visibility into matched skills and missing domain requirements.
6. **Recruiter Workflow & Shortlisting**: Enable sorting, filtering, manual shortlist overrides, and CSV export for downstream recruitment stages.

---

## ✨ Key Features

- 📑 **Batch Multi-Resume Upload**: Drag-and-drop or select multiple resumes (PDF, TXT, MD) up to 15MB each.
- 🎯 **Target Job Formulation & Presets**: Define custom Job Descriptions or select built-in engineering presets (Full Stack, Frontend, Backend, AI/ML).
- 🧠 **Dual-Engine AI Screening**:
  - **Google Gemini LLM Integration**: Generative semantic evaluation with structured JSON responses.
  - **Built-in Semantic Fallback Engine**: High-fidelity local rule and synonym engine when no API key is provided or during offline operation.
- 📊 **Match Recommendation Tiers**:
  - **80–100**: *Excellent Match* (Emerald Tier)
  - **60–79**: *Good Match* (Amber Tier)
  - **Below 60**: *Needs Improvement* (Rose Tier)
- 🔍 **Skill Gap & Fit Analysis**: Side-by-side breakdown of matched competencies and missing requirements.
- 🏆 **Ranked Leaderboard**: Real-time sorting by match score with shortlist status indicators.
- 👤 **Detailed Candidate Modal**: Complete breakdown of candidate profile, work experience records, education assessments, strengths, growth areas, and raw extracted text.
- ⚡ **1-Click Quick Demo**: Instantly preload a sample job description and 4 ranked candidate profiles for immediate demonstration.
- 📥 **CSV Export**: Export all screening results, scores, recommendation tiers, skills, and recruiter reasons into standard CSV format.

---

## 🛠️ Technology Stack

| Layer | Technologies |
| :--- | :--- |
| **Frontend** | React 19, Vite 6, Tailwind CSS 4, Lucide Icons, Canvas Confetti |
| **Backend** | Spring Boot 3.2, Java 21, Spring Data JPA, Spring Validation |
| **AI / Semantic Engine** | Google Gemini API (`gemini-1.5-flash` / `gemini-3.6-flash`), Built-in Semantic Fallback |
| **Document Processing** | Apache PDFBox 3.0 (PDF Text Extraction), RegEx Extractors |
| **Database & Persistence** | In-Memory H2 Database (Default), MySQL / PostgreSQL Compatible |
| **API & Documentation** | Springdoc OpenAPI 3 / Swagger UI, RESTful JSON Endpoints |

---

## 🏗️ System Architecture

```
                       +-------------------------------+
                       |   Recruiter Web UI (React)    |
                       +---------------+---------------+
                                       |
                              REST API | JSON / Multipart
                                       v
                       +-------------------------------+
                       |  Spring Boot 3.2 REST Service |
                       +---------------+---------------+
                                       |
         +-----------------------------+-----------------------------+
         |                             |                             |
         v                             v                             v
+------------------+         +--------------------+        +--------------------+
| Document Parsers |         |   AI & Semantic    |        |   H2 / Relational  |
| - Apache PDFBox  |         |   Screening Engine |        |   Data Storage     |
| - TXT / MD Read  |         | - Google Gemini LLM|        | - Job Descriptions |
| - Entity Extract |         | - Semantic Engine  |        | - Candidate Resumes|
+------------------+         +--------------------+        | - Screening Results|
                                                           +--------------------+
```

### 1. Frontend
- Built with React and Vite for sub-second hot reload and modular components.
- Responsive recruiter dashboard with glassmorphism design tokens, metrics headers, step-by-step navigation, and candidate inspection modals.
- Centralized Axios client (`api.js`) communicating with backend REST endpoints.

### 2. Backend
- Layered Spring Boot architecture:
  - **Controllers**: Handle HTTP multipart uploads, job creation, batch analysis triggers, candidate retrieval, and shortlist status updates.
  - **Services & Impls**: Encapsulate document parsing, entity extraction, score calculation, LLM client calls, and database persistence.
  - **Repositories**: Spring Data JPA repositories managing entities: `JobDescription`, `CandidateResume`, and `ScreeningResult`.

### 3. AI / Gemini Integration
- Sends structured prompts requiring JSON responses containing `matchScore`, `matchedSkills`, `missingSkills`, `experienceMatch`, `educationMatch`, `strengths`, `gaps`, and `shortlistRecommendation`.
- Incorporates temperature constraints (0.2) and strict anti-hallucination instructions.
- Automatically falls back to the built-in deterministic semantic engine if the Gemini API key is unset or unavailable.

### 4. Resume Processing
- **Apache PDFBox** extracts multi-page textual content from PDF files.
- **Regex & Pattern Extractors** extract candidate names, email addresses, phone numbers, skill tokens, work history bullet points, and education degrees.

### 5. Candidate Scoring
- Composite score (0–100) factoring in:
  - Technical skill overlap and semantic synonym matches (55% weighting)
  - Work experience duration and project alignment (30% weighting)
  - Academic qualification and degree relevance (15% weighting)

### 6. Skill Gap Analysis
- Computes target skills specified in the Job Description versus candidate profile skills.
- Categorizes identified competencies into `Matched Skills` and `Missing Skills / Skill Gaps`.

### 7. Shortlisting & Ranking
- Automatically sorts candidates in descending order of match score.
- Assigns initial shortlist recommendations (`RECOMMENDED`, `CONSIDER`, `NOT RECOMMENDED`).
- Recruiters can manually toggle or override shortlist decisions with real-time persistence.

---

## 📋 How the System Works

1. **Step 1 — Define Job Description**: Enter the job title, detailed description, required skills, and minimum experience (or choose a quick preset).
2. **Step 2 — Upload Resumes**: Drag and drop candidate resumes (`.pdf`, `.txt`, `.md`) or click *Attach Sample Resumes*.
3. **Step 3 — AI Analysis & Scoring**: Click *Start AI Screening*. The backend parses files, extracts candidate data, executes semantic evaluation, and stores results.
4. **Step 4 — Review & Shortlist**: Browse the ranked leaderboard, filter by match criteria, review individual candidate fit breakdowns, override shortlist statuses, and export to CSV.

---

## 💻 How to Run Locally

### Prerequisites
- **Java 21** or later (JDK 21)
- **Maven 3.8+** (or use system Maven)
- **Node.js 18+** and **npm**

---

### Step 1: Start the Spring Boot Backend

```bash
cd backend

# Build and run with Maven
mvn spring-boot:run
```

The backend server will start on `http://localhost:8080`.

- **Swagger API Docs**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI Schema**: `http://localhost:8080/v3/api-docs`
- **H2 Database Console**: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:screener_db`
  - Username: `sa`
  - Password: *(blank)*

---

### Step 2: Start the React Frontend

Open a new terminal window:

```bash
cd frontend

# Install dependencies
npm install

# Start Vite development server
npm run dev
```

Open your browser at `http://localhost:5173`.

---

## ⚙️ Environment Variables

Create a `.env` file in the project root or configure system environment variables:

```properties
# Backend Port (Default: 8080)
PORT=8080

# Google Gemini API Key (Optional - application runs seamlessly with built-in semantic fallback if omitted)
GEMINI_API_KEY=your_gemini_api_key_here

# Frontend API URL (Default: http://localhost:8080)
VITE_API_BASE_URL=http://localhost:8080
```

> [!NOTE]
> If `GEMINI_API_KEY` is not provided, the application automatically uses its built-in semantic engine, ensuring full functionality during development and testing without requiring third-party API keys.

---

## 🔮 Future Enhancements

- [ ] Support for `.docx` / Microsoft Word resume parsing.
- [ ] Direct email notification integration to invite shortlisted candidates for interviews.
- [ ] Multi-recruiter role-based access control (RBAC).
- [ ] Customizable scoring weight distributions per job role.
- [ ] Export candidates directly to major ATS platforms (Workday, Greenhouse, Lever).

---

## 📄 License

This project is licensed under the MIT License - open for educational and project use.
