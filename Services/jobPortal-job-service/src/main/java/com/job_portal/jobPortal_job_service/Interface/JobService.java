package com.job_portal.jobPortal_job_service.Interface;

import com.job_portal.jobPortal_job_service.DTO.JobRequest;
import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import com.job_portal.jobPortal_job_service.DTO.JobSearchRequest;

import java.util.List;

public interface JobService {
    JobResponse createJob(JobRequest request);
    List<JobResponse> createJobs(List<JobRequest> requests);
    JobResponse getJobId(Long id);
    JobResponse updateJob(Long id,JobRequest request);
    List<JobResponse> getJobs();
    List<JobResponse> getJobs(JobSearchRequest jobsearchRequest);

}
