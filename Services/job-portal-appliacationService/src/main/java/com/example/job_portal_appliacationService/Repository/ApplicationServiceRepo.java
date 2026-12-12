package com.example.job_portal_appliacationService.Repository;

import com.example.job_portal_appliacationService.Entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationServiceRepo extends JpaRepository<Application, Long> {

    List<Application> findByCandidateId(Long candidateId);

    List<Application> findByEmployeeId(Long employeeId);

    List<Application> findByJobId(Long jobId);
    Optional<Application> findByCompanyName(String name);
    Optional<Application> findByCandidateIdAndJobId(
            Long candidateId, Long jobId
    );
}
