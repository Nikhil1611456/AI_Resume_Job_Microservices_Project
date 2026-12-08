package com.jobPortal.job_portal_CompanyServcie.DTos;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class SocialLink {

    private String instagramUrl;
    private String facebookUrl;
    private String twitterUrl;
    private String linkedinUrl;
}
