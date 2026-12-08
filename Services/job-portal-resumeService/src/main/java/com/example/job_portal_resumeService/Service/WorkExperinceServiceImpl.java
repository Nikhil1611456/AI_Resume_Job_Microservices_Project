package com.example.job_portal_resumeService.Service;

import com.example.job_portal_resumeService.DTO.WorkExperinceRequest;
import com.example.job_portal_resumeService.DTO.WorkExperinceResponse;
import com.example.job_portal_resumeService.Entity.Resume;
import com.example.job_portal_resumeService.Entity.WorkExperience;
import com.example.job_portal_resumeService.Interface.WorkExperienceService;
import com.example.job_portal_resumeService.Mapper.MapToResponse;
import com.example.job_portal_resumeService.Repository.ResumeServiceRepo;
import com.example.job_portal_resumeService.Repository.WorkExperinceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class WorkExperinceServiceImpl implements WorkExperienceService {


    private final WorkExperinceRepo workExperienceRepo;
    private final ResumeServiceRepo resumeServiceRepo;

    // ADD WORK EXPERIENCE
    @Override
    public WorkExperinceResponse addWorkExperience(
            WorkExperinceRequest request,
            Long resumeId,
            Long candidateId) {

        Resume resume = getOwnedResume(resumeId, candidateId);

        WorkExperience experience = new WorkExperience();

        experience.setResume(resume);

        MapToResponse.mapRequestToEntity(request,experience);

        WorkExperience savedExperience =
                workExperienceRepo.save(experience);

        return MapToResponse.mapToResponse(savedExperience);
    }


    // GET ALL WORK EXPERIENCES
    @Override
    @Transactional(readOnly = true)
    public List<WorkExperinceResponse> getWorkExperiences(
            Long resumeId,
            Long candidateId) {

        getOwnedResume(resumeId, candidateId);

        return workExperienceRepo
                .findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(MapToResponse::mapToResponse)
                .toList();
    }

    // UPDATE WORK EXPERIENCE
    @Override
    public WorkExperinceResponse updateWorkExperience(
            WorkExperinceRequest request,
            Long resumeId,
            Long candidateId,
            Long workExperienceId) {

        getOwnedResume(resumeId, candidateId);

        WorkExperience experience = workExperienceRepo
                .findByIdAndResume_Id(workExperienceId, resumeId)
                .orElseThrow(() ->
                        new RuntimeException("Work experience not found"));

        MapToResponse.mapRequestToEntity(request, experience);

        WorkExperience updatedExperience =
                workExperienceRepo.save(experience);

        return MapToResponse.mapToResponse(updatedExperience);
    }


    // DELETE WORK EXPERIENCE
    @Override
    public void deleteWorkExperience(
            Long resumeId,
            Long candidateId,
            Long workExperienceId) {

        getOwnedResume(resumeId, candidateId);

        WorkExperience experience = workExperienceRepo
                .findByIdAndResume_Id(workExperienceId, resumeId)
                .orElseThrow(() ->
                        new RuntimeException("Work experience not found"));

        workExperienceRepo.delete(experience);
    }

    // VALIDATE RESUME OWNERSHIP
    private Resume getOwnedResume(Long resumeId, Long candidateId) {

        return resumeServiceRepo
                .findByIdAndCandidateId(resumeId, candidateId)
                .orElseThrow(() ->
                        new RuntimeException("Resume not found"));
    }



    // ENTITY TO RESPONSE DTO

}
