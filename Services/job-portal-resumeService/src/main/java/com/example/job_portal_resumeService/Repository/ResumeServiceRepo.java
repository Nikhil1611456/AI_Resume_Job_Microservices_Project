package com.example.job_portal_resumeService.Repository;

import com.example.job_portal_resumeService.DTO.ResumeResponse;
import com.example.job_portal_resumeService.Entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface ResumeServiceRepo extends JpaRepository<Resume,Long> {
    Optional<Resume> findByIdAndCandidateId(
            Long resumeId,
            Long candidateId
    );

    List<Resume> findByCandidateId(Long candidateId);
}
