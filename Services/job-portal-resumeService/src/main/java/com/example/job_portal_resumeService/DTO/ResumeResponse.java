package com.example.job_portal_resumeService.DTO;


import com.example.job_portal_resumeService.Enums.ResumeTemplate;
import com.example.job_portal_resumeService.Enums.ResumeVisibility;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResumeResponse {

    private  Long id;
    private Long candidateId;
    private String title;
    private String summary;
    private ResumeTemplate resumeTemplate;
    private ResumeVisibility resumeVisibility;
    private PersonalInfo personalInfo;
    private Integer completionScore;
    private LocalDateTime createdAt;
    private List<WorkExperinceResponse>    workExperiences;
    private List<ResumeSkillsResponse> resumeSkills;
    private List<EducationResponse> educations;
}
