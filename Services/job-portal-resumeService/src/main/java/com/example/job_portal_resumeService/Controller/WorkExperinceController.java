package com.example.job_portal_resumeService.Controller;

import com.example.job_portal_resumeService.DTO.WorkExperinceRequest;
import com.example.job_portal_resumeService.DTO.WorkExperinceResponse;
import com.example.job_portal_resumeService.Service.WorkExperinceServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/workExperince")
public class WorkExperinceController {

    private final WorkExperinceServiceImpl workExperienceService;

    // ADD WORK EXPERIENCE
    @PostMapping("/resume/{resumeId}/candidate/{candidateId}")
    public ResponseEntity<WorkExperinceResponse> addWorkExperience(
            @PathVariable Long resumeId,
            @PathVariable Long candidateId,
            @Valid @RequestBody WorkExperinceRequest request) {

        WorkExperinceResponse response =
                workExperienceService.addWorkExperience(
                        request, resumeId, candidateId
                );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET ALL WORK EXPERIENCES
    @GetMapping("/resume/{resumeId}/candidate/{candidateId}")
    public ResponseEntity<List<WorkExperinceResponse>> getWorkExperiences(
            @PathVariable Long resumeId,
            @PathVariable Long candidateId) {

        List<WorkExperinceResponse> response =
                workExperienceService.getWorkExperiences(
                        resumeId, candidateId
                );

        return ResponseEntity.ok(response);
    }

    // UPDATE WORK EXPERIENCE
    @PutMapping("/resume/{resumeId}/candidate/{candidateId}/experience/{workExperienceId}")
    public ResponseEntity<WorkExperinceResponse> updateWorkExperience(
            @PathVariable Long resumeId,
            @PathVariable Long candidateId,
            @PathVariable Long workExperienceId,
            @Valid @RequestBody WorkExperinceRequest request) {

        WorkExperinceResponse response =
                workExperienceService.updateWorkExperience(
                        request,
                        resumeId,
                        candidateId,
                        workExperienceId
                );

        return ResponseEntity.ok(response);
    }

    // DELETE WORK EXPERIENCE
    @DeleteMapping("/resume/{resumeId}/candidate/{candidateId}/experience/{workExperienceId}")
    public ResponseEntity<Void> deleteWorkExperience(
            @PathVariable Long resumeId,
            @PathVariable Long candidateId,
            @PathVariable Long workExperienceId) {

        workExperienceService.deleteWorkExperience(
                resumeId,
                candidateId,
                workExperienceId
        );

        return ResponseEntity.noContent().build();
    }
}
