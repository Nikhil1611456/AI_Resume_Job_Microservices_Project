package com.example.job_portal_resumeService.Repository;

import com.example.job_portal_resumeService.DTO.WorkExperinceResponse;
import com.example.job_portal_resumeService.Entity.WorkExperience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface WorkExperinceRepo extends JpaRepository<WorkExperience,Long> {
    List<WorkExperience> findByResume_IdOrderByDisplayOrderAsc(Long resumeId);

    Optional<WorkExperience> findByIdAndResume_Id(
            Long id,
            Long resumeId
    );
}
