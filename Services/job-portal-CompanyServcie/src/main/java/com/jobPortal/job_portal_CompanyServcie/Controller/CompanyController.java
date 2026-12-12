package com.jobPortal.job_portal_CompanyServcie.Controller;

import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyRequest;
import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyResponse;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyStatus;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyType;
import com.jobPortal.job_portal_CompanyServcie.Enums.IndustryType;
import com.jobPortal.job_portal_CompanyServcie.Services.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;


    // POST /api/companies
    @PostMapping
    public ResponseEntity<CompanyResponse> createCompany(@Valid @RequestBody CompanyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.createCompany(request));
    }

    // POST /api/companies/bulk
    @PostMapping("/bulk")
    public ResponseEntity<List<CompanyResponse>> createBulkCompany(
            @Valid @RequestBody List<@Valid CompanyRequest> requests) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyService.createBulkCompany(requests));
    }



    // PUT /api/companies/{id}
    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> updateCompany(@PathVariable Long id,
                                                         @Valid @RequestBody CompanyRequest request) {
        return ResponseEntity.ok(companyService.updateCompany(id, request));
    }

    // DELETE /api/companies/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/companies/{id}
    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getCompany(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.getCompany(id));
    }

    @GetMapping("/{companyName}")
    public ResponseEntity<CompanyResponse> getCompany(@PathVariable String companyName) {
        return ResponseEntity.ok(companyService.getCompanyByName(companyName));
    }

    // GET /api/companies
    // GET /api/companies?status=ACTIVE&industry=TECHNOLOGY&type=STARTUP
    @GetMapping
    public ResponseEntity<List<CompanyResponse>> getCompanies(
            @RequestParam(required = false) CompanyStatus status,
            @RequestParam(required = false) IndustryType industry,
            @RequestParam(required = false) CompanyType type) {

        if (status == null && industry == null && type == null) {
            return ResponseEntity.ok(companyService.getCompaniesByDefault());
        }
        return ResponseEntity.ok(companyService.getCompanies(status, industry, type));
    }

}
