import React from 'react';
import { X, Info, Sparkles, Layers, Cpu, Server, Code, Database, FileText, Globe } from 'lucide-react';

export default function AboutModal({ isOpen, onClose }) {
  if (!isOpen) return null;

  const techStack = [
    { name: 'React', desc: 'Frontend Framework & Components', icon: Code, color: 'text-cyan-400 bg-cyan-500/10 border-cyan-500/20' },
    { name: 'Vite', desc: 'Next-Gen Build Tool & Dev Server', icon: Sparkles, color: 'text-purple-400 bg-purple-500/10 border-purple-500/20' },
    { name: 'Spring Boot', desc: 'Enterprise Java Application Framework', icon: Server, color: 'text-emerald-400 bg-emerald-500/10 border-emerald-500/20' },
    { name: 'Java', desc: 'Core Backend Language (Java 21)', icon: Cpu, color: 'text-amber-400 bg-amber-500/10 border-amber-500/20' },
    { name: 'Google Gemini', desc: 'Generative AI & Semantic Screening', icon: Sparkles, color: 'text-blue-400 bg-blue-500/10 border-blue-500/20' },
    { name: 'Apache PDFBox', desc: 'Document & PDF Text Extraction', icon: FileText, color: 'text-rose-400 bg-rose-500/10 border-rose-500/20' },
    { name: 'H2 / MySQL', desc: 'Relational Database Persistence', icon: Database, color: 'text-teal-400 bg-teal-500/10 border-teal-500/20' },
    { name: 'REST API', desc: 'Modular Client-Server Architecture', icon: Globe, color: 'text-indigo-400 bg-indigo-500/10 border-indigo-500/20' },
  ];

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-slate-950/80 backdrop-blur-md overflow-y-auto">
      <div className="relative w-full max-w-2xl bg-slate-900 border border-slate-800 rounded-3xl shadow-2xl overflow-hidden animate-in fade-in zoom-in-95 duration-200">
        
        {/* Header */}
        <div className="p-6 border-b border-slate-800 flex items-start justify-between gap-4 bg-slate-900/90">
          <div className="flex items-center gap-3">
            <div className="h-10 w-10 rounded-xl bg-gradient-to-tr from-blue-600 to-indigo-600 flex items-center justify-center text-white shadow-lg shadow-blue-500/20">
              <Info className="h-5 w-5" />
            </div>
            <div>
              <h2 className="text-lg font-bold text-white">About AI Resume Analyzer</h2>
              <p className="text-xs text-slate-400">Intelligent Recruitment & Resume Screening Assistant</p>
            </div>
          </div>

          <button
            onClick={onClose}
            className="p-2 text-slate-400 hover:text-white rounded-xl hover:bg-slate-800 transition-colors cursor-pointer"
          >
            <X className="h-5 w-5" />
          </button>
        </div>

        {/* Content */}
        <div className="p-6 space-y-6 max-h-[75vh] overflow-y-auto">
          {/* Mission / Overview */}
          <div className="p-4 rounded-2xl bg-blue-500/5 border border-blue-500/20">
            <h3 className="text-xs font-bold uppercase tracking-wider text-blue-400 mb-2 flex items-center gap-1.5">
              <Sparkles className="h-3.5 w-3.5" /> Platform Overview
            </h3>
            <p className="text-sm text-slate-300 leading-relaxed font-normal">
              AI Resume Analyzer is an AI-powered recruitment assistant that analyzes resumes against a given job description. It extracts candidate information, evaluates relevant skills and experience, generates a match score, identifies skill gaps, and helps recruiters shortlist suitable candidates.
            </p>
          </div>

          {/* Technology Stack Grid */}
          <div>
            <h3 className="text-xs font-bold uppercase tracking-wider text-slate-300 mb-3 flex items-center gap-1.5">
              <Layers className="h-3.5 w-3.5 text-indigo-400" /> Technology Stack
            </h3>
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-2.5">
              {techStack.map((tech) => {
                const IconComponent = tech.icon;
                return (
                  <div
                    key={tech.name}
                    className="p-3 rounded-xl bg-slate-950/60 border border-slate-800 flex items-center gap-3 hover:border-slate-700 transition-all"
                  >
                    <div className={`p-2 rounded-lg border ${tech.color}`}>
                      <IconComponent className="h-4 w-4" />
                    </div>
                    <div>
                      <h4 className="text-xs font-bold text-white">{tech.name}</h4>
                      <p className="text-[11px] text-slate-400">{tech.desc}</p>
                    </div>
                  </div>
                );
              })}
            </div>
          </div>

          {/* Key Workflow Highlights */}
          <div className="p-4 rounded-2xl bg-slate-950/60 border border-slate-800 space-y-2">
            <h4 className="text-xs font-bold uppercase tracking-wider text-slate-300">Screening Workflow</h4>
            <div className="grid grid-cols-1 sm:grid-cols-3 gap-2 pt-1 text-xs">
              <div className="p-2.5 rounded-lg bg-slate-900 border border-slate-800 text-center">
                <span className="font-semibold text-blue-400 block mb-1">1. Ingest & Extract</span>
                <span className="text-slate-400 text-[11px]">PDF/TXT parsing for skills, experience & education</span>
              </div>
              <div className="p-2.5 rounded-lg bg-slate-900 border border-slate-800 text-center">
                <span className="font-semibold text-indigo-400 block mb-1">2. AI Evaluation</span>
                <span className="text-slate-400 text-[11px]">Gemini LLM & semantic analysis against target JD</span>
              </div>
              <div className="p-2.5 rounded-lg bg-slate-900 border border-slate-800 text-center">
                <span className="font-semibold text-emerald-400 block mb-1">3. Rank & Shortlist</span>
                <span className="text-slate-400 text-[11px]">Match scores, skill gaps & recruiter shortlisting</span>
              </div>
            </div>
          </div>
        </div>

        {/* Footer */}
        <div className="p-4 border-t border-slate-800 bg-slate-900/90 flex justify-end">
          <button
            onClick={onClose}
            className="px-5 py-2 rounded-xl bg-blue-600 hover:bg-blue-500 text-white text-xs font-semibold shadow-md shadow-blue-500/20 transition-all cursor-pointer"
          >
            Got it
          </button>
        </div>
      </div>
    </div>
  );
}
