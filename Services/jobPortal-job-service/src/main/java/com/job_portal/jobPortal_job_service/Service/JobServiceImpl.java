package com.job_portal.jobPortal_job_service.Service;

import com.job_portal.jobPortal_job_service.DTO.JobPreferenceRequest;
import com.job_portal.jobPortal_job_service.DTO.JobRequest;
import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import com.job_portal.jobPortal_job_service.DTO.JobSearchRequest;
import com.job_portal.jobPortal_job_service.Entity.Job;
import com.job_portal.jobPortal_job_service.Interface.JobService;
import com.job_portal.jobPortal_job_service.MapperClass.MapToJobResponse;
import com.job_portal.jobPortal_job_service.Repository.JobServiceRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobServiceImpl implements JobService {

    private final JobServiceRepository jobServiceRepository;


    // 1. CREATE JOB
    @Override
    public JobResponse createJob(JobRequest request) {

        Job job = new Job();


        job.setJobTitle(request.getJobTitle());
        job.setDescription(request.getDescription());
        job.setRequirements(request.getRequirements());
        job.setResponsibilities(request.getResponsibilities());
        job.setBenefits(request.getBenefits());
        job.setEmployeeId(request.getEmployerId());
        job.setCompanyName(request.getCompanyName());
        job.setCategory(request.getCategory());
        job.setSkillSet(request.getSkillSet());
        job.setTags(request.getTags());
        job.setLocation(request.getLocation());
        job.setSalaryRange(request.getSalaryRange());
        job.setJobType(request.getJobType());
        job.setWorkMode(request.getWorkMode());
        job.setExperinceLevel(request.getExperienceLevel());
        job.setOpenings(request.getOpenings());
        job.setApplicationDeadLine(request.getApplicationDeadLine());

        // Set default status
        job.setActive(true);

        Job savedJob = jobServiceRepository.save(job);

        return MapToJobResponse.map(savedJob);
    }

    @Override
    public List<JobResponse> createJobs(List<JobRequest> requests) {

        return requests.stream()
                .map(this::createJob)
                .toList();
    }

    // 2. GET JOB BY ID
    @Override
    public JobResponse getJobId(Long id) {

        Job job = jobServiceRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Job not found with ID: " + id
                        )
                );

        return MapToJobResponse.map(job);
    }

    // 3. UPDATE JOB
    @Override
    public JobResponse updateJob(Long id, JobRequest request) {

        Job job = jobServiceRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Job not found with ID: " + id
                        )
                );

        job.setCompanyName(request.getCompanyName());
        job.setDescription(request.getDescription());
        job.setRequirements(request.getRequirements());
        job.setResponsibilities(request.getResponsibilities());
        job.setBenefits(request.getBenefits());
        job.setJobTitle(request.getJobTitle());
        job.setCategory(request.getCategory());
        job.setSkillSet(request.getSkillSet());
        job.setTags(request.getTags());
        job.setLocation(request.getLocation());
        job.setSalaryRange(request.getSalaryRange());
        job.setJobType(request.getJobType());
        job.setWorkMode(request.getWorkMode());
        job.setExperinceLevel(request.getExperienceLevel());
        job.setOpenings(request.getOpenings());
        job.setApplicationDeadLine(request.getApplicationDeadLine());

        Job updatedJob = jobServiceRepository.save(job);

        return MapToJobResponse.map(updatedJob);
    }

    // 4. GET ALL JOBS
    @Override
    public List<JobResponse> getJobs() {

        List<Job> jobs = jobServiceRepository.findAll();

        return jobs.stream()
                .map(MapToJobResponse::map)
                .toList();
    }

    // 5. SEARCH JOBS USING FILTERS


    @Override
    public List<JobResponse> getJobs(JobSearchRequest request) {
        System.out.println("Received WorkMode: " + request.getWorkMode());
        log.info("Received WorkMode: " + request);
        Specification<Job> specification =
               JobSpecification.build(request);

        List<Job> jobs = jobServiceRepository.findAll(specification);

        return jobs.stream()
                .map(MapToJobResponse::map)
                .toList();

    }


    public List<JobResponse> getJobsPreference(JobPreferenceRequest request){
        Specification<Job> specification =
                JobPreferenceSpecification.build(request);

        List<Job> jobs = jobServiceRepository.findAll(specification);

        return jobs.stream()
                .map(MapToJobResponse::map)
                .toList();
    }
}
