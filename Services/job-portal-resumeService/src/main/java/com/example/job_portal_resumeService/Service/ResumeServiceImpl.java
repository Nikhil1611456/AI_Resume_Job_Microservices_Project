package com.example.job_portal_resumeService.Service;

import com.example.job_portal_resumeService.DTO.*;
import com.example.job_portal_resumeService.Entity.Resume;
import com.example.job_portal_resumeService.Interface.ResumeService;
import com.example.job_portal_resumeService.Repository.ResumeServiceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Supplier;

@Service
@RequiredArgsConstructor
@Transactional
public class ResumeServiceImpl implements ResumeService {

    private final ResumeServiceRepo resumeServiceRepo;

    // CREATE RESUME
    @Override
    public ResumeResponse createResume(
            Long candidateId,
            ResumeRequest request) {

        Resume resume = new Resume();

        resume.setCandidateId(candidateId);
        resume.setTitle(request.getTitle());

        // Use default values if not provided
        if (request.getTemplate() != null) {
            resume.setTemplate(request.getTemplate());
        }

        if (request.getVisibility() != null) {
            resume.setVisibility(request.getVisibility());
        }

        resume.setPersonalInfo(request.getPersonalInfo());

        resume.setSummary(request.getSummary());

        resume.setCompletionScore(0);

        Resume savedResume = resumeServiceRepo.save(resume);

        return mapToResponse(savedResume);
    }

    // GET RESUME BY ID
    @Override
    @Transactional(readOnly = true)
    public ResumeResponse getResumeById(
            Long candidateId,
            Long resumeId) {

        Resume resume = getOwnedResume(resumeId, candidateId);

        return mapToResponse(resume);
    }

    // GET ALL RESUMES
    @Override
    @Transactional(readOnly = true)
    public List<ResumeResponse> getResumes() {

        return resumeServiceRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // UPDATE PERSONAL INFORMATION
    @Override
    public ResumeResponse updatePersonalInfo(
            Long resumeId,
            Long candidateId,
            PersonalInfo personalInfo) {

        Resume resume = getOwnedResume(resumeId, candidateId);

        resume.setPersonalInfo(personalInfo);

        Resume updatedResume = resumeServiceRepo.save(resume);

        return mapToResponse(updatedResume);
    }

    // UPDATE SUMMARY
    @Override
    public ResumeResponse updateSummary(
            Long resumeId,
            Long candidateId,
            String summary) {

        Resume resume = getOwnedResume(resumeId, candidateId);

        resume.setSummary(summary);

        Resume updatedResume = resumeServiceRepo.save(resume);

        return mapToResponse(updatedResume);
    }

    // DELETE RESUME
    @Override
    public void deleteResume(
            Long resumeId,
            Long candidateId) {

        Resume resume = getOwnedResume(resumeId, candidateId);

        resumeServiceRepo.delete(resume);
    }

    // VALIDATE RESUME OWNERSHIP
    private Resume getOwnedResume(
            Long resumeId,
            Long candidateId) {

        return resumeServiceRepo
                .findByIdAndCandidateId(resumeId, candidateId)
                .orElseThrow(() ->
                        new RuntimeException("Resume not found"));
    }

    // ENTITY TO RESPONSE DTO
    private ResumeResponse mapToResponse(Resume resume) {

        ResumeResponse response = new ResumeResponse();

        response.setId(resume.getId());

        response.setCandidateId(resume.getCandidateId());

        response.setTitle(resume.getTitle());

        response.setSummary(resume.getSummary());

        response.setResumeTemplate(resume.getTemplate());

        response.setResumeVisibility(resume.getVisibility());

        response.setPersonalInfo(resume.getPersonalInfo());

        response.setCompletionScore(resume.getCompletionScore());

        response.setCreatedAt(resume.getCreatedDate());

        // Map child entities to their respective DTOs
        response.setWorkExperiences(
                mapList(
                        resume.getWorkExperiences(),
                        WorkExperinceResponse::new
                )
        );

        response.setResumeSkills(
                mapList(
                        resume.getResumeSkills(),
                        ResumeSkillsResponse::new
                )
        );

        response.setEducations(
                mapList(
                        resume.getEducations(),
                        EducationResponse::new
                )
        );

        return response;
    }

    // GENERIC CHILD ENTITY TO DTO MAPPER
    private <S, T> List<T> mapList(
            List<S> source,
            Supplier<T> targetSupplier) {

        if (source == null || source.isEmpty()) {
            return List.of();
        }

        return source.stream()
                .map(entity -> {
                    T dto = targetSupplier.get();

                    BeanUtils.copyProperties(entity, dto);

                    return dto;
                })
                .toList();
    }
}
