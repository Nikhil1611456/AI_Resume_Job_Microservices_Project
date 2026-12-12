package com.job_portal.jobPortal_job_service.Entity;

import com.job_portal.jobPortal_job_service.DTO.ExperienceLevel;
import com.job_portal.jobPortal_job_service.DTO.JobLocation;
import com.job_portal.jobPortal_job_service.Enums.JobCategory;
import com.job_portal.jobPortal_job_service.Enums.JobTag;
import com.job_portal.jobPortal_job_service.Enums.JobType;
import com.job_portal.jobPortal_job_service.DTO.SalaryRange;
import com.job_portal.jobPortal_job_service.Enums.WorkMode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String JobTitle;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private String requirements;
    @Column(nullable = false)
    private String responsibilities;
    private String benefits;
    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String employeeId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private JobCategory category;
    @Column(nullable = false)
    @ElementCollection(fetch = FetchType.EAGER)
    private Set<String> skillSet;
    @Column(nullable = false)
    @ElementCollection(fetch = FetchType.EAGER)
    private Set<JobTag> tags;
    @Embedded
    private JobLocation location;
    @Embedded
    private SalaryRange salaryRange;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType jobType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkMode workMode;

    @Embedded
    @Column(nullable = false)
    private ExperienceLevel experinceLevel;

    @Column(nullable = false)
    private Integer openings;


    private LocalDate applicationDeadLine;

    private Boolean active;
    @CreationTimestamp
    private LocalDateTime publishedAt;


}
