package com.example.job_portal_resumeService.Controller;

import com.example.job_portal_resumeService.DTO.EducationRequest;
import com.example.job_portal_resumeService.DTO.EducationResponse;
import com.example.job_portal_resumeService.Interface.EducationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/candidates/{candidateId}/resumes/{resumeId}/education")
@RequiredArgsConstructor
public class EducationController {

    private final EducationService educationService;

    // ADD EDUCATION
    @PostMapping
    public ResponseEntity<EducationResponse> addEducation(
            @PathVariable Long candidateId,
            @PathVariable Long resumeId,
            @Valid @RequestBody EducationRequest request) {

        EducationResponse response =
                educationService.addEducation(
                        request, resumeId, candidateId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // GET ALL EDUCATIONS
    @GetMapping
    public ResponseEntity<List<EducationResponse>> getEducations(
            @PathVariable Long candidateId,
            @PathVariable Long resumeId) {

        return ResponseEntity.ok(
                educationService.getEducations(
                        resumeId, candidateId));
    }

    // UPDATE EDUCATION
    @PutMapping("/{educationId}")
    public ResponseEntity<EducationResponse> updateEducation(
            @PathVariable Long candidateId,
            @PathVariable Long resumeId,
            @PathVariable Long educationId,
            @Valid @RequestBody EducationRequest request) {

        return ResponseEntity.ok(
                educationService.updateEducation(
                        request,
                        resumeId,
                        candidateId,
                        educationId));
    }

    // DELETE EDUCATION
    @DeleteMapping("/{educationId}")
    public ResponseEntity<Void> deleteEducation(
            @PathVariable Long candidateId,
            @PathVariable Long resumeId,
            @PathVariable Long educationId) {

        educationService.deleteEducation(
                educationId,
                resumeId,
                candidateId);

        return ResponseEntity.noContent().build();
    }
}
