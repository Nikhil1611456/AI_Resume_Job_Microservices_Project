package com.job_portal.jobPortal_job_service.Repository;

import com.job_portal.jobPortal_job_service.DTO.JobResponse;
import com.job_portal.jobPortal_job_service.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface JobServiceRepository extends JpaRepository<Job,Long>, JpaSpecificationExecutor<Job> {

}
