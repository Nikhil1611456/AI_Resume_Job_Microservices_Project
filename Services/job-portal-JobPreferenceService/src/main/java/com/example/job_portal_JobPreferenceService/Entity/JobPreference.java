package com.example.job_portal_JobPreferenceService.Entity;

import com.job_portal.jobPortal_job_service.Enums.JobCategory;
import com.job_portal.jobPortal_job_service.Enums.JobType;
import com.job_portal.jobPortal_job_service.Enums.WorkMode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long candidateId;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<JobCategory> preferredCategories;

    @ElementCollection
    private Set<String> preferredSkills;

    @ElementCollection
    private Set<String> preferredLocations;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<JobType> preferredJobTypes;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<WorkMode> preferredWorkModes;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<JobCategory> appliedCategories;
}