package com.jobPortal.job_portal_CompanyServcie.Entity;

import com.jobPortal.job_portal_CompanyServcie.DTos.SocialLink;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanySize;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyStatus;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyType;
import com.jobPortal.job_portal_CompanyServcie.Enums.IndustryType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;
    private String slug;
    private String tagLine;
    private String description;
    private String logoUrl;
    private String coverImageUrl;
    private String website;
    @Column(nullable = false)
    private Integer foundedYear;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CompanySize companySize;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CompanyType companyType;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private IndustryType industryType;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CompanyStatus companyStatus;


    @Column(unique = true, nullable = false)
    private String registrationNumber;


    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "company_social_links",
            joinColumns = @JoinColumn(name = "id"))
    private List<SocialLink> socialLinkList;

    @CreationTimestamp
    private LocalDateTime createdDate;

}
