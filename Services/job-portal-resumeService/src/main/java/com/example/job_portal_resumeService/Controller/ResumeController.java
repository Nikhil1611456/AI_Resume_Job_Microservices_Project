package com.example.job_portal_resumeService.Controller;

import com.example.job_portal_resumeService.DTO.PersonalInfo;
import com.example.job_portal_resumeService.DTO.ResumeRequest;
import com.example.job_portal_resumeService.DTO.ResumeResponse;
import com.example.job_portal_resumeService.Interface.ResumeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/candidates/{candidateId}/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    // CREATE RESUME
    @PostMapping
    public ResponseEntity<ResumeResponse> createResume(
            @PathVariable Long candidateId,
            @Valid @RequestBody ResumeRequest request) {

        ResumeResponse response =
                resumeService.createResume(candidateId, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // GET RESUME BY ID
    @GetMapping("/{resumeId}")
    public ResponseEntity<ResumeResponse> getResumeById(
            @PathVariable Long candidateId,
            @PathVariable Long resumeId) {

        return ResponseEntity.ok(
                resumeService.getResumeById(candidateId, resumeId)
        );
    }

    // GET ALL RESUMES
    @GetMapping
    public ResponseEntity<List<ResumeResponse>> getResumes() {

        return ResponseEntity.ok(
                resumeService.getResumes()
        );
    }

    // UPDATE PERSONAL INFORMATION
    @PutMapping("/{resumeId}/personal-info")
    public ResponseEntity<ResumeResponse> updatePersonalInfo(
            @PathVariable Long candidateId,
            @PathVariable Long resumeId,
            @Valid @RequestBody PersonalInfo personalInfo) {

        return ResponseEntity.ok(
                resumeService.updatePersonalInfo(
                        resumeId,
                        candidateId,
                        personalInfo
                )
        );
    }

    // UPDATE SUMMARY
    @PatchMapping("/{resumeId}/summary")
    public ResponseEntity<ResumeResponse> updateSummary(
            @PathVariable Long candidateId,
            @PathVariable Long resumeId,
            @RequestBody String summary) {

        return ResponseEntity.ok(
                resumeService.updateSummary(
                        resumeId,
                        candidateId,
                        summary
                )
        );
    }

    // DELETE RESUME
    @DeleteMapping("/{resumeId}")
    public ResponseEntity<Void> deleteResume(
            @PathVariable Long candidateId,
            @PathVariable Long resumeId) {

        resumeService.deleteResume(resumeId, candidateId);

        return ResponseEntity.noContent().build();
    }
}
