package com.example.job_portal_resumeService.Interface;

import com.example.job_portal_resumeService.DTO.WorkExperinceRequest;
import com.example.job_portal_resumeService.DTO.WorkExperinceResponse;

import java.util.List;

public interface WorkExperienceService {
    WorkExperinceResponse addWorkExperience(WorkExperinceRequest request,Long resumeId,Long candidateId);
    List<WorkExperinceResponse> getWorkExperiences(Long resumeId,Long candidateId);
    WorkExperinceResponse updateWorkExperience(WorkExperinceRequest request,Long resumeId,Long candidateId,Long workExperienceId);
    void deleteWorkExperience(Long resumeId,Long candidateId,Long workExperienceId);

    

}
