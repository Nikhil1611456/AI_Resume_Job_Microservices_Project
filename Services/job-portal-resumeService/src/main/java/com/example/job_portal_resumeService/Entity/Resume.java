package com.example.job_portal_resumeService.Entity;

import com.example.job_portal_resumeService.DTO.PersonalInfo;
import com.example.job_portal_resumeService.Enums.ResumeTemplate;
import com.example.job_portal_resumeService.Enums.ResumeVisibility;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Long candidateId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ResumeTemplate template=ResumeTemplate.PROFESSIONAL;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ResumeVisibility visibility=ResumeVisibility.PUBLIC;

    @Embedded
    private PersonalInfo personalInfo;

    private String summary;

    private Integer completionScore;

    @OneToMany(
            mappedBy = "resume",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<WorkExperience> workExperiences;

    @OneToMany(mappedBy = "resume",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<ResumeSkills> resumeSkills;

    @OneToMany(mappedBy = "resume",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Education> educations;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @UpdateTimestamp
    private LocalDateTime updatedDate;
}
