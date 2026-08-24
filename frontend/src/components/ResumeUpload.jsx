import React, { useRef, useState } from 'react';
import { UploadCloud, FileText, X, CheckCircle, AlertCircle, Sparkles, Files } from 'lucide-react';

export default function ResumeUpload({ selectedFiles, setSelectedFiles, onUploadAndScreen, isAnalyzing, onBack }) {
  const fileInputRef = useRef(null);
  const [dragActive, setDragActive] = useState(false);
  const [errorMessage, setErrorMessage] = useState('');

  const handleDrag = (e) => {
    e.preventDefault();
    e.stopPropagation();
    if (e.type === 'dragenter' || e.type === 'dragover') {
      setDragActive(true);
    } else if (e.type === 'dragleave') {
      setDragActive(false);
    }
  };

  const handleDrop = (e) => {
    e.preventDefault();
    e.stopPropagation();
    setDragActive(false);
    if (e.dataTransfer.files && e.dataTransfer.files.length > 0) {
      addFiles(Array.from(e.dataTransfer.files));
    }
  };

  const handleFileChange = (e) => {
    if (e.target.files && e.target.files.length > 0) {
      addFiles(Array.from(e.target.files));
    }
  };

  const addFiles = (newFiles) => {
    setErrorMessage('');
    const validFiles = [];
    for (const file of newFiles) {
      const ext = file.name.split('.').pop().toLowerCase();
      if (!['pdf', 'txt', 'md'].includes(ext)) {
        setErrorMessage(`Skipped '${file.name}': Only .pdf, .txt, or .md files are supported.`);
        continue;
      }
      if (file.size > 15 * 1024 * 1024) {
        setErrorMessage(`Skipped '${file.name}': Exceeds 15MB size limit.`);
        continue;
      }
      // Check duplicate
      if (!selectedFiles.some(f => f.name === file.name && f.size === file.size)) {
        validFiles.push(file);
      }
    }
    setSelectedFiles([...selectedFiles, ...validFiles]);
  };

  const removeFile = (index) => {
    setSelectedFiles(selectedFiles.filter((_, i) => i !== index));
  };

  const handleLoadSampleFiles = () => {
    // Generate synthetic file objects matching test candidates
    const alexText = `Alex Chen
Email: alex.chen@email.com | Phone: +1-555-0192 | Seattle, WA
PROFESSIONAL SUMMARY: Senior Full Stack Engineer with 6+ years specializing in Java, Spring Boot, React, TypeScript, Docker, SQL, and AWS cloud environments.
TECHNICAL SKILLS: Java, Spring Boot, React, TypeScript, SQL, Docker, AWS, REST API, Microservices, PostgreSQL
EXPERIENCE:
- Lead Full Stack Engineer at FinTech Corp (2021-Present): Designed Spring Boot microservices and React dashboards.
- Senior Backend Developer at CloudSoft (2018-2021): Built high-throughput REST APIs and PostgreSQL pipelines.
EDUCATION: B.S. in Computer Science - University of Washington (2018)`;

    const priyaText = `Priya Sharma
Email: priya.sharma@email.com | Phone: +1-555-0144 | San Jose, CA
PROFESSIONAL SUMMARY: Frontend Engineer with 5+ years crafting interactive UI with React, JavaScript, TypeScript, Next.js, and Tailwind CSS.
TECHNICAL SKILLS: React, JavaScript, TypeScript, Tailwind CSS, HTML, CSS, Next.js, Redux, REST API
EXPERIENCE:
- Senior Frontend Developer at WebCraft (2020-Present): Developed high-performance React UI components.
- Frontend Engineer at StudioDesign (2018-2020): Created mobile-responsive dashboards.
EDUCATION: B.Tech in Information Technology - IIT Delhi (2018)`;

    const marcusText = `Marcus Johnson
Email: marcus.j@email.com | Phone: +1-555-0188 | Atlanta, GA
PROFESSIONAL SUMMARY: Backend Software Engineer with 7 years specializing in Java, Spring Boot, Hibernate, MySQL, and Kafka streaming.
TECHNICAL SKILLS: Java, Spring Boot, Hibernate, SQL, MySQL, REST API, Kafka, Microservices, JUnit
EXPERIENCE:
- Senior Backend Engineer at Enterprise Systems (2019-Present): Engineered Spring Boot REST APIs and Kafka streaming.
- Junior Java Developer (2017-2019): Maintained relational databases and JPA queries.
EDUCATION: M.S. in Software Engineering - Georgia Tech (2017)`;

    const emilyText = `Emily Davis
Email: emily.davis@email.com | Phone: +1-555-0123 | Boston, MA
PROFESSIONAL SUMMARY: Junior Software Developer with foundation in Python, Flask, JavaScript, and HTML/CSS.
TECHNICAL SKILLS: Python, Flask, HTML, CSS, JavaScript, Git
EXPERIENCE:
- Junior Web Developer Intern at CodeHub (2023-2024): Built Flask prototypes and landing pages.
EDUCATION: B.S. in Mathematics - Boston University (2023)`;

    const sampleFile1 = new File([alexText], "alex_chen_senior_fullstack.txt", { type: "text/plain" });
    const sampleFile2 = new File([priyaText], "priya_sharma_react_frontend.txt", { type: "text/plain" });
    const sampleFile3 = new File([marcusText], "marcus_johnson_java_backend.txt", { type: "text/plain" });
    const sampleFile4 = new File([emilyText], "emily_davis_junior_dev.txt", { type: "text/plain" });

    setSelectedFiles([sampleFile1, sampleFile2, sampleFile3, sampleFile4]);
  };

  return (
    <div className="glass-card rounded-3xl p-6 sm:p-8 shadow-xl">
      <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4 pb-6 border-b border-slate-800">
        <div>
          <div className="flex items-center gap-2">
            <span className="flex h-6 w-6 items-center justify-center rounded-full bg-blue-600 text-xs font-bold text-white shadow-md shadow-blue-500/30">2</span>
            <h2 className="text-xl font-bold text-white">Upload Candidate Resumes</h2>
          </div>
          <p className="text-xs text-slate-400 mt-1">Upload PDF, TXT, or Markdown resumes for AI-powered screening.</p>
        </div>

        <button
          type="button"
          onClick={handleLoadSampleFiles}
          className="flex items-center gap-1.5 text-xs px-3.5 py-2 rounded-xl bg-indigo-600/20 hover:bg-indigo-600/30 text-indigo-300 border border-indigo-500/30 transition-all active:scale-95 font-medium cursor-pointer"
        >
          <Sparkles className="h-3.5 w-3.5 text-indigo-400" />
          <span>Attach 4 Sample Resumes</span>
        </button>
      </div>

      {errorMessage && (
        <div className="mt-4 p-3 rounded-xl bg-rose-500/10 border border-rose-500/20 text-rose-300 text-xs flex items-center gap-2">
          <AlertCircle className="h-4 w-4 shrink-0" />
          <span>{errorMessage}</span>
        </div>
      )}

      {/* Drag and Drop Zone */}
      <div
        onDragEnter={handleDrag}
        onDragLeave={handleDrag}
        onDragOver={handleDrag}
        onDrop={handleDrop}
        onClick={() => fileInputRef.current?.click()}
        className={`mt-6 border-2 border-dashed rounded-2xl p-8 sm:p-10 text-center cursor-pointer transition-all duration-200 ${
          dragActive
            ? 'border-blue-500 bg-blue-500/10 scale-[1.01]'
            : 'border-slate-700/80 hover:border-slate-500 bg-slate-900/40 hover:bg-slate-900/70'
        }`}
      >
        <input
          ref={fileInputRef}
          type="file"
          multiple
          accept=".pdf,.txt,.md"
          onChange={handleFileChange}
          className="hidden"
        />
        <div className="mx-auto w-14 h-14 rounded-2xl bg-gradient-to-tr from-blue-600/20 to-indigo-600/20 text-blue-400 flex items-center justify-center mb-3.5 border border-blue-500/30 shadow-lg shadow-blue-500/10">
          <UploadCloud className="h-7 w-7" />
        </div>
        <p className="text-sm font-semibold text-slate-200">
          Click to browse or drag and drop candidate resumes here
        </p>
        <p className="text-xs text-slate-400 mt-1.5">
          Upload PDF, TXT, or Markdown resumes for AI-powered screening. (Max 15MB each)
        </p>
      </div>

      {/* Selected Files List */}
      {selectedFiles.length > 0 && (
        <div className="mt-6">
          <div className="flex items-center justify-between mb-3">
            <span className="text-xs font-semibold uppercase tracking-wider text-slate-300 flex items-center gap-1.5">
              <Files className="h-3.5 w-3.5 text-blue-400" /> Attached Candidates ({selectedFiles.length})
            </span>
            <button
              onClick={() => setSelectedFiles([])}
              className="text-xs text-rose-400 hover:text-rose-300 transition-colors cursor-pointer font-medium"
            >
              Clear All
            </button>
          </div>

          <div className="grid grid-cols-1 sm:grid-cols-2 gap-2.5 max-h-56 overflow-y-auto pr-1">
            {selectedFiles.map((file, idx) => (
              <div
                key={idx}
                className="flex items-center justify-between p-3 rounded-xl bg-slate-900/90 border border-slate-800 text-xs hover:border-slate-700 transition-colors"
              >
                <div className="flex items-center gap-2.5 truncate">
                  <div className="p-2 rounded-lg bg-blue-500/10 text-blue-400 border border-blue-500/20 shrink-0">
                    <FileText className="h-4 w-4" />
                  </div>
                  <div className="truncate">
                    <p className="font-semibold text-slate-200 truncate">{file.name}</p>
                    <p className="text-[10px] text-slate-400 font-mono">{(file.size / 1024).toFixed(1)} KB • {file.name.split('.').pop().toUpperCase()}</p>
                  </div>
                </div>
                <button
                  type="button"
                  onClick={(e) => { e.stopPropagation(); removeFile(idx); }}
                  className="p-1 text-slate-400 hover:text-rose-400 rounded-lg hover:bg-slate-800 transition-colors shrink-0 cursor-pointer"
                  title="Remove file"
                >
                  <X className="h-4 w-4" />
                </button>
              </div>
            ))}
          </div>
        </div>
      )}

      <div className="mt-8 pt-6 border-t border-slate-800 flex items-center justify-between">
        <button
          type="button"
          onClick={onBack}
          className="px-4 py-2 rounded-xl text-slate-400 hover:text-white text-xs font-semibold hover:bg-slate-800 transition-all cursor-pointer"
        >
          ← Back to Target Job
        </button>

        <button
          type="button"
          disabled={selectedFiles.length === 0 || isAnalyzing}
          onClick={onUploadAndScreen}
          className="px-6 py-2.5 rounded-xl bg-gradient-to-r from-blue-600 to-indigo-600 hover:from-blue-500 hover:to-indigo-500 text-white font-semibold text-sm shadow-lg shadow-blue-500/25 transition-all active:scale-95 disabled:opacity-40 disabled:cursor-not-allowed cursor-pointer flex items-center gap-2"
        >
          {isAnalyzing ? (
            <>
              <div className="h-4 w-4 border-2 border-white/30 border-t-white rounded-full animate-spin" />
              <span>Analyzing Resumes with AI...</span>
            </>
          ) : (
            <>
              <Sparkles className="h-4 w-4" />
              <span>Start AI Screening ({selectedFiles.length} {selectedFiles.length === 1 ? 'Resume' : 'Resumes'})</span>
            </>
          )}
        </button>
      </div>
    </div>
  );
}
