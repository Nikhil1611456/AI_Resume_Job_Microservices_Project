package com.example.job_portal_resumeService.Controller;

import com.example.job_portal_resumeService.DTO.ResumeSkillsRequest;
import com.example.job_portal_resumeService.DTO.ResumeSkillsResponse;
import com.example.job_portal_resumeService.Interface.ResumeSkillsService;
import com.example.job_portal_resumeService.Service.ResumeSkillsServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/resumeSkills")
public class ResumeSkillsController {

    private final ResumeSkillsServiceImpl resumeSkillsService;

    // ADD SKILL
    @PostMapping("/resume/{resumeId}/candidate/{candidateId}")
    public ResponseEntity<ResumeSkillsResponse> addResumeSkills(
            @PathVariable Long resumeId,
            @PathVariable Long candidateId,
            @Valid @RequestBody ResumeSkillsRequest request) {

        ResumeSkillsResponse response =
                resumeSkillsService.addResumeSkills(
                        resumeId,
                        candidateId,
                        request
                );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET ALL SKILLS
    @GetMapping("/resume/{resumeId}/candidate/{candidateId}")
    public ResponseEntity<List<ResumeSkillsResponse>> getResumeSkills(
            @PathVariable Long resumeId,
            @PathVariable Long candidateId) {

        List<ResumeSkillsResponse> response =
                resumeSkillsService.getResumeSkills(
                        resumeId,
                        candidateId
                );

        return ResponseEntity.ok(response);
    }

    // UPDATE SKILL
    @PutMapping("/resume/{resumeId}/candidate/{candidateId}/skill/{skillId}")
    public ResponseEntity<ResumeSkillsResponse> updateResumeSkills(
            @PathVariable Long resumeId,
            @PathVariable Long candidateId,
            @PathVariable Long skillId,
            @Valid @RequestBody ResumeSkillsRequest request) {

        ResumeSkillsResponse response =
                resumeSkillsService.updateResumeSkills(
                        resumeId,
                        candidateId,
                        skillId,
                        request
                );

        return ResponseEntity.ok(response);
    }

    // DELETE SKILL
    @DeleteMapping("/resume/{resumeId}/candidate/{candidateId}/skill/{skillId}")
    public ResponseEntity<Void> deleteResumeSkills(
            @PathVariable Long resumeId,
            @PathVariable Long candidateId,
            @PathVariable Long skillId) {

        resumeSkillsService.deleteResumeSkills(
                resumeId,
                candidateId,
                skillId
        );

        return ResponseEntity.noContent().build();
    }
}
