package com.example.job_portal_resumeService.DTO;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonalInfo {

    private String firstName;
    private String lastName;
    private String headLine;
    private String email;
    private String phoneNumber;
    private String city;
    private String country;
    private String gitHubUrl;
    private String linkedinUrl;
}
