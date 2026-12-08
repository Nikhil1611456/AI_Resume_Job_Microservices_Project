package com.jobPortal.job_portal_CompanyServcie.Interface;

import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyRequest;
import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyResponse;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyStatus;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyType;
import com.jobPortal.job_portal_CompanyServcie.Enums.IndustryType;

import java.util.List;

public interface CompanyServiceInterface {
    CompanyResponse createCompany(CompanyRequest companyRequest);
    CompanyResponse updateCompany(Long id, CompanyRequest companyRequest);
    void deleteCompany(Long id);
    CompanyResponse getCompany(Long companyId);
    List<CompanyResponse> getCompanies(CompanyStatus companyStatus, IndustryType industryType, CompanyType companyType);
    List<CompanyResponse> getCompaniesByDefault();
}
