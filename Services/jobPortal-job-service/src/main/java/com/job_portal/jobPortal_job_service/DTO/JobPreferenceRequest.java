package com.job_portal.jobPortal_job_service.DTO;

import com.job_portal.jobPortal_job_service.Enums.JobCategory;
import com.job_portal.jobPortal_job_service.Enums.JobType;
import com.job_portal.jobPortal_job_service.Enums.WorkMode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobPreferenceRequest {

    // Multiple category selection
    private Set<JobCategory> categories;

    // Match any one of these skills
    private Set<String> skills;

    // Multiple cities
    private Set<String> cities;

    private Set<JobType> jobTypes;

    private Set<WorkMode> workModes;

    private Integer minExperience;

    private Integer maxExperience;

}
