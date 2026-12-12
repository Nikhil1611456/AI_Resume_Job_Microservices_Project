package com.jobPortal.job_portal_CompanyServcie.Repository;

import com.jobPortal.job_portal_CompanyServcie.DTos.CompanyResponse;
import com.jobPortal.job_portal_CompanyServcie.Entity.Company;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyStatus;
import com.jobPortal.job_portal_CompanyServcie.Enums.CompanyType;
import com.jobPortal.job_portal_CompanyServcie.Enums.IndustryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company,Long> {
    boolean existsByName(String name);

    boolean existsByRegistrationNumber(String registrationNumber);

    boolean existsByNameAndIdNot(String name, Long id);

    boolean existsByRegistrationNumberAndIdNot(String registrationNumber, Long id);

    List<Company> findByCompanyStatusOrderByCreatedDateDesc(CompanyStatus status);

    @Query("""
            SELECT c FROM Company c
            WHERE (:status IS NULL OR c.companyStatus = :status)
              OR (:industry IS NULL OR c.industryType = :industry)
              OR (:type IS NULL OR c.companyType = :type)
            ORDER BY c.createdDate DESC
            """)
    List<Company> search(@Param("status") CompanyStatus status,
                         @Param("industry") IndustryType industry,
                         @Param("type") CompanyType type);

    Optional<Company> findByName(String name);
}
