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
public class JobSearchRequest {
    private WorkMode workMode;

    private JobType jobType;

    private JobCategory category;

    private String city;

    private String skill;

    private Integer minExperience;

    private Integer maxExperience;

    private String companyName;


}
