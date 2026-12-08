package com.job_portal.jobPortal_job_service.MapperClass;

import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import com.job_portal.jobPortal_job_service.Entity.Job;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;


public class MapToJobResponse {
    public static JobResponse map(Job job) {

        JobResponse response = new JobResponse();

        response.setId(job.getId());

        response.setJobTitle(job.getJobTitle());

        response.setDescription(job.getDescription());

        response.setRequirements(job.getRequirements());

        response.setResponsibilities(job.getResponsibilities());

        response.setBenefits(job.getBenefits());

        response.setCompanyName(job.getCompanyName());

        response.setCategory(job.getCategory());

        response.setSkillSet(job.getSkillSet());

        response.setTags(job.getTags());

        response.setLocation(job.getLocation());

        response.setSalaryRange(job.getSalaryRange());

        response.setJobType(job.getJobType());

        response.setWorkMode(job.getWorkMode());

        response.setExperienceLevel(job.getExperinceLevel());

        response.setOpenings(job.getOpenings());

        response.setApplicationDeadLine(job.getApplicationDeadLine());

        response.setActive(job.getActive());

        response.setPublishedAt(job.getPublishedAt());
        response.setEmployeeId(job.getEmployeeId());

        return response;
    }

}
