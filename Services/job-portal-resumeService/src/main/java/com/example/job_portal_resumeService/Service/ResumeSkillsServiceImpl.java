package com.example.job_portal_resumeService.Service;

import com.example.job_portal_resumeService.DTO.ResumeSkillsRequest;
import com.example.job_portal_resumeService.DTO.ResumeSkillsResponse;
import com.example.job_portal_resumeService.Entity.Resume;
import com.example.job_portal_resumeService.Entity.ResumeSkills;
import com.example.job_portal_resumeService.Interface.ResumeSkillsService;
import com.example.job_portal_resumeService.Repository.ResumeServiceRepo;
import com.example.job_portal_resumeService.Repository.ResumeSkillsServiceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ResumeSkillsServiceImpl implements ResumeSkillsService {

    private final ResumeSkillsServiceRepo resumeSkillsServiceRepo;
    private final ResumeServiceRepo resumeServiceRepo;

    // ADD SKILL
    @Override
    public ResumeSkillsResponse addResumeSkills(
            Long resumeId,
            Long candidateId,
            ResumeSkillsRequest request) {

        Resume resume = getOwnedResume(resumeId, candidateId);

        ResumeSkills skill = new ResumeSkills();

        skill.setResume(resume);

        mapRequestToEntity(request, skill);

        ResumeSkills savedSkill =
                resumeSkillsServiceRepo.save(skill);

        return mapToResponse(savedSkill);
    }

    // GET ALL SKILLS
    @Override
    @Transactional(readOnly = true)
    public List<ResumeSkillsResponse> getResumeSkills(
            Long resumeId,
            Long candidateId) {

        getOwnedResume(resumeId, candidateId);

        return resumeSkillsServiceRepo
                .findByResume_Id(resumeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // UPDATE SKILL
    @Override
    public ResumeSkillsResponse updateResumeSkills(
            Long resumeId,
            Long candidateId,
            Long skillId,
            ResumeSkillsRequest request) {

        getOwnedResume(resumeId, candidateId);

        ResumeSkills skill = resumeSkillsServiceRepo
                .findByIdAndResume_Id(skillId, resumeId)
                .orElseThrow(() ->
                        new RuntimeException("Skill not found"));

        mapRequestToEntity(request, skill);

        ResumeSkills updatedSkill =
                resumeSkillsServiceRepo.save(skill);

        return mapToResponse(updatedSkill);
    }

    // DELETE SKILL
    @Override
    public void deleteResumeSkills(
            Long resumeId,
            Long candidateId,
            Long skillId) {

        getOwnedResume(resumeId, candidateId);

        ResumeSkills skill = resumeSkillsServiceRepo
                .findByIdAndResume_Id(skillId, resumeId)
                .orElseThrow(() ->
                        new RuntimeException("Skill not found"));

        resumeSkillsServiceRepo.delete(skill);
    }

    // VALIDATE RESUME OWNERSHIP
    private Resume getOwnedResume(Long resumeId, Long candidateId) {

        return resumeServiceRepo
                .findByIdAndCandidateId(resumeId, candidateId)
                .orElseThrow(() ->
                        new RuntimeException("Resume not found"));
    }

    // REQUEST DTO TO ENTITY
    private void mapRequestToEntity(
            ResumeSkillsRequest request,
            ResumeSkills skill) {

        skill.setSkillName(request.getSkillName());

        skill.setProficiencyLevel(
                request.getProficiencyLevel()
        );

        skill.setYearsOfExperience(
                request.getYearsOfExperience()
        );
    }

    // ENTITY TO RESPONSE DTO
    private ResumeSkillsResponse mapToResponse(
            ResumeSkills skill) {

        ResumeSkillsResponse response =
                new ResumeSkillsResponse();

        response.setId(skill.getId());

        response.setResumeId(
                skill.getResume().getId()
        );

        response.setSkillName(skill.getSkillName());

        response.setProficiencyLevel(
                skill.getProficiencyLevel()
        );

        response.setYearsOfExperience(
                skill.getYearsOfExperience()
        );

        return response;
    }
}
