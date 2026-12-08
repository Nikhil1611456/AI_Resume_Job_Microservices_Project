package com.example.job_portal_resumeService.Repository;

import com.example.job_portal_resumeService.DTO.EducationRequest;
import com.example.job_portal_resumeService.Entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EducationServiceRepo extends JpaRepository<Education, Long> {
    List<Education> findByResume_IdOrderByStartDateDesc(Long resumeId);

    Optional<Education> findByIdAndResume_Id(
            Long educationId,
            Long resumeId
    );
}
