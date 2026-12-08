package com.example.job_portal_resumeService.Interface;


import com.example.job_portal_resumeService.DTO.ResumeSkillsRequest;
import com.example.job_portal_resumeService.DTO.ResumeSkillsResponse;

import java.util.List;

public interface ResumeSkillsService {
    ResumeSkillsResponse addResumeSkills(
            Long resumeId,
            Long candidateId,
            ResumeSkillsRequest request
    );

    List<ResumeSkillsResponse> getResumeSkills(
            Long resumeId,
            Long candidateId
    );

    ResumeSkillsResponse updateResumeSkills(
            Long resumeId,
            Long candidateId,
            Long skillId,
            ResumeSkillsRequest request
    );

    void deleteResumeSkills(
            Long resumeId,
            Long candidateId,
            Long skillId
    );
}
