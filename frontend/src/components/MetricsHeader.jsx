import React from 'react';
import { Users, Award, TrendingUp, UserCheck } from 'lucide-react';

export default function MetricsHeader({ summary }) {
  if (!summary) return null;

  const { totalCandidates = 0, shortlistedCount = 0, averageMatchScore = 0, topCandidateName = 'N/A', topCandidateScore = 0 } = summary;

  return (
    <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4 mb-6">
      <div className="glass-card rounded-2xl p-4 flex items-center gap-4 hover:border-slate-700 transition-all">
        <div className="p-3 rounded-xl bg-blue-500/10 text-blue-400 border border-blue-500/20 shadow-sm">
          <Users className="h-6 w-6" />
        </div>
        <div>
          <p className="text-xs font-semibold text-slate-400 uppercase tracking-wider">Total Candidates</p>
          <h3 className="text-2xl font-bold text-white mt-0.5">{totalCandidates}</h3>
        </div>
      </div>

      <div className="glass-card rounded-2xl p-4 flex items-center gap-4 hover:border-slate-700 transition-all">
        <div className="p-3 rounded-xl bg-emerald-500/10 text-emerald-400 border border-emerald-500/20 shadow-sm">
          <UserCheck className="h-6 w-6" />
        </div>
        <div>
          <p className="text-xs font-semibold text-slate-400 uppercase tracking-wider">Shortlisted</p>
          <div className="flex items-baseline gap-2 mt-0.5">
            <h3 className="text-2xl font-bold text-emerald-400">{shortlistedCount}</h3>
            <span className="text-xs text-slate-400">
              ({totalCandidates > 0 ? Math.round((shortlistedCount / totalCandidates) * 100) : 0}%)
            </span>
          </div>
        </div>
      </div>

      <div className="glass-card rounded-2xl p-4 flex items-center gap-4 hover:border-slate-700 transition-all">
        <div className="p-3 rounded-xl bg-indigo-500/10 text-indigo-400 border border-indigo-500/20 shadow-sm">
          <TrendingUp className="h-6 w-6" />
        </div>
        <div>
          <p className="text-xs font-semibold text-slate-400 uppercase tracking-wider">Average Match Score</p>
          <div className="flex items-baseline gap-1 mt-0.5">
            <h3 className="text-2xl font-bold text-white">{averageMatchScore}</h3>
            <span className="text-xs text-slate-400">/ 100</span>
          </div>
        </div>
      </div>

      <div className="glass-card rounded-2xl p-4 flex items-center gap-4 hover:border-slate-700 transition-all">
        <div className="p-3 rounded-xl bg-amber-500/10 text-amber-400 border border-amber-500/20 shadow-sm">
          <Award className="h-6 w-6" />
        </div>
        <div className="overflow-hidden">
          <p className="text-xs font-semibold text-slate-400 uppercase tracking-wider">Top Ranked Candidate</p>
          <div className="flex items-center gap-2 mt-0.5">
            <span className="font-bold text-white truncate max-w-[130px]">{topCandidateName}</span>
            <span className="text-xs px-2 py-0.5 rounded-full bg-amber-500/20 text-amber-300 font-semibold border border-amber-500/30">
              {topCandidateScore}%
            </span>
          </div>
        </div>
      </div>
    </div>
  );
}
