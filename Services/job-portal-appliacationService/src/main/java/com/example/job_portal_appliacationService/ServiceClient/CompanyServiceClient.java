package com.example.job_portal_appliacationService.ServiceClient;

import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient("job-portal-CompanyService")
public interface CompanyServiceClient {

    @GetMapping("/api/company/{companyName}")
    CompanyResponse getCompanyByName(@NotNull(message = "Company Name is required") String companyName);
}
