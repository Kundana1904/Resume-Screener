import React, { useState } from 'react';
import Navbar from './components/Navbar';
import MetricsHeader from './components/MetricsHeader';
import JobForm from './components/JobForm';
import ResumeUpload from './components/ResumeUpload';
import CandidateCard from './components/CandidateCard';
import CandidateDetailModal from './components/CandidateDetailModal';
import AboutModal from './components/AboutModal';
import { screenerApi } from './services/api';
import confetti from 'canvas-confetti';
import { Download, RefreshCw, Users, Filter, Sparkles, ChevronRight } from 'lucide-react';

export default function App() {
  const [step, setStep] = useState(1); // 1: JD, 2: Upload, 3: Results
  const [isAboutOpen, setIsAboutOpen] = useState(false);
  const [jobData, setJobData] = useState({
    title: 'Senior Full Stack Java & React Engineer',
    description: 'We are seeking an experienced Full Stack Engineer to lead modern microservice architecture and responsive React frontend applications. The ideal candidate has deep expertise in Spring Boot, REST APIs, React, TypeScript, Docker, SQL, and AWS cloud environments.',
    requiredSkills: ['Java', 'Spring Boot', 'React', 'TypeScript', 'REST API', 'SQL', 'Docker', 'AWS'],
    minimumExperience: 4
  });
  const [createdJobId, setCreatedJobId] = useState(null);
  const [selectedFiles, setSelectedFiles] = useState([]);
  const [isAnalyzing, setIsAnalyzing] = useState(false);
  const [summary, setSummary] = useState(null);
  const [activeFilter, setActiveFilter] = useState('ALL'); // 'ALL' | 'SHORTLISTED' | 'CONSIDER' | 'LOW'
  const [selectedCandidateId, setSelectedCandidateId] = useState(null);
  const [loadingSample, setLoadingSample] = useState(false);

  // 1-Click Quick Demo Handler
  const handleLoadSample = async () => {
    try {
      setLoadingSample(true);
      const data = await screenerApi.loadSampleData();
      setCreatedJobId(data.id);
      setJobData({
        title: data.title,
        description: data.description,
        requiredSkills: data.requiredSkills || [],
        minimumExperience: data.minimumExperience || 4
      });
      const resultsData = await screenerApi.getResults(data.id);
      setSummary(resultsData);
      setStep(3);
      triggerConfetti();
    } catch (err) {
      console.error('Error loading sample data:', err);
      alert('Could not connect to backend server. Make sure the Spring Boot backend is running on port 8080.');
    } finally {
      setLoadingSample(false);
    }
  };

  const triggerConfetti = () => {
    try {
      confetti({
        particleCount: 80,
        spread: 70,
        origin: { y: 0.6 }
      });
    } catch (e) {}
  };

  // Upload and Screen Handler
  const handleUploadAndScreen = async () => {
    if (selectedFiles.length === 0) return;
    try {
      setIsAnalyzing(true);

      // 1. Create Job in backend if not already created
      let jobId = createdJobId;
      if (!jobId) {
        const jobResp = await screenerApi.createJob(jobData);
        jobId = jobResp.id;
        setCreatedJobId(jobId);
      }

      // 2. Upload Resumes
      await screenerApi.uploadResumes(jobId, selectedFiles);

      // 3. Trigger Batch AI Screening & Ranking
      const summaryResp = await screenerApi.analyzeResumes(jobId);
      setSummary(summaryResp);
      setStep(3);
      triggerConfetti();
    } catch (err) {
      console.error('Screening failed:', err);
      alert('Screening execution encountered an error. Please ensure the backend server is running on http://localhost:8080.');
    } finally {
      setIsAnalyzing(false);
    }
  };

  // Shortlist Toggle Handler
  const handleToggleShortlist = async (candidateId, isShortlisted) => {
    try {
      await screenerApi.toggleShortlist(candidateId, isShortlisted);
      if (createdJobId) {
        const updated = await screenerApi.getResults(createdJobId);
        setSummary(updated);
      }
    } catch (err) {
      console.error('Failed to toggle shortlist:', err);
    }
  };

  // CSV Export
  const handleExportCSV = () => {
    if (!summary || !summary.results) return;
    const headers = ['Rank', 'Candidate Name', 'File Name', 'Match Score', 'Match Grade', 'Shortlist Status', 'Recommendation', 'Matched Skills', 'Missing Skills', 'Reason'];
    const rows = summary.results.map(r => {
      const matchGrade = r.matchScore >= 80 ? 'Excellent Match' : r.matchScore >= 60 ? 'Good Match' : 'Needs Improvement';
      return [
        r.rankNumber,
        `"${r.candidateName || ''}"`,
        `"${r.fileName || ''}"`,
        r.matchScore,
        `"${matchGrade}"`,
        r.shortlistStatus,
        r.shortlistRecommendation,
        `"${(r.matchedSkills || []).join(', ')}"`,
        `"${(r.missingSkills || []).join(', ')}"`,
        `"${(r.shortlistReason || '').replace(/"/g, '""')}"`
      ];
    });

    const csvContent = 'data:text/csv;charset=utf-8,' + [headers.join(','), ...rows.map(e => e.join(','))].join('\n');
    const encodedUri = encodeURI(csvContent);
    const link = document.createElement('a');
    link.setAttribute('href', encodedUri);
    link.setAttribute('download', `ai_resume_analyzer_results_job_${createdJobId || 'export'}.csv`);
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  };

  // Filter candidate cards
  const filteredCandidates = (summary?.results || []).filter(c => {
    if (activeFilter === 'SHORTLISTED') return c.isShortlisted;
    if (activeFilter === 'CONSIDER') return c.shortlistStatus === 'CONSIDER';
    if (activeFilter === 'LOW') return c.matchScore < 60;
    return true;
  });

  return (
    <div className="min-h-screen bg-slate-950 text-slate-100 flex flex-col font-sans">
      <Navbar onLoadSample={handleLoadSample} loadingSample={loadingSample} onOpenAbout={() => setIsAboutOpen(true)} />

      <main className="flex-1 max-w-7xl w-full mx-auto px-4 sm:px-6 lg:px-8 py-8">
        
        {/* Step Indicator Tabs */}
        <div className="flex items-center justify-center gap-2 sm:gap-3 mb-8">
          <button
            onClick={() => setStep(1)}
            className={`flex items-center gap-2 px-4 py-2 rounded-xl text-xs font-bold transition-all cursor-pointer ${
              step === 1 ? 'bg-blue-600 text-white shadow-lg shadow-blue-500/25 ring-1 ring-blue-400/30' : 'bg-slate-900/90 text-slate-400 hover:text-slate-200 border border-slate-800'
            }`}
          >
            <span className="h-5 w-5 rounded-full bg-black/20 flex items-center justify-center text-[10px]">1</span>
            <span>Target Job</span>
          </button>

          <ChevronRight className="h-4 w-4 text-slate-600 shrink-0" />

          <button
            onClick={() => setStep(2)}
            className={`flex items-center gap-2 px-4 py-2 rounded-xl text-xs font-bold transition-all cursor-pointer ${
              step === 2 ? 'bg-blue-600 text-white shadow-lg shadow-blue-500/25 ring-1 ring-blue-400/30' : 'bg-slate-900/90 text-slate-400 hover:text-slate-200 border border-slate-800'
            }`}
          >
            <span className="h-5 w-5 rounded-full bg-black/20 flex items-center justify-center text-[10px]">2</span>
            <span>Upload Resumes</span>
          </button>

          <ChevronRight className="h-4 w-4 text-slate-600 shrink-0" />

          <button
            onClick={() => summary && setStep(3)}
            disabled={!summary}
            className={`flex items-center gap-2 px-4 py-2 rounded-xl text-xs font-bold transition-all cursor-pointer ${
              step === 3 ? 'bg-blue-600 text-white shadow-lg shadow-blue-500/25 ring-1 ring-blue-400/30' : 'bg-slate-900/90 text-slate-400 hover:text-slate-200 border border-slate-800 disabled:opacity-40 disabled:cursor-not-allowed'
            }`}
          >
            <span className="h-5 w-5 rounded-full bg-black/20 flex items-center justify-center text-[10px]">3</span>
            <span>Ranked Leaderboard</span>
          </button>
        </div>

        {/* Step 1: Job Description */}
        {step === 1 && (
          <JobForm
            jobData={jobData}
            setJobData={setJobData}
            onNext={() => setStep(2)}
          />
        )}

        {/* Step 2: Upload Resumes */}
        {step === 2 && (
          <ResumeUpload
            selectedFiles={selectedFiles}
            setSelectedFiles={setSelectedFiles}
            onUploadAndScreen={handleUploadAndScreen}
            isAnalyzing={isAnalyzing}
            onBack={() => setStep(1)}
          />
        )}

        {/* Step 3: Screening Results Dashboard */}
        {step === 3 && summary && (
          <div className="space-y-6">
            <MetricsHeader summary={summary} />

            {/* Results Filter & Action Bar */}
            <div className="glass-card rounded-2xl p-4 flex flex-col sm:flex-row items-center justify-between gap-4">
              <div className="flex items-center gap-2 flex-wrap">
                <span className="text-xs font-semibold text-slate-400 flex items-center gap-1 mr-1">
                  <Filter className="h-3.5 w-3.5 text-blue-400" /> Filter:
                </span>
                <button
                  onClick={() => setActiveFilter('ALL')}
                  className={`text-xs px-3 py-1.5 rounded-lg font-semibold transition-all cursor-pointer ${
                    activeFilter === 'ALL' ? 'bg-blue-600 text-white shadow-sm' : 'bg-slate-800 text-slate-400 hover:text-white'
                  }`}
                >
                  All Candidates ({summary.totalCandidates})
                </button>
                <button
                  onClick={() => setActiveFilter('SHORTLISTED')}
                  className={`text-xs px-3 py-1.5 rounded-lg font-semibold transition-all cursor-pointer ${
                    activeFilter === 'SHORTLISTED' ? 'bg-emerald-600 text-white shadow-sm' : 'bg-slate-800 text-slate-400 hover:text-white'
                  }`}
                >
                  Shortlisted ({summary.shortlistedCount})
                </button>
                <button
                  onClick={() => setActiveFilter('CONSIDER')}
                  className={`text-xs px-3 py-1.5 rounded-lg font-semibold transition-all cursor-pointer ${
                    activeFilter === 'CONSIDER' ? 'bg-amber-600 text-white shadow-sm' : 'bg-slate-800 text-slate-400 hover:text-white'
                  }`}
                >
                  Consider
                </button>
                <button
                  onClick={() => setActiveFilter('LOW')}
                  className={`text-xs px-3 py-1.5 rounded-lg font-semibold transition-all cursor-pointer ${
                    activeFilter === 'LOW' ? 'bg-rose-600 text-white shadow-sm' : 'bg-slate-800 text-slate-400 hover:text-white'
                  }`}
                >
                  Needs Improvement (&lt;60%)
                </button>
              </div>

              <div className="flex items-center gap-2">
                <button
                  onClick={() => setStep(2)}
                  className="flex items-center gap-1.5 text-xs px-3 py-1.5 rounded-lg bg-slate-800 hover:bg-slate-700 text-slate-300 font-semibold border border-slate-700 transition-all cursor-pointer"
                >
                  <RefreshCw className="h-3.5 w-3.5" /> Upload More
                </button>
                <button
                  onClick={handleExportCSV}
                  className="flex items-center gap-1.5 text-xs px-3.5 py-1.5 rounded-lg bg-gradient-to-r from-blue-600 to-indigo-600 hover:from-blue-500 hover:to-indigo-500 text-white font-semibold shadow-md shadow-blue-500/20 transition-all active:scale-95 cursor-pointer"
                >
                  <Download className="h-3.5 w-3.5" /> Export CSV
                </button>
              </div>
            </div>

            {/* Candidate Cards Grid */}
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5">
              {filteredCandidates.map((candidate) => (
                <CandidateCard
                  key={candidate.candidateResumeId || candidate.id}
                  candidate={candidate}
                  onSelect={(id) => setSelectedCandidateId(id)}
                  onToggleShortlist={handleToggleShortlist}
                />
              ))}
            </div>

            {filteredCandidates.length === 0 && (
              <div className="text-center py-16 glass-card rounded-2xl">
                <Users className="h-10 w-10 text-slate-600 mx-auto mb-2" />
                <p className="text-sm font-semibold text-slate-400">No candidates match the active filter criteria.</p>
              </div>
            )}
          </div>
        )}
      </main>

      {/* Detailed Candidate Modal */}
      {selectedCandidateId && (
        <CandidateDetailModal
          candidateId={selectedCandidateId}
          onClose={() => setSelectedCandidateId(null)}
          onToggleShortlist={handleToggleShortlist}
        />
      )}

      {/* About Application Modal */}
      <AboutModal
        isOpen={isAboutOpen}
        onClose={() => setIsAboutOpen(false)}
      />
    </div>
  );
}
