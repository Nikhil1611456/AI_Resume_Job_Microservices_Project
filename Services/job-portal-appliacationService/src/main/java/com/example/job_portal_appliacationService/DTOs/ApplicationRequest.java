package com.example.job_portal_appliacationService.DTOs;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationRequest {

    @NotNull(message = "")
    private Long candidateId;

    private Long JobId;
     private Long resumeId;
     private String coverLetter;
    private BigDecimal expectedSalary;

}
