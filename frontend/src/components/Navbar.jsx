import React from 'react';
import { Sparkles, Info, PlayCircle } from 'lucide-react';

export default function Navbar({ onLoadSample, loadingSample, onOpenAbout }) {
  return (
    <header className="sticky top-0 z-40 w-full border-b border-slate-800 bg-slate-950/80 backdrop-blur-md">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 h-16 flex items-center justify-between">
        <div className="flex items-center gap-3">
          <div className="h-10 w-10 rounded-xl bg-gradient-to-tr from-blue-600 to-indigo-500 flex items-center justify-center shadow-lg shadow-blue-500/20 ring-1 ring-white/20">
            <Sparkles className="h-5 w-5 text-white" />
          </div>
          <div>
            <div className="flex items-center gap-2">
              <h1 className="text-lg font-bold tracking-tight text-white">AI Resume Analyzer</h1>
              <span className="text-[10px] uppercase tracking-wider font-semibold px-2 py-0.5 bg-blue-500/10 text-blue-400 border border-blue-500/20 rounded-full">
                AI Semantic Engine
              </span>
            </div>
            <p className="text-xs text-slate-400 hidden sm:block">Automated Multi-Resume Parsing, Semantic LLM Screening & Candidate Ranking</p>
          </div>
        </div>

        <div className="flex items-center gap-2.5">
          <button
            type="button"
            onClick={onOpenAbout}
            className="flex items-center gap-1.5 px-3 py-2 text-xs font-semibold rounded-lg bg-slate-900 hover:bg-slate-800 text-slate-300 hover:text-white border border-slate-800 hover:border-slate-700 transition-all cursor-pointer"
            title="Learn about AI Resume Analyzer and its technology stack"
          >
            <Info className="h-4 w-4 text-blue-400" />
            <span className="hidden xs:inline">About</span>
          </button>

          <button
            type="button"
            onClick={onLoadSample}
            disabled={loadingSample}
            className="flex items-center gap-2 px-3.5 py-2 text-xs font-semibold rounded-lg bg-slate-800 hover:bg-slate-700 text-slate-200 border border-slate-700 hover:border-slate-600 transition-all shadow-sm active:scale-95 disabled:opacity-50 cursor-pointer"
            title="Load a complete pre-configured Job Description with 4 screened candidates for instant evaluation"
          >
            <PlayCircle className="h-4 w-4 text-emerald-400" />
            {loadingSample ? 'Loading Demo Data...' : '1-Click Quick Demo'}
          </button>
        </div>
      </div>
    </header>
  );
}
