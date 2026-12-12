package com.job_portal.jobPortal_job_service.Service;

import com.job_portal.jobPortal_job_service.DTO.JobSearchRequest;
import com.job_portal.jobPortal_job_service.Entity.Job;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class JobSpecification {
    public static Specification<Job> build(JobSearchRequest request) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            // 1. Work Mode Filter
            if (request.getWorkMode() != null) {

                predicates.add(
                        cb.equal(root.get("workMode"), request.getWorkMode())
                );
            }

            // 2. Job Type Filter
            if (request.getJobType() != null) {

                predicates.add(
                        cb.equal(root.get("jobType"),
                                request.getJobType())
                );
            }

            // 3. Job Category Filter
            if (request.getCategory() != null) {

                predicates.add(
                        cb.equal(root.get("category"),
                                request.getCategory())
                );
            }

            // 4. City Filter
            if (request.getCity() != null &&
                    !request.getCity().isBlank()) {

                predicates.add(
                        cb.equal(
                                cb.lower(root.get("location").get("city")),
                                request.getCity().toLowerCase()
                        )
                );
            }

            // 5. Skill Filter
            if (request.getSkill() != null &&
                    !request.getSkill().isBlank()) {

                Join<Job, String> skillJoin =
                        root.join("skillSet", JoinType.INNER);

                predicates.add(
                        cb.like(
                                cb.lower(skillJoin),
                                "%" + request.getSkill().toLowerCase() + "%"
                        )
                );

                query.distinct(true);
            }

            // Company Name Filter
            if (request.getCompanyName() != null &&
                    !request.getCompanyName().isBlank()) {

                predicates.add(
                        cb.like(
                                cb.lower(root.get("companyName")),
                                "%" + request.getCompanyName().toLowerCase() + "%"
                        )
                );
            }
            // Minimum Experience Filter
            if (request.getMinExperience() != null) {

                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("experinceLevel").get("max_Level"),
                                request.getMinExperience()
                        )
                );
            }

// Maximum Experience Filter
            if (request.getMaxExperience() != null) {

                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("experinceLevel").get("min_Level"),
                                request.getMaxExperience()
                        )
                );
            }
            return cb.and(predicates.toArray(new Predicate[0]));

        };
    }
}
