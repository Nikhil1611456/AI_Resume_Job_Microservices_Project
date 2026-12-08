package com.example.job_portal_appliacationService.DTOs;

import com.example.job_portal_appliacationService.Enums.ApplicationStatus;
import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyResponse;
import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import com.zosh.job.DTOs.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationResponse {

    private Long id;
    private UserResponse user;
    private Long employerId;
    private JobResponse job;
    private CompanyResponse company;
    private ApplicationStatus status;
    private Long resumeId;
    private String coverLetter;
    private LocalDate appliedAt;


}
