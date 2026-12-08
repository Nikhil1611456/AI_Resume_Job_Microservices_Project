package com.jobPortal.job_portal_CompanyServcie.DTos;

import com.jobPortal.job_portal_CompanyServcie.Enums.CompanySize;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyStatus;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyType;
import com.jobPortal.job_portal_CompanyServcie.Enums.IndustryType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyRequest {
    @NotBlank(message = "Company name is required")
    private String name;

    @NotBlank(message = "Slug is required")
    private String slug;

    @NotBlank(message = "Tagline is required")
    private String tagLine;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Logo URL is required")
    private String logoUrl;

    @NotBlank(message = "Cover image URL is required")
    private String coverImageUrl;

    @NotBlank(message = "Website is required")
    private String website;

    @NotNull(message = "Founded year is required")
    private Integer foundedYear;

    @NotNull(message = "Company size is required")
    private CompanySize companySize;

    @NotNull(message = "Company type is required")
    private CompanyType companyType;

    @NotNull(message = "Industry type is required")
    private IndustryType industryType;

    @NotNull(message = "Company status is required")
    private CompanyStatus companyStatus;

    @NotBlank(message = "Registration number is required")
    private String registrationNumber;


    private List<SocialLink> socialLinkList;
}
