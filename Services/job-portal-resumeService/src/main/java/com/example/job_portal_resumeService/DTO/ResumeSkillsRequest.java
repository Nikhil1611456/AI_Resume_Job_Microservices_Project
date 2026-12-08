package com.example.job_portal_resumeService.DTO;

import com.example.job_portal_resumeService.Enums.ProficiencyLevel;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResumeSkillsRequest {
    @NotNull(message = "Skill Name is required")
    private String skillName;

    private ProficiencyLevel proficiencyLevel;

    private Integer yearsOfExperience;

}
