package com.job_portal.jobPortal_job_service.Controller;

import com.job_portal.jobPortal_job_service.DTO.JobRequest;
import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import com.job_portal.jobPortal_job_service.DTO.JobSearchRequest;
import com.job_portal.jobPortal_job_service.Enums.JobCategory;
import com.job_portal.jobPortal_job_service.Enums.JobType;
import com.job_portal.jobPortal_job_service.Enums.WorkMode;
import com.job_portal.jobPortal_job_service.Interface.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobServiceController {


    private final JobService jobService;

    // 1. Create Job
    @PostMapping("/create")
    public ResponseEntity<JobResponse> createJob(
            @Valid @RequestBody JobRequest request) {
        System.out.println("Controller reached");
        JobResponse response = jobService.createJob(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @PostMapping("/bulk")
    public ResponseEntity<List<JobResponse>> createJobs(
            @Valid @RequestBody List<@Valid JobRequest> requests) {

        List<JobResponse> responses = jobService.createJobs(requests);

        return ResponseEntity.status(HttpStatus.CREATED).body(responses);
    }
    @GetMapping("/categories")
    public ResponseEntity<List<JobCategory>> getAllCategories() {

        List<JobCategory> categories =
                Arrays.asList(JobCategory.values());

        return ResponseEntity.ok(categories);
    }
    @GetMapping("/jobTypes")
    public ResponseEntity<List<JobType>> getAllJobTypes() {

        List<JobType> categories =
                Arrays.asList(JobType.values());

        return ResponseEntity.ok(categories);
    }
    // 2. Get Job By ID
    @GetMapping("/{id}")
    public ResponseEntity<JobResponse> getJobById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                jobService.getJobId(id)
        );
    }

    // 3. Update Job
    @PutMapping("/{id}")
    public ResponseEntity<JobResponse> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequest request) {

        return ResponseEntity.ok(
                jobService.updateJob(id, request)
        );
    }

    // 4. Get All Jobs
    @GetMapping
    public ResponseEntity<List<JobResponse>> getJobs() {

        return ResponseEntity.ok(
                jobService.getJobs()
        );
    }

    // 5. Search Jobs Using Dynamic Filters
    @GetMapping("/search")
    public ResponseEntity<List<JobResponse>> searchJobs(
            @RequestBody JobSearchRequest request) {

        return ResponseEntity.ok(
                jobService.getJobs(request)
        );
    }

    @GetMapping("/searchParam")
    public ResponseEntity<List<JobResponse>> searchJobs(

            @RequestParam(required = false) WorkMode workMode,
            @RequestParam(required = false) JobType jobType,
            @RequestParam(required = false) JobCategory category,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String skill,
            @RequestParam(required = false) Integer minExperience,
            @RequestParam(required = false) Integer maxExperience,
            @RequestParam(required = false) String companyName
    ) {

        JobSearchRequest request = new JobSearchRequest(
                workMode,
                jobType,
                category,
                city,
                skill,
                minExperience,
                maxExperience,
                companyName
        );

        return ResponseEntity.ok(jobService.getJobs(request));
    }
}
