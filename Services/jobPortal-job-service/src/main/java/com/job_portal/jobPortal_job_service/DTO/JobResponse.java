package com.job_portal.jobPortal_job_service.DTO;

import com.job_portal.jobPortal_job_service.Enums.JobCategory;
import com.job_portal.jobPortal_job_service.Enums.JobTag;
import com.job_portal.jobPortal_job_service.Enums.JobType;
import com.job_portal.jobPortal_job_service.Enums.WorkMode;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobResponse {


    @NotNull(message = "Job ID cannot be null")
    private Long id;

    @NotBlank(message = "Job title is required")
    private String JobTitle;

    @NotBlank(message = "Job description is required")
    private String description;

    @NotBlank(message = "Job requirements are required")
    private String requirements;

    @NotBlank(message = "Job responsibilities are required")
    private String responsibilities;

    private String benefits;

    @NotNull(message = "Company Name is required")
    private String companyName;

    @NotNull(message = "Job category is required")
    private JobCategory category;

    @NotEmpty(message = "At least one skill is required")
    private Set<@NotBlank(message = "Skill cannot be blank") String> skillSet;

    @NotEmpty(message = "At least one job tag is required")
    private Set<@NotNull(message = "Job tag cannot be null") JobTag> tags;

    @NotNull(message = "Job location is required")
    private JobLocation location;

    @NotNull(message = "Salary range is required")
    private SalaryRange salaryRange;

    @NotNull(message = "Job type is required")
    private JobType jobType;

    @NotNull(message = "Work mode is required")
    private WorkMode workMode;

    @NotNull(message = "Experience level is required")
    private ExperienceLevel experienceLevel;

    @NotNull(message = "Number of openings is required")
    @Positive(message = "Number of openings must be greater than zero")
    private Integer openings;

    @Future(message = "Application deadline must be a future date")
    private LocalDate applicationDeadLine;

    @NotNull(message = "Job active status is required")
    private Boolean active;

    @NotNull(message = "Published date is required")
    private LocalDateTime publishedAt;

    private String employeeId;
}
