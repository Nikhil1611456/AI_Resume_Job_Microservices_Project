package com.example.job_portal_appliacationService.Service;

import com.example.job_portal_appliacationService.DTOs.ApplicationRequest;
import com.example.job_portal_appliacationService.DTOs.ApplicationResponse;
import com.example.job_portal_appliacationService.Entity.Application;
import com.example.job_portal_appliacationService.Enums.AiShortListStatus;
import com.example.job_portal_appliacationService.Enums.ApplicationStatus;
import com.example.job_portal_appliacationService.Interface.ApplicationService;
import com.example.job_portal_appliacationService.Repository.ApplicationServiceRepo;
import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyResponse;
import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import com.zosh.job.DTOs.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {


    private final ApplicationServiceRepo applicationRepository;
    private final UserServiceClient userServiceClient;
    private final JobServiceClient jobServiceClient;
    private final CompanyServiceClient companyServiceClient;


    // 1. Create Application
    @Override
    public ApplicationResponse createApplication(
            Long candidateId,
            ApplicationRequest request) {

        // Check whether candidate exists
        UserResponse user =
                userServiceClient.getUserById(candidateId);

        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Candidate not found");
        }

        // Check whether job exists
        JobResponse job =
                jobServiceClient.getJobById(request.getJobId());

        if (job == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Job not found");
        }

        // Prevent duplicate applications
        applicationRepository
                .findByCandidateIdAndJobId(
                        candidateId, request.getJobId())
                .ifPresent(existing -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "You have already applied for this job");
                });

        // Fetch company details
        CompanyResponse company =
                companyServiceClient.getCompanyById(job.getCompanyId());

        // Create application entity
        Application application = new Application();

        application.setCandidateId(candidateId);
        application.setJobId(request.getJobId());
        application.setResumeId(request.getResumeId());
        application.setCoverLetter(request.getCoverLetter());

        application.setCompanyName(company.getName());
        application.setCompanyId(job.getCompanyId());
        application.setEmployeeId(job.getEmployerId());

        application.setStatus(ApplicationStatus.PENDING);
        application.setAiShortListStatus(AiShortListStatus.NOT_SCREENED);

        Application savedApplication =
                applicationRepository.save(application);

        return mapToResponse(savedApplication);
    }


    // 2. Get Application By ID
    @Override
    @Transactional(readOnly = true)
    public ApplicationResponse getApplicationById(Long id) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Application not found"));

        return mapToResponse(application);
    }


    // 3. Get All Applications By Candidate ID
    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getApplicationsByUserId(
            Long candidateId) {

        return applicationRepository
                .findByCandidateId(candidateId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // 4. Get Applications By Company ID
    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getApplicationByCompanyId(
            Long companyId) {

        return applicationRepository
                .findByCompanyId(companyId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // 5. Get Applications By Job ID
    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getApplicationByJobId(
            Long jobId) {

        return applicationRepository
                .findByJobId(jobId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // 6. Update Application Status
    @Override
    public ApplicationResponse updateApplicationById(
            Long id,
            ApplicationStatus status) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Application not found"));

        application.setStatus(status);

        Application updatedApplication =
                applicationRepository.save(application);

        return mapToResponse(updatedApplication);
    }


    // 7. Delete Application
    @Override
    public void deleteApplicationById(Long id) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Application not found"));

        applicationRepository.delete(application);
    }


    // Common Mapping Method
    private ApplicationResponse mapToResponse(Application application) {

        UserResponse user =
                userServiceClient.getUserById(application.getCandidateId());

        JobResponse job =
                jobServiceClient.getJobById(application.getJobId());

        CompanyResponse company =
                companyServiceClient.getCompanyById(application.getCompanyId());

        ApplicationResponse response = new ApplicationResponse();

        response.setId(application.getId());
        response.setUser(user);
        response.setEmployerId(application.getEmployeeId());
        response.setJob(job);
        response.setCompany(company);
        response.setStatus(application.getStatus());
        response.setResumeId(application.getResumeId());
        response.setCoverLetter(application.getCoverLetter());

        return response;
    }
}
