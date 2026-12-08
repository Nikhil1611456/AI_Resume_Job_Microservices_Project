package com.example.job_portal_resumeService.Interface;

import com.example.job_portal_resumeService.DTO.PersonalInfo;
import com.example.job_portal_resumeService.DTO.ResumeRequest;
import com.example.job_portal_resumeService.DTO.ResumeResponse;

import java.util.List;

public interface ResumeService {
    ResumeResponse createResume(Long candidateId, ResumeRequest request);
    ResumeResponse getResumeById(Long candidateId,Long resumeId);
    List<ResumeResponse> getResumes();
    ResumeResponse updatePersonalInfo(Long resumeId, Long candidateId, PersonalInfo personalInfo);
    ResumeResponse updateSummary(Long resumeId, Long candidateId, String summary);
    void deleteResume(Long resumeId,Long candidateId);

}
