package com.example.job_portal_appliacationService.Service;

import com.example.job_portal_appliacationService.DTOs.ApplicationRequest;
import com.example.job_portal_appliacationService.DTOs.ApplicationResponse;
import com.example.job_portal_appliacationService.Entity.Application;
import com.example.job_portal_appliacationService.Enums.AiShortListStatus;
import com.example.job_portal_appliacationService.Enums.ApplicationStatus;
import com.example.job_portal_appliacationService.Interface.ApplicationService;
import com.example.job_portal_appliacationService.Repository.ApplicationServiceRepo;
import com.example.job_portal_appliacationService.ServiceClient.CompanyServiceClient;
import com.example.job_portal_appliacationService.ServiceClient.JobServiceClient;
import com.example.job_portal_appliacationService.ServiceClient.UserServiceClient;
import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyResponse;
import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import com.zosh.job.DTOs.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {


    private final ApplicationServiceRepo applicationRepository;
    private final UserServiceClient userServiceClient;
    private final JobServiceClient jobServiceClient;
    private final CompanyServiceClient companyServiceClient;
    @Qualifier("applicationTaskExecutor")
    private final Executor applicationTaskExecutor;


    // 1. Create Application
    @Override
    public ApplicationResponse createApplication(
            Long candidateId,
            ApplicationRequest request) {

        // Check whether candidate exists
        UserResponse user =
                userServiceClient.getUserID(candidateId);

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
                companyServiceClient.getCompanyByName(job.getCompanyName());

        // Create application entity
        Application application = new Application();

        application.setCandidateId(candidateId);
        application.setJobId(request.getJobId());
        application.setResumeId(request.getResumeId());
        application.setCoverLetter(request.getCoverLetter());

        application.setCompanyName(company.getName());
        application.setCompanyName(job.getCompanyName());
        application.setEmployeeId(job.getEmployeeId());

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
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getApplicationByCompanyName(
            String name) {

        return applicationRepository
                .findByCompanyName(name)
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
        CompletableFuture<UserResponse> userFuture =
                CompletableFuture.supplyAsync(
                        () -> userServiceClient.getUserID(
                                application.getCandidateId()),
                        applicationTaskExecutor
                );

        CompletableFuture<JobResponse> jobFuture =
                CompletableFuture.supplyAsync(
                        () -> jobServiceClient.getJobById(
                                application.getJobId()),
                        applicationTaskExecutor
                );

        CompletableFuture<CompanyResponse> companyFuture =
                CompletableFuture.supplyAsync(
                        () -> companyServiceClient.getCompanyByName(
                                application.getCompanyName()),
                        applicationTaskExecutor
                );

        CompletableFuture.allOf(
                userFuture,
                jobFuture,
                companyFuture
        ).join();

        UserResponse user = userFuture.join();

        JobResponse job = jobFuture.join();

        CompanyResponse company = companyFuture.join();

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
