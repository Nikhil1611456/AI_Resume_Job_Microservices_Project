package com.example.job_portal_resumeService.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.zosh.job.Domain.JobType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class WorkExperience {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "resume_id", nullable = false)
    @JsonIgnore
    private Resume resume;

    @Column(nullable = false)
    private String CompanyName;

    private String companyLogoUrl;

    @Column(nullable = false)
    private String jobTitle;

    @Enumerated(EnumType.STRING)
    private JobType jobType;

    private String location;

    @Column(nullable = false)
    private LocalDate startDate;
    private LocalDate endDate;

    @Column(nullable = false)
    private Boolean isCurrentlyWorking=false;

    @Column(nullable = false)
    private String projectDescription;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> technologies=new ArrayList<>();

    @Column(nullable = false)
    private Integer displayOrder;
}
