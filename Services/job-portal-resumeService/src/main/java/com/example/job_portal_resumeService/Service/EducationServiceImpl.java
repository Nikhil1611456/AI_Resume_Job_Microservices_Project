package com.example.job_portal_resumeService.Service;

import com.example.job_portal_resumeService.DTO.EducationRequest;
import com.example.job_portal_resumeService.DTO.EducationResponse;
import com.example.job_portal_resumeService.Entity.Education;
import com.example.job_portal_resumeService.Entity.Resume;
import com.example.job_portal_resumeService.Interface.EducationService;
import com.example.job_portal_resumeService.Repository.EducationServiceRepo;
import com.example.job_portal_resumeService.Repository.ResumeServiceRepo;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EducationServiceImpl implements EducationService {

    private final EducationServiceRepo educationServiceRepo;
    private final ResumeServiceRepo resumeServiceRepo;

    // ADD EDUCATION
    @Override
    public EducationResponse addEducation(
            EducationRequest request,
            Long resumeId,
            Long candidateId) {

        Resume resume = getOwnedResume(resumeId, candidateId);

        Education education = new Education();

        education.setResume(resume);

        mapRequestToEntity(request, education);

        Education savedEducation =
                educationServiceRepo.save(education);

        return mapToResponse(savedEducation);
    }

    // GET ALL EDUCATIONS
    @Override
    @Transactional(readOnly = true)
    public List<EducationResponse> getEducations(
            Long resumeId,
            Long candidateId) {

        getOwnedResume(resumeId, candidateId);

        return educationServiceRepo
                .findByResume_IdOrderByStartDateDesc(resumeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // UPDATE EDUCATION
    @Override
    public EducationResponse updateEducation(
            EducationRequest request,
            Long resumeId,
            Long candidateId,
            Long educationId) {

        getOwnedResume(resumeId, candidateId);

        Education education = educationServiceRepo
                .findByIdAndResume_Id(educationId, resumeId)
                .orElseThrow(() ->
                        new RuntimeException("Education not found"));

        mapRequestToEntity(request, education);

        Education updatedEducation =
                educationServiceRepo.save(education);

        return mapToResponse(updatedEducation);
    }

    // DELETE EDUCATION
    @Override
    public void deleteEducation(
            Long educationId,
            Long resumeId,
            Long candidateId) {

        getOwnedResume(resumeId, candidateId);

        Education education = educationServiceRepo
                .findByIdAndResume_Id(educationId, resumeId)
                .orElseThrow(() ->
                        new RuntimeException("Education not found"));

        educationServiceRepo.delete(education);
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

    // REQUEST DTO TO ENTITY
    private void mapRequestToEntity(
            EducationRequest request,
            Education education) {

        education.setInstituteName(request.getInstitutionName());

        education.setDegreeName(request.getDegree());

        education.setFieldOfStudy(request.getFieldOfStudy());

        education.setGrade(request.getGrade());

        education.setStatDate(request.getStartDate());

        boolean currentlyStudying = request.isCurrentlyStudying();

        education.setCurrentlyStudying(currentlyStudying);

        education.setEndDate(
                currentlyStudying ? null : request.getEndDate()
        );

        education.setDescription(request.getDescription());
    }

    // ENTITY TO RESPONSE DTO
    private EducationResponse mapToResponse(
            Education education) {

        EducationResponse response = new EducationResponse();

        response.setId(education.getId());

        response.setResumeId(
                education.getResume().getId()
        );

        response.setInstitutionName(education.getInstituteName());

        response.setDegree(education.getDegreeName());

        response.setFieldOfStudy(education.getFieldOfStudy());

        response.setGrade(education.getGrade());

        response.setStartDate(education.getStatDate());

        response.setEndDate(education.getEndDate());

        response.setCurrentlyStudying(
                education.isCurrentlyStudying()
        );

        response.setDescription(education.getDescription());

        return response;
    }
}
