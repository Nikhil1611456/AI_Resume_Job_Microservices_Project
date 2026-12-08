package com.example.job_portal_resumeService.DTO;

import com.zosh.job.Domain.JobType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkExperinceResponse {
    private Long id;
    private Long resumeId;

    private String companyName;
    private String companyLogoUrl;
    private String jobTitle;

    private JobType jobType;
    private String location;

    private LocalDate startDate;
    private LocalDate endDate;

    private Boolean isCurrentlyWorking;

    private String projectDescription;
    private List<String> technologies;

    private Integer displayOrder;


}
