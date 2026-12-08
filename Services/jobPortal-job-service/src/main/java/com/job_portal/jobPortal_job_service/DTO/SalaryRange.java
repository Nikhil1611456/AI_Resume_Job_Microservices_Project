package com.job_portal.jobPortal_job_service.DTO;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalaryRange {
    private BigDecimal minSalary;
    private BigDecimal maxSalary;
}
