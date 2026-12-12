package com.example.job_portal_appliacationService.ServiceClient;

import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="jobPortal-job-service")
public interface JobServiceClient {

    @GetMapping("/api/jobs/{jobId}")
    JobResponse getJobById(Long jobId);
}
