package com.job_portal.jobPortal_job_service.DTO;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExperienceLevel {
    private Integer min_Level;
    private Integer max_Level;
}
