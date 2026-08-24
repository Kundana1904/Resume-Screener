package com.smart.screener.repository;

import com.smart.screener.entity.ScreeningResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScreeningResultRepository extends JpaRepository<ScreeningResult, Long> {
    List<ScreeningResult> findByJobIdOrderByMatchScoreDesc(Long jobId);
    List<ScreeningResult> findByJobIdAndIsShortlistedTrueOrderByMatchScoreDesc(Long jobId);
    Optional<ScreeningResult> findByCandidateResumeId(Long candidateResumeId);
    void deleteByJobId(Long jobId);
}
