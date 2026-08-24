import React, { useState, useEffect } from 'react';
import { X, Award, CheckCircle2, XCircle, Briefcase, GraduationCap, Sparkles, FileText, Check, AlertTriangle, ShieldCheck, Cpu, Mail, Phone, Code, Target, Layers } from 'lucide-react';
import { screenerApi } from '../services/api';
import { getMatchRecommendation } from './CandidateCard';

export default function CandidateDetailModal({ candidateId, onClose, onToggleShortlist }) {
  const [candidate, setCandidate] = useState(null);
  const [loading, setLoading] = useState(true);
  const [activeTab, setActiveTab] = useState('evaluation');

  useEffect(() => {
    if (!candidateId) return;
    const fetchDetail = async () => {
      try {
        setLoading(true);
        const data = await screenerApi.getCandidateDetail(candidateId);
        setCandidate(data);
      } catch (err) {
        console.error('Error fetching candidate details:', err);
      } finally {
        setLoading(false);
      }
    };
    fetchDetail();
  }, [candidateId]);

  if (!candidateId) return null;
  const isGemini = candidate?.engineUsed && candidate?.engineUsed.includes('Gemini');
  const matchRecommendation = getMatchRecommendation(candidate?.matchScore || 0);

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-slate-950/80 backdrop-blur-md overflow-y-auto">
      <div className="relative w-full max-w-4xl max-h-[90vh] bg-slate-900 border border-slate-800 rounded-3xl shadow-2xl flex flex-col overflow-hidden animate-in fade-in zoom-in-95 duration-200">
        
        {/* Modal Header */}
        <div className="p-6 border-b border-slate-800 flex items-start justify-between gap-4 bg-slate-900/90">
          {loading ? (
            <div className="h-10 w-48 bg-slate-800 animate-pulse rounded-lg" />
          ) : (
            <div className="flex items-center gap-4">
              <div className="h-12 w-12 rounded-2xl bg-gradient-to-tr from-blue-600 to-indigo-600 flex items-center justify-center text-xl font-bold text-white shadow-lg shadow-blue-500/20">
                {candidate?.candidateName?.charAt(0) || 'C'}
              </div>
              <div>
                <div className="flex items-center gap-2 flex-wrap">
                  <h2 className="text-xl font-bold text-white">{candidate?.candidateName || 'Unnamed Candidate'}</h2>
                  <span className="text-xs px-2.5 py-0.5 rounded-full bg-slate-800 text-slate-300 font-semibold border border-slate-700">
                    Rank #{candidate?.rankNumber || '-'}
                  </span>
                  <span className={`inline-flex items-center gap-1 text-[10px] px-2.5 py-0.5 rounded-full font-medium border ${
                    isGemini
                      ? 'bg-purple-500/10 text-purple-300 border-purple-500/30'
                      : 'bg-blue-500/10 text-blue-300 border-blue-500/20'
                  }`}>
                    {isGemini ? <Sparkles className="h-3 w-3 text-purple-400" /> : <Cpu className="h-3 w-3 text-blue-400" />}
                    {candidate?.engineUsed || 'AI Semantic Screener'}
                  </span>
                </div>
                <div className="flex items-center gap-3 text-xs text-slate-400 mt-1 flex-wrap">
                  <span className="flex items-center gap-1">
                    <Mail className="h-3.5 w-3.5 text-slate-500" /> {candidate?.email || 'Not Provided'}
                  </span>
                  <span>•</span>
                  <span className="flex items-center gap-1">
                    <Phone className="h-3.5 w-3.5 text-slate-500" /> {candidate?.phone || 'Not Provided'}
                  </span>
                  <span>•</span>
                  <span className="flex items-center gap-1">
                    <FileText className="h-3.5 w-3.5 text-slate-500" /> {candidate?.fileName}
                  </span>
                </div>
              </div>
            </div>
          )}

          <button
            onClick={onClose}
            className="p-2 text-slate-400 hover:text-white rounded-xl hover:bg-slate-800 transition-colors cursor-pointer"
          >
            <X className="h-5 w-5" />
          </button>
        </div>

        {/* Navigation Tabs */}
        <div className="flex border-b border-slate-800 px-6 bg-slate-900/50">
          <button
            onClick={() => setActiveTab('evaluation')}
            className={`px-4 py-3 text-xs font-semibold border-b-2 transition-all flex items-center gap-1.5 cursor-pointer ${
              activeTab === 'evaluation'
                ? 'border-blue-500 text-blue-400'
                : 'border-transparent text-slate-400 hover:text-slate-200'
            }`}
          >
            <Sparkles className="h-4 w-4" /> AI Screening & Fit Breakdown
          </button>
          <button
            onClick={() => setActiveTab('raw')}
            className={`px-4 py-3 text-xs font-semibold border-b-2 transition-all flex items-center gap-1.5 cursor-pointer ${
              activeTab === 'raw'
                ? 'border-blue-500 text-blue-400'
                : 'border-transparent text-slate-400 hover:text-slate-200'
            }`}
          >
            <FileText className="h-4 w-4" /> Parsed Resume Text & Data
          </button>
        </div>

        {/* Modal Body */}
        <div className="p-6 overflow-y-auto flex-1 space-y-6">
          {loading ? (
            <div className="flex flex-col items-center justify-center py-16 space-y-3">
              <div className="h-8 w-8 border-3 border-blue-500 border-t-transparent rounded-full animate-spin" />
              <p className="text-xs text-slate-400">Loading candidate screening details...</p>
            </div>
          ) : activeTab === 'evaluation' ? (
            <>
              {/* Score & Summary Metrics Grid */}
              <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-4 gap-3.5">
                {/* Match Score */}
                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 flex items-center gap-3.5">
                  <div className="p-3 rounded-xl bg-blue-500/10 text-blue-400 border border-blue-500/20">
                    <Award className="h-5 w-5" />
                  </div>
                  <div>
                    <span className="text-[10px] font-bold uppercase tracking-wider text-slate-400">Match Score</span>
                    <div className="flex items-baseline gap-1 mt-0.5">
                      <span className="text-2xl font-black text-white">{candidate?.matchScore}</span>
                      <span className="text-xs text-slate-400">/100</span>
                    </div>
                  </div>
                </div>

                {/* Match Recommendation */}
                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 flex items-center gap-3.5">
                  <div className="p-3 rounded-xl bg-indigo-500/10 text-indigo-400 border border-indigo-500/20">
                    <Target className="h-5 w-5" />
                  </div>
                  <div>
                    <span className="text-[10px] font-bold uppercase tracking-wider text-slate-400">Match Grade</span>
                    <p className={`text-xs font-bold px-2 py-0.5 rounded-md border mt-1 inline-flex items-center gap-1 ${matchRecommendation.badgeClass}`}>
                      <span className={`h-1.5 w-1.5 rounded-full ${matchRecommendation.dotClass}`} />
                      {matchRecommendation.label}
                    </p>
                  </div>
                </div>

                {/* AI Hiring Recommendation */}
                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 flex items-center gap-3.5">
                  <div className="p-3 rounded-xl bg-emerald-500/10 text-emerald-400 border border-emerald-500/20">
                    <ShieldCheck className="h-5 w-5" />
                  </div>
                  <div>
                    <span className="text-[10px] font-bold uppercase tracking-wider text-slate-400">AI Recommendation</span>
                    <p className="text-xs font-bold text-emerald-400 mt-1 uppercase">
                      {candidate?.shortlistRecommendation || 'RECOMMENDED'}
                    </p>
                  </div>
                </div>

                {/* Shortlist Action */}
                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 flex items-center justify-between">
                  <div>
                    <span className="text-[10px] font-bold uppercase tracking-wider text-slate-400">Shortlist Status</span>
                    <p className="text-xs font-bold text-white mt-1">
                      {candidate?.isShortlisted ? 'SHORTLISTED' : 'NOT SHORTLISTED'}
                    </p>
                  </div>
                  <button
                    type="button"
                    onClick={async () => {
                      await onToggleShortlist(candidate.candidateResumeId, !candidate.isShortlisted);
                      setCandidate({ ...candidate, isShortlisted: !candidate.isShortlisted });
                    }}
                    className={`text-xs px-3 py-1.5 rounded-xl font-semibold transition-all active:scale-95 cursor-pointer ${
                      candidate?.isShortlisted
                        ? 'bg-rose-500/10 hover:bg-rose-500/20 text-rose-300 border border-rose-500/30'
                        : 'bg-emerald-500/10 hover:bg-emerald-500/20 text-emerald-300 border border-emerald-500/30'
                    }`}
                  >
                    {candidate?.isShortlisted ? 'Remove' : 'Shortlist'}
                  </button>
                </div>
              </div>

              {/* Recruiter Rationale & Justification */}
              <div className="p-4 rounded-2xl bg-blue-500/5 border border-blue-500/20 space-y-2">
                <span className="text-xs font-bold text-blue-400 flex items-center gap-1.5">
                  <Sparkles className="h-4 w-4" /> AI Hiring Recommendation & Rationale
                </span>
                {candidate?.shortlistReason && (
                  <p className="text-xs text-slate-200 font-medium italic bg-slate-900/60 p-2.5 rounded-xl border border-slate-800">
                    "{candidate?.shortlistReason}"
                  </p>
                )}
                <p className="text-xs text-slate-300 leading-relaxed pt-1">
                  {candidate?.justification}
                </p>
              </div>

              {/* Matched vs Missing Skills */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800">
                  <span className="text-xs font-bold text-emerald-400 flex items-center gap-1.5 mb-2.5">
                    <CheckCircle2 className="h-4 w-4" /> Matched Skills ({candidate?.matchedSkills?.length || 0})
                  </span>
                  <div className="flex flex-wrap gap-1.5">
                    {candidate?.matchedSkills?.length > 0 ? (
                      candidate.matchedSkills.map((s, idx) => (
                        <span key={idx} className="text-xs px-2.5 py-1 rounded-lg bg-emerald-500/10 text-emerald-300 border border-emerald-500/20 font-medium">
                          {s}
                        </span>
                      ))
                    ) : (
                      <span className="text-xs text-slate-500">No explicit matching skills found.</span>
                    )}
                  </div>
                </div>

                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800">
                  <span className="text-xs font-bold text-rose-400 flex items-center gap-1.5 mb-2.5">
                    <XCircle className="h-4 w-4" /> Missing Skills / Skill Gaps ({candidate?.missingSkills?.length || 0})
                  </span>
                  <div className="flex flex-wrap gap-1.5">
                    {candidate?.missingSkills?.length > 0 ? (
                      candidate.missingSkills.map((s, idx) => (
                        <span key={idx} className="text-xs px-2.5 py-1 rounded-lg bg-rose-500/10 text-rose-300 border border-rose-500/20 font-medium">
                          {s}
                        </span>
                      ))
                    ) : (
                      <span className="text-xs text-emerald-400 font-medium">Zero critical skill gaps identified!</span>
                    )}
                  </div>
                </div>
              </div>

              {/* Extracted Skills List */}
              {candidate?.extractedSkills?.length > 0 && (
                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800">
                  <span className="text-xs font-bold text-slate-300 flex items-center gap-1.5 mb-2.5">
                    <Code className="h-4 w-4 text-blue-400" /> Extracted Candidate Skills ({candidate.extractedSkills.length})
                  </span>
                  <div className="flex flex-wrap gap-1.5">
                    {candidate.extractedSkills.map((skill, idx) => (
                      <span key={idx} className="text-xs px-2.5 py-1 rounded-lg bg-slate-800 text-slate-300 border border-slate-700 font-medium">
                        {skill}
                      </span>
                    ))}
                  </div>
                </div>
              )}

              {/* Experience & Education Assessment */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 space-y-2.5">
                  <span className="text-xs font-bold text-slate-300 flex items-center gap-1.5">
                    <Briefcase className="h-4 w-4 text-blue-400" /> Experience Assessment
                  </span>
                  <p className="text-xs text-slate-300 leading-relaxed">
                    {candidate?.experienceMatch || 'Experience records evaluated against role tenure requirements.'}
                  </p>
                  {candidate?.extractedExperience?.length > 0 && (
                    <div className="pt-2 border-t border-slate-800/80 space-y-1">
                      <span className="text-[10px] uppercase font-bold tracking-wider text-slate-400">Extracted Work History</span>
                      <ul className="text-xs text-slate-400 space-y-1">
                        {candidate.extractedExperience.map((exp, idx) => (
                          <li key={idx} className="flex items-start gap-1.5">
                            <span className="text-blue-400">•</span>
                            <span>{exp}</span>
                          </li>
                        ))}
                      </ul>
                    </div>
                  )}
                </div>

                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 space-y-2.5">
                  <span className="text-xs font-bold text-slate-300 flex items-center gap-1.5">
                    <GraduationCap className="h-4 w-4 text-indigo-400" /> Education Assessment
                  </span>
                  <p className="text-xs text-slate-300 leading-relaxed">
                    {candidate?.educationMatch || 'Educational qualification verified against academic prerequisites.'}
                  </p>
                  {candidate?.extractedEducation?.length > 0 && (
                    <div className="pt-2 border-t border-slate-800/80 space-y-1">
                      <span className="text-[10px] uppercase font-bold tracking-wider text-slate-400">Extracted Academic Records</span>
                      <ul className="text-xs text-slate-400 space-y-1">
                        {candidate.extractedEducation.map((edu, idx) => (
                          <li key={idx} className="flex items-start gap-1.5">
                            <span className="text-indigo-400">•</span>
                            <span>{edu}</span>
                          </li>
                        ))}
                      </ul>
                    </div>
                  )}
                </div>
              </div>

              {/* Strengths & Areas for Improvement */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 space-y-2">
                  <span className="text-xs font-bold text-emerald-400 flex items-center gap-1">
                    <Check className="h-4 w-4" /> Key Candidate Strengths
                  </span>
                  <ul className="space-y-1.5 text-xs text-slate-300">
                    {candidate?.strengths?.map((str, i) => (
                      <li key={i} className="flex items-start gap-2">
                        <span className="h-1.5 w-1.5 rounded-full bg-emerald-400 mt-1.5 shrink-0" />
                        <span>{str}</span>
                      </li>
                    ))}
                  </ul>
                </div>

                <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 space-y-2">
                  <span className="text-xs font-bold text-amber-400 flex items-center gap-1">
                    <AlertTriangle className="h-4 w-4" /> Areas for Improvement / Potential Gaps
                  </span>
                  <ul className="space-y-1.5 text-xs text-slate-300">
                    {candidate?.gaps?.map((gap, i) => (
                      <li key={i} className="flex items-start gap-2">
                        <span className="h-1.5 w-1.5 rounded-full bg-amber-400 mt-1.5 shrink-0" />
                        <span>{gap}</span>
                      </li>
                    ))}
                  </ul>
                </div>
              </div>
            </>
          ) : (
            <div className="space-y-4">
              <div className="p-4 rounded-2xl bg-slate-950/80 border border-slate-800">
                <h4 className="text-xs font-bold text-slate-300 uppercase tracking-wider mb-2">Raw Extracted Resume Text</h4>
                <pre className="text-xs text-slate-300 font-mono whitespace-pre-wrap leading-relaxed max-h-96 overflow-y-auto p-3 bg-slate-900 rounded-xl border border-slate-800">
                  {candidate?.rawResumeText || 'No raw text available.'}
                </pre>
              </div>
            </div>
          )}
        </div>

        {/* Modal Footer */}
        <div className="p-4 border-t border-slate-800 bg-slate-900/90 flex justify-end">
          <button
            onClick={onClose}
            className="px-5 py-2 rounded-xl bg-slate-800 hover:bg-slate-700 text-slate-200 text-xs font-semibold transition-all cursor-pointer"
          >
            Close
          </button>
        </div>
      </div>
    </div>
  );
}
