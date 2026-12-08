package com.example.job_portal_resumeService.Mapper;

import com.example.job_portal_resumeService.DTO.ResumeResponse;
import com.example.job_portal_resumeService.DTO.WorkExperinceRequest;
import com.example.job_portal_resumeService.DTO.WorkExperinceResponse;
import com.example.job_portal_resumeService.Entity.WorkExperience;

import java.util.List;

public class MapToResponse {
    public static WorkExperinceResponse mapToResponse(
            WorkExperience experience) {

        WorkExperinceResponse response =
                new WorkExperinceResponse();

        response.setId(experience.getId());
        response.setResumeId(experience.getResume().getId());

        response.setCompanyName(experience.getCompanyName());
        response.setCompanyLogoUrl(experience.getCompanyLogoUrl());
        response.setJobTitle(experience.getJobTitle());

        response.setJobType(experience.getJobType());
        response.setLocation(experience.getLocation());

        response.setStartDate(experience.getStartDate());
        response.setEndDate(experience.getEndDate());

        response.setIsCurrentlyWorking(
                experience.getIsCurrentlyWorking()
        );

        response.setProjectDescription(experience.getProjectDescription());
        response.setTechnologies(experience.getTechnologies());

        response.setDisplayOrder(experience.getDisplayOrder());

        return response;
    }
    // REQUEST DTO TO ENTITY
    public static void mapRequestToEntity(
            WorkExperinceRequest request,
            WorkExperience experience) {

        experience.setCompanyName(request.getCompanyName());
        experience.setCompanyLogoUrl(request.getCompanyLogoUrl());
        experience.setJobTitle(request.getJobTitle());
        experience.setJobType(request.getJobType());
        experience.setLocation(request.getLocation());

        experience.setStartDate(request.getStartDate());

        boolean currentlyWorking =
                Boolean.TRUE.equals(request.getIsCurrentlyWorking());

        experience.setIsCurrentlyWorking(currentlyWorking);

        experience.setEndDate(
                currentlyWorking ? null : request.getEndDate()
        );

        experience.setProjectDescription(request.getProjectDescription());

        experience.setTechnologies(
                request.getTechnologies() != null
                        ? request.getTechnologies()
                        : List.of()
        );

        experience.setDisplayOrder(
                request.getDisplayOrder() != null
                        ? request.getDisplayOrder()
                        : 0
        );
    }
}
