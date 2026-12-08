package com.jobPortal.job_portal_CompanyServcie.DTos;

import com.jobPortal.job_portal_CompanyServcie.Enums.CompanySize;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyStatus;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyType;
import com.jobPortal.job_portal_CompanyServcie.Enums.IndustryType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyResponse {
    private Long id;

    private String name;
    private String slug;
    private String tagLine;
    private String description;
    private String logoUrl;
    private String coverImageUrl;
    private String website;
    private Integer foundedYear;

    private CompanySize companySize;


    private CompanyType companyType;


    private IndustryType industryType;


    private CompanyStatus companyStatus;



    private String registrationNumber;



    private List<SocialLink> socialLinkList;
}
