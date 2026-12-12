package com.example.job_portal_appliacationService.Interface;

import com.example.job_portal_appliacationService.DTOs.ApplicationRequest;
import com.example.job_portal_appliacationService.DTOs.ApplicationResponse;
import com.example.job_portal_appliacationService.Entity.Application;
import com.example.job_portal_appliacationService.Enums.ApplicationStatus;

import java.util.List;

public interface ApplicationService {
    ApplicationResponse createApplication(Long candidateId,ApplicationRequest application);
    ApplicationResponse getApplicationById(Long id);
    List<ApplicationResponse> getApplicationsByUserId(Long candidateId);
    List<ApplicationResponse> getApplicationByCompanyName(String companyName);
   List<ApplicationResponse> getApplicationByJobId(Long jobId);
   ApplicationResponse updateApplicationById(Long id, ApplicationStatus status);
   void deleteApplicationById(Long id);
}
