package com.example.job_portal_resumeService.Interface;

import com.example.job_portal_resumeService.DTO.EducationRequest;
import com.example.job_portal_resumeService.DTO.EducationResponse;

import java.util.List;

public interface EducationService {
    EducationResponse addEducation(EducationRequest educationRequest,Long resumeId,Long candidateId);
    List<EducationResponse> getEducations(Long resumeId,Long candidateId);
    EducationResponse updateEducation(EducationRequest educationRequest,Long resumeId,Long candidateId,Long educationId);
    void deleteEducation(Long educationId,Long resumeId,Long candidateId);
}
