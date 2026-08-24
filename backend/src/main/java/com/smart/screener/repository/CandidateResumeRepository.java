package com.smart.screener.repository;

import com.smart.screener.entity.CandidateResume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateResumeRepository extends JpaRepository<CandidateResume, Long> {
    List<CandidateResume> findByJobId(Long jobId);
    List<CandidateResume> findByJobIdOrderByUploadedAtDesc(Long jobId);
    void deleteByJobId(Long jobId);
}
