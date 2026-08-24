import React, { useState } from 'react';
import { Briefcase, Plus, X, Sparkles, FileText, CheckCircle2, Clock } from 'lucide-react';

const SAMPLE_PRESETS = [
  {
    name: 'Full Stack Java & React',
    title: 'Senior Full Stack Java & React Engineer',
    skills: ['Java', 'Spring Boot', 'React', 'TypeScript', 'REST API', 'SQL', 'Docker', 'AWS'],
    experience: 4,
    description: 'We are seeking an experienced Full Stack Engineer to lead modern microservice architecture and responsive React frontend applications. The ideal candidate has deep expertise in Spring Boot, REST APIs, React, TypeScript, Docker, SQL, and AWS cloud environments.'
  },
  {
    name: 'Senior Frontend React',
    title: 'Senior React / Next.js Frontend Developer',
    skills: ['React', 'JavaScript', 'TypeScript', 'Next.js', 'Tailwind CSS', 'Redux', 'REST API', 'Web Performance'],
    experience: 3,
    description: 'Looking for a Senior Frontend Developer to architect high-performance customer-facing dashboards. Must have mastery over React 18/19, TypeScript, state management, CSS architectures, and API integrations.'
  },
  {
    name: 'Backend Java / Microservices',
    title: 'Senior Java Backend Engineer',
    skills: ['Java', 'Spring Boot', 'Hibernate', 'Microservices', 'PostgreSQL', 'Kafka', 'Docker', 'Kubernetes'],
    experience: 5,
    description: 'Seeking a Senior Backend Engineer to design resilient event-driven microservices. Expertise in Spring Boot, Kafka messaging, distributed systems, and PostgreSQL query tuning is required.'
  },
  {
    name: 'AI / ML Engineer',
    title: 'Machine Learning & Python Engineer',
    skills: ['Python', 'Machine Learning', 'TensorFlow', 'PyTorch', 'NLP', 'LLM', 'FastAPI', 'Docker'],
    experience: 3,
    description: 'Join our AI team to fine-tune open source LLMs, build high-throughput retrieval pipelines (RAG), and deploy production Python inference endpoints.'
  }
];

export default function JobForm({ jobData, setJobData, onNext }) {
  const [skillInput, setSkillInput] = useState('');

  const handleAddSkill = () => {
    if (!skillInput.trim()) return;
    if (!jobData.requiredSkills.includes(skillInput.trim())) {
      setJobData({
        ...jobData,
        requiredSkills: [...jobData.requiredSkills, skillInput.trim()]
      });
    }
    setSkillInput('');
  };

  const handleRemoveSkill = (skillToRemove) => {
    setJobData({
      ...jobData,
      requiredSkills: jobData.requiredSkills.filter(s => s !== skillToRemove)
    });
  };

  const handleApplyPreset = (preset) => {
    setJobData({
      title: preset.title,
      description: preset.description,
      requiredSkills: preset.skills,
      minimumExperience: preset.experience
    });
  };

  const isValid = jobData.title.trim().length > 2 && jobData.description.trim().length > 10;

  return (
    <div className="glass-card rounded-3xl p-6 sm:p-8 shadow-xl">
      <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4 pb-6 border-b border-slate-800">
        <div>
          <div className="flex items-center gap-2">
            <span className="flex h-6 w-6 items-center justify-center rounded-full bg-blue-600 text-xs font-bold text-white shadow-md shadow-blue-500/30">1</span>
            <h2 className="text-xl font-bold text-white">Target Job Description</h2>
          </div>
          <p className="text-xs text-slate-400 mt-1">Specify role details, required skills, and experience criteria for AI candidate evaluation.</p>
        </div>

        {/* Quick Presets */}
        <div className="flex items-center gap-1.5 flex-wrap">
          <span className="text-xs text-slate-400 font-medium mr-1 flex items-center gap-1">
            <Sparkles className="h-3.5 w-3.5 text-amber-400" /> Quick Presets:
          </span>
          {SAMPLE_PRESETS.map((p) => (
            <button
              key={p.name}
              type="button"
              onClick={() => handleApplyPreset(p)}
              className="text-xs px-2.5 py-1 rounded-lg bg-slate-800/80 hover:bg-slate-700 text-slate-300 hover:text-white border border-slate-700 hover:border-slate-600 transition-all active:scale-95 cursor-pointer"
            >
              {p.name}
            </button>
          ))}
        </div>
      </div>

      <div className="space-y-5 mt-6">
        {/* Job Title */}
        <div>
          <label className="block text-xs font-semibold uppercase tracking-wider text-slate-300 mb-2">
            Job Title <span className="text-rose-400">*</span>
          </label>
          <div className="relative">
            <Briefcase className="absolute left-3.5 top-3 h-4 w-4 text-slate-400" />
            <input
              type="text"
              value={jobData.title}
              onChange={(e) => setJobData({ ...jobData, title: e.target.value })}
              placeholder="e.g., Senior Full Stack Java & React Engineer"
              className="w-full pl-10 pr-4 py-2.5 bg-slate-900/90 border border-slate-700/80 rounded-xl text-white placeholder-slate-500 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent transition-all"
            />
          </div>
          <p className="text-[11px] text-slate-500 mt-1">The primary job role or position title used for candidate semantic alignment.</p>
        </div>

        {/* Job Description */}
        <div>
          <label className="block text-xs font-semibold uppercase tracking-wider text-slate-300 mb-2">
            Job Description <span className="text-rose-400">*</span>
          </label>
          <textarea
            rows={4}
            value={jobData.description}
            onChange={(e) => setJobData({ ...jobData, description: e.target.value })}
            placeholder="Paste or type the comprehensive job description, role objectives, day-to-day responsibilities, technical domain requirements, and qualifications..."
            className="w-full px-4 py-3 bg-slate-900/90 border border-slate-700/80 rounded-xl text-white placeholder-slate-500 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent transition-all leading-relaxed"
          />
          <p className="text-[11px] text-slate-500 mt-1">Detailed description used by the AI analyzer to evaluate relevance, domain depth, and context.</p>
        </div>

        {/* Required Skills & Min Experience Row */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-5">
          <div className="md:col-span-2">
            <label className="block text-xs font-semibold uppercase tracking-wider text-slate-300 mb-2">
              Required Skills <span className="text-slate-400 font-normal lowercase">(optional / recommended)</span>
            </label>
            <div className="flex gap-2">
              <input
                type="text"
                value={skillInput}
                onChange={(e) => setSkillInput(e.target.value)}
                onKeyDown={(e) => { if (e.key === 'Enter') { e.preventDefault(); handleAddSkill(); } }}
                placeholder="Type skill & press Enter (e.g., Spring Boot, React, AWS, Docker)"
                className="flex-1 px-4 py-2 bg-slate-900/90 border border-slate-700/80 rounded-xl text-white placeholder-slate-500 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500"
              />
              <button
                type="button"
                onClick={handleAddSkill}
                className="px-3.5 py-2 rounded-xl bg-blue-600 hover:bg-blue-500 text-white text-sm font-medium transition-all flex items-center gap-1 active:scale-95 cursor-pointer"
              >
                <Plus className="h-4 w-4" /> Add
              </button>
            </div>

            {/* Skills Badges */}
            {jobData.requiredSkills.length > 0 ? (
              <div className="flex flex-wrap gap-1.5 mt-2.5">
                {jobData.requiredSkills.map((s) => (
                  <span
                    key={s}
                    className="inline-flex items-center gap-1 text-xs px-2.5 py-1 rounded-lg bg-blue-500/10 text-blue-300 border border-blue-500/20 font-medium"
                  >
                    {s}
                    <button
                      type="button"
                      onClick={() => handleRemoveSkill(s)}
                      className="hover:text-rose-400 transition-colors cursor-pointer"
                    >
                      <X className="h-3 w-3" />
                    </button>
                  </span>
                ))}
              </div>
            ) : (
              <p className="text-[11px] text-slate-500 mt-1.5">No specific skills added yet. Key skills will also be extracted automatically from the Job Description text.</p>
            )}
          </div>

          <div>
            <label className="block text-xs font-semibold uppercase tracking-wider text-slate-300 mb-2 flex items-center gap-1">
              <Clock className="h-3.5 w-3.5 text-slate-400" /> Minimum Experience (Years)
            </label>
            <input
              type="number"
              min={0}
              max={30}
              value={jobData.minimumExperience}
              onChange={(e) => setJobData({ ...jobData, minimumExperience: parseInt(e.target.value) || 0 })}
              placeholder="e.g., 3"
              className="w-full px-4 py-2 bg-slate-900/90 border border-slate-700/80 rounded-xl text-white text-sm focus:outline-none focus:ring-2 focus:ring-blue-500"
            />
            <p className="text-[11px] text-slate-500 mt-1">Target baseline years of relevant industry experience.</p>
          </div>
        </div>
      </div>

      <div className="mt-8 pt-6 border-t border-slate-800 flex justify-end">
        <button
          type="button"
          disabled={!isValid}
          onClick={onNext}
          className="px-6 py-2.5 rounded-xl bg-gradient-to-r from-blue-600 to-indigo-600 hover:from-blue-500 hover:to-indigo-500 text-white font-semibold text-sm shadow-lg shadow-blue-500/25 transition-all active:scale-95 disabled:opacity-40 disabled:cursor-not-allowed cursor-pointer flex items-center gap-2"
        >
          <span>Confirm Job Details & Proceed to Upload Resumes</span>
          <span>→</span>
        </button>
      </div>
    </div>
  );
}
