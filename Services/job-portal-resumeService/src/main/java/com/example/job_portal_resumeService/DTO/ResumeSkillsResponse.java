package com.example.job_portal_resumeService.DTO;

import com.example.job_portal_resumeService.Enums.ProficiencyLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResumeSkillsResponse {

    private Long id;
    private Long resumeId;
    private String skillName;
    private ProficiencyLevel proficiencyLevel;
    private Integer yearsOfExperience;

}
