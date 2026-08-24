import axios from 'axios';

const api = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL
    ? `${import.meta.env.VITE_API_BASE_URL.replace(/\/+$/, '')}/api/screener`
    : 'http://localhost:8080/api/screener',
  timeout: 45000, // 45 seconds for batch LLM analysis
  headers: {
    'Content-Type': 'application/json',
  },
});

export const screenerApi = {
  // Job Endpoints
  createJob: async (jobData) => {
    const response = await api.post('/jobs', jobData);
    return response.data;
  },

  getAllJobs: async () => {
    const response = await api.get('/jobs');
    return response.data;
  },

  getJobById: async (jobId) => {
    const response = await api.get(`/jobs/${jobId}`);
    return response.data;
  },

  // Upload Resumes
  uploadResumes: async (jobId, files) => {
    const formData = new FormData();
    formData.append('jobId', jobId);
    files.forEach((file) => {
      formData.append('files', file);
    });

    const response = await api.post('/resumes', formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    });
    return response.data;
  },

  // Analyze & Rank
  analyzeResumes: async (jobId) => {
    const response = await api.post('/analyze', { jobId });
    return response.data;
  },

  // Results & Leaderboard
  getResults: async (jobId) => {
    const response = await api.get(`/results/${jobId}`);
    return response.data;
  },

  getRankedCandidates: async (jobId) => {
    const response = await api.get(`/results/${jobId}/ranked`);
    return response.data;
  },

  getShortlistedCandidates: async (jobId) => {
    const response = await api.get(`/results/${jobId}/shortlisted`);
    return response.data;
  },

  // Candidate Details
  getCandidateDetail: async (candidateId) => {
    const response = await api.get(`/candidate/${candidateId}`);
    return response.data;
  },

  // Manual Shortlist Override Toggle
  toggleShortlist: async (candidateId, isShortlisted) => {
    const response = await api.patch(`/candidate/${candidateId}/shortlist`, { isShortlisted });
    return response.data;
  },

  // 1-Click Sample Data Loader
  loadSampleData: async () => {
    const response = await api.post('/sample-data');
    return response.data;
  },
};

export default api;
