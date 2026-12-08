package com.example.job_portal_resumeService.DTO;

import com.example.job_portal_resumeService.Enums.ResumeTemplate;
import com.example.job_portal_resumeService.Enums.ResumeVisibility;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeRequest {
    @NotBlank(message = "Resume title is required")
    private String title;

    private ResumeTemplate template;

    private ResumeVisibility visibility;
    private PersonalInfo personalInfo;
    private String summary;


}
