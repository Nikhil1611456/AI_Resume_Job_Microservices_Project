package com.example.job_portal_resumeService.Repository;

import com.example.job_portal_resumeService.Entity.ResumeSkills;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResumeSkillsServiceRepo extends JpaRepository<ResumeSkills,Long> {
    List<ResumeSkills> findByResume_Id(Long resumeId);

    Optional<ResumeSkills> findByIdAndResume_Id(
            Long skillId,
            Long resumeId
    );
}
