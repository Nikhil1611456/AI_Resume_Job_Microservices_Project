package com.job_portal.jobPortal_job_service.DTO;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobLocation {

    private String address;
    private String city;
    private String state;
}
