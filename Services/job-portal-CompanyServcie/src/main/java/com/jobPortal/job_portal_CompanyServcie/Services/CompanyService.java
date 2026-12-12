package com.jobPortal.job_portal_CompanyServcie.Services;

import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyRequest;
import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyResponse;
import com.jobPortal.job_portal_CompanyServcie.Entity.Company;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyStatus;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyType;
import com.jobPortal.job_portal_CompanyServcie.Enums.IndustryType;
import com.jobPortal.job_portal_CompanyServcie.Interface.CompanyServiceInterface;
import com.jobPortal.job_portal_CompanyServcie.Repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService implements CompanyServiceInterface {

    private final CompanyRepository companyRepository;

    @Override
    @Transactional
    public CompanyResponse createCompany(CompanyRequest request) {
        if (companyRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Company with name '" + request.getName() + "' already exists");
        }
        if (companyRepository.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Company with registration number '" + request.getRegistrationNumber() + "' already exists");
        }

        Company company = new Company();
        applyRequest(company, request);
        // New companies should not self-assign status; they await verification.
        company.setCompanyStatus(CompanyStatus.PENDING_VERIFICATION);

        return toResponse(companyRepository.save(company));
    }

    @Override
    @Transactional
    public CompanyResponse updateCompany(Long id, CompanyRequest request) {
        Company company = findOrThrow(id);

        if (companyRepository.existsByNameAndIdNot(request.getName(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Company with name '" + request.getName() + "' already exists");
        }
        if (companyRepository.existsByRegistrationNumberAndIdNot(request.getRegistrationNumber(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Company with registration number '" + request.getRegistrationNumber() + "' already exists");
        }

        applyRequest(company, request);
        company.setCompanyStatus(request.getCompanyStatus());

        return toResponse(companyRepository.save(company));
    }

    @Override
    @Transactional
    public void deleteCompany(Long id) {
        Company company = findOrThrow(id);
        companyRepository.delete(company);
    }
    @Transactional
    public List<CompanyResponse> createBulkCompany(List<CompanyRequest> requests) {

        if (requests == null || requests.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Company request list cannot be empty"
            );
        }

        // Validate duplicate names and registration numbers
        List<String> names = new ArrayList<>();
        List<String> registrationNumbers = new ArrayList<>();

        for (CompanyRequest request : requests) {

            if (request.getName() == null || request.getName().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Company name cannot be empty"
                );
            }

            if (request.getRegistrationNumber() == null ||
                    request.getRegistrationNumber().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Registration number cannot be empty"
                );
            }

            if (names.contains(request.getName().trim().toLowerCase())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Duplicate company name in request: " + request.getName()
                );
            }

            if (registrationNumbers.contains(
                    request.getRegistrationNumber().trim().toLowerCase())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Duplicate registration number in request: "
                                + request.getRegistrationNumber()
                );
            }

            names.add(request.getName().trim().toLowerCase());
            registrationNumbers.add(
                    request.getRegistrationNumber().trim().toLowerCase()
            );

            if (companyRepository.existsByName(request.getName())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Company already exists: " + request.getName()
                );
            }

            if (companyRepository.existsByRegistrationNumber(
                    request.getRegistrationNumber())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Registration number already exists: "
                                + request.getRegistrationNumber()
                );
            }
        }

        // Convert DTOs into entities
        List<Company> companies = new ArrayList<>();

        for (CompanyRequest request : requests) {

            Company company = new Company();

            applyRequest(company, request);

            // Companies must wait for verification
            company.setCompanyStatus(CompanyStatus.PENDING_VERIFICATION);

            companies.add(company);
        }

        // Save all companies in one repository operation
        List<Company> savedCompanies = companyRepository.saveAll(companies);

        // Convert entities into response DTOs
        return savedCompanies.stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyResponse getCompany(Long companyId) {
        return toResponse(findOrThrow(companyId));
    }


    @Transactional(readOnly = true)
    public CompanyResponse getCompanyByName(String companyName) {
        return toResponse(companyRepository.findByName(companyName)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Company not found with name: " + companyName
                )));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyResponse> getCompanies(CompanyStatus companyStatus,
                                              IndustryType industryType,
                                              CompanyType companyType) {
        return companyRepository.search(companyStatus, industryType, companyType)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyResponse> getCompaniesByDefault() {
        return companyRepository
                .findByCompanyStatusOrderByCreatedDateDesc(CompanyStatus.ACTIVE)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ---------- helpers ----------

    private Company findOrThrow(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Company not found with id " + id));
    }

    private void applyRequest(Company company, CompanyRequest r) {
        company.setName(r.getName());
        company.setSlug(r.getSlug());
        company.setTagLine(r.getTagLine());
        company.setDescription(r.getDescription());
        company.setLogoUrl(r.getLogoUrl());
        company.setCoverImageUrl(r.getCoverImageUrl());
        company.setWebsite(r.getWebsite());
        company.setFoundedYear(r.getFoundedYear());
        company.setCompanySize(r.getCompanySize());
        company.setCompanyType(r.getCompanyType());
        company.setIndustryType(r.getIndustryType());
        company.setRegistrationNumber(r.getRegistrationNumber());

        // Mutate the existing collection instead of replacing it (safe for Hibernate @ElementCollection)
        if (company.getSocialLinkList() == null) {
            company.setSocialLinkList(new ArrayList<>());
        } else {
            company.getSocialLinkList().clear();
        }
        if (r.getSocialLinkList() != null) {
            company.getSocialLinkList().addAll(r.getSocialLinkList());
        }
    }

    private CompanyResponse toResponse(Company c) {
        CompanyResponse res = new CompanyResponse();
        res.setId(c.getId());
        res.setName(c.getName());
        res.setSlug(c.getSlug());
        res.setTagLine(c.getTagLine());
        res.setDescription(c.getDescription());
        res.setLogoUrl(c.getLogoUrl());
        res.setCoverImageUrl(c.getCoverImageUrl());
        res.setWebsite(c.getWebsite());
        res.setFoundedYear(c.getFoundedYear());
        res.setCompanySize(c.getCompanySize());
        res.setCompanyType(c.getCompanyType());
        res.setIndustryType(c.getIndustryType());
        res.setCompanyStatus(c.getCompanyStatus());
        res.setRegistrationNumber(c.getRegistrationNumber());
        res.setSocialLinkList(c.getSocialLinkList() == null
                ? List.of() : new ArrayList<>(c.getSocialLinkList()));
        return res;
    }
}