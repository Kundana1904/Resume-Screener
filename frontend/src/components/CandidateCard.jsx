import React from 'react';
import { Award, CheckCircle2, XCircle, ChevronRight, Check, X, Sparkles, Cpu, Target } from 'lucide-react';

export const getMatchRecommendation = (score) => {
  if (score >= 80) {
    return {
      label: 'Excellent Match',
      badgeClass: 'bg-emerald-500/15 text-emerald-300 border-emerald-500/30',
      dotClass: 'bg-emerald-400'
    };
  }
  if (score >= 60) {
    return {
      label: 'Good Match',
      badgeClass: 'bg-amber-500/15 text-amber-300 border-amber-500/30',
      dotClass: 'bg-amber-400'
    };
  }
  return {
    label: 'Needs Improvement',
    badgeClass: 'bg-rose-500/15 text-rose-300 border-rose-500/30',
    dotClass: 'bg-rose-400'
  };
};

export default function CandidateCard({ candidate, onSelect, onToggleShortlist }) {
  const {
    id,
    rankNumber,
    candidateName,
    fileName,
    matchScore = 0,
    shortlistRecommendation,
    shortlistStatus,
    isShortlisted,
    engineUsed,
    shortlistReason,
    matchedSkills = [],
    missingSkills = [],
    justification
  } = candidate;

  // Rank Badge styling
  const getRankBadge = (rank) => {
    if (rank === 1) return { label: '#1 Top Match', bg: 'bg-amber-500/20 text-amber-300 border-amber-500/30 ring-1 ring-amber-500/20' };
    if (rank === 2) return { label: '#2 Runner-up', bg: 'bg-slate-300/20 text-slate-200 border-slate-400/30' };
    if (rank === 3) return { label: '#3 Finalist', bg: 'bg-amber-700/20 text-amber-400 border-amber-700/30' };
    return { label: `#${rank}`, bg: 'bg-slate-800 text-slate-400 border-slate-700' };
  };

  const getScoreColor = (score) => {
    if (score >= 80) return { stroke: '#10b981', text: 'text-emerald-400', bg: 'bg-emerald-500/10' };
    if (score >= 60) return { stroke: '#f59e0b', text: 'text-amber-400', bg: 'bg-amber-500/10' };
    return { stroke: '#ef4444', text: 'text-rose-400', bg: 'bg-rose-500/10' };
  };

  const rankBadge = getRankBadge(rankNumber);
  const scoreColor = getScoreColor(matchScore);
  const recommendation = getMatchRecommendation(matchScore);
  const isGemini = engineUsed && engineUsed.includes('Gemini');

  return (
    <div className="glass-card rounded-2xl p-5 border border-slate-800 hover:border-slate-700 transition-all duration-200 hover:shadow-xl hover:shadow-blue-500/5 group flex flex-col justify-between">
      <div>
        {/* Top Header Row */}
        <div className="flex items-start justify-between gap-3 mb-3">
          <div className="flex items-center gap-2 flex-wrap">
            <span className={`text-xs font-bold px-2.5 py-1 rounded-lg border ${rankBadge.bg}`}>
              {rankBadge.label}
            </span>
            <span className={`text-xs font-semibold px-2.5 py-1 rounded-lg border ${
              isShortlisted
                ? 'bg-emerald-500/10 text-emerald-300 border-emerald-500/20'
                : shortlistStatus === 'CONSIDER'
                ? 'bg-amber-500/10 text-amber-300 border-amber-500/20'
                : 'bg-slate-800 text-slate-400 border-slate-700'
            }`}>
              {isShortlisted ? 'SHORTLISTED' : shortlistStatus === 'CONSIDER' ? 'CONSIDER' : 'NOT SHORTLISTED'}
            </span>
          </div>

          {/* Match Score & Recommendation Badge */}
          <div className="text-right shrink-0">
            <div className="flex items-baseline justify-end gap-1">
              <span className={`text-2xl font-black ${scoreColor.text}`}>{matchScore}</span>
              <span className="text-xs text-slate-500 font-medium">/100</span>
            </div>
            <span className={`inline-flex items-center gap-1 text-[11px] font-semibold px-2 py-0.5 mt-1 rounded-md border ${recommendation.badgeClass}`}>
              <span className={`h-1.5 w-1.5 rounded-full ${recommendation.dotClass}`} />
              {recommendation.label}
            </span>
          </div>
        </div>

        {/* Candidate Info */}
        <div className="mb-3">
          <h3 className="text-base font-bold text-white group-hover:text-blue-400 transition-colors">
            {candidateName || 'Unnamed Candidate'}
          </h3>
          <p className="text-xs text-slate-400 truncate">{fileName}</p>
        </div>

        {/* Engine Used Pill */}
        <div className="mb-3">
          <span className={`inline-flex items-center gap-1 text-[10px] px-2 py-0.5 rounded-full font-medium border ${
            isGemini
              ? 'bg-purple-500/10 text-purple-300 border-purple-500/30'
              : 'bg-blue-500/10 text-blue-300 border-blue-500/20'
          }`}>
            {isGemini ? <Sparkles className="h-3 w-3 text-purple-400" /> : <Cpu className="h-3 w-3 text-blue-400" />}
            {engineUsed || 'AI Semantic Screener'}
          </span>
        </div>

        {/* Shortlist Rationale Preview */}
        {shortlistReason && (
          <p className="text-xs text-slate-300 bg-slate-900/70 p-2.5 rounded-xl border border-slate-800/80 mb-4 line-clamp-2 italic">
            "{shortlistReason}"
          </p>
        )}

        {/* Skills Breakdown Tags */}
        <div className="space-y-2 mb-4">
          {matchedSkills.length > 0 && (
            <div>
              <span className="text-[10px] uppercase font-bold tracking-wider text-emerald-400 flex items-center gap-1 mb-1.5">
                <CheckCircle2 className="h-3 w-3" /> Matched Skills ({matchedSkills.length})
              </span>
              <div className="flex flex-wrap gap-1">
                {matchedSkills.slice(0, 4).map((skill, i) => (
                  <span key={i} className="text-[11px] px-2 py-0.5 rounded-md bg-emerald-500/10 text-emerald-300 border border-emerald-500/20">
                    {skill}
                  </span>
                ))}
                {matchedSkills.length > 4 && (
                  <span className="text-[11px] px-1.5 py-0.5 rounded-md bg-slate-800 text-slate-400">
                    +{matchedSkills.length - 4}
                  </span>
                )}
              </div>
            </div>
          )}

          {missingSkills.length > 0 && (
            <div>
              <span className="text-[10px] uppercase font-bold tracking-wider text-rose-400 flex items-center gap-1 mb-1.5">
                <XCircle className="h-3 w-3" /> Missing Skills / Gaps ({missingSkills.length})
              </span>
              <div className="flex flex-wrap gap-1">
                {missingSkills.slice(0, 3).map((skill, i) => (
                  <span key={i} className="text-[11px] px-2 py-0.5 rounded-md bg-rose-500/10 text-rose-300 border border-rose-500/20">
                    {skill}
                  </span>
                ))}
                {missingSkills.length > 3 && (
                  <span className="text-[11px] px-1.5 py-0.5 rounded-md bg-slate-800 text-slate-400">
                    +{missingSkills.length - 3}
                  </span>
                )}
              </div>
            </div>
          )}
        </div>
      </div>

      {/* Card Actions Footer */}
      <div className="pt-3 border-t border-slate-800/80 flex items-center justify-between gap-2 mt-2">
        <button
          type="button"
          onClick={() => onToggleShortlist(candidate.candidateResumeId, !isShortlisted)}
          className={`text-xs px-3 py-1.5 rounded-lg font-semibold flex items-center gap-1.5 transition-all active:scale-95 cursor-pointer ${
            isShortlisted
              ? 'bg-rose-500/10 hover:bg-rose-500/20 text-rose-300 border border-rose-500/20'
              : 'bg-emerald-500/10 hover:bg-emerald-500/20 text-emerald-300 border border-emerald-500/20'
          }`}
        >
          {isShortlisted ? <><X className="h-3.5 w-3.5" /> Remove</> : <><Check className="h-3.5 w-3.5" /> Shortlist</>}
        </button>

        <button
          type="button"
          onClick={() => onSelect(candidate.candidateResumeId)}
          className="text-xs px-3 py-1.5 rounded-lg bg-blue-600/20 hover:bg-blue-600 text-blue-300 hover:text-white border border-blue-500/30 hover:border-blue-500 font-semibold transition-all flex items-center gap-1 active:scale-95 cursor-pointer"
        >
          <span>View Details</span>
          <ChevronRight className="h-3.5 w-3.5" />
        </button>
      </div>
    </div>
  );
}
