package com.example.job_portal_appliacationService.Entity;

import com.example.job_portal_appliacationService.Enums.AiShortListStatus;
import com.example.job_portal_appliacationService.Enums.ApplicationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Long candidateId;

    @Column(nullable = false)
    private  Long jobId;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private Long employeeId;

    @Column(nullable = false)
    private Long resumeId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status=ApplicationStatus.PENDING;

    private LocalDate availableFrom;

    private String coverLetter;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private AiShortListStatus aiShortListStatus;

    private LocalDate withdrawnAt;

    private Long aiScore;
}
