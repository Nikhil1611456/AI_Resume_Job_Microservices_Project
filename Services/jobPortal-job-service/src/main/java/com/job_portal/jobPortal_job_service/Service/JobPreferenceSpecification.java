package com.job_portal.jobPortal_job_service.Service;

import com.job_portal.jobPortal_job_service.DTO.JobPreferenceRequest;
import com.job_portal.jobPortal_job_service.Entity.Job;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class JobPreferenceSpecification {

    public static Specification<Job> build(JobPreferenceRequest request) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            // 1. Category filter (IT OR FINANCE)
            if (request.getCategories() != null
                    && !request.getCategories().isEmpty()) {

                predicates.add(
                        root.get("category").in(request.getCategories())
                );
            }

            // 2. Skills filter (Java OR Spring Boot OR React)
            if (request.getSkills() != null
                    && !request.getSkills().isEmpty()) {

                Join<Job, String> skillJoin =
                        root.join("skillSet", JoinType.INNER);

                List<Predicate> skillPredicates = new ArrayList<>();

                for (String skill : request.getSkills()) {

                    skillPredicates.add(
                            cb.like(
                                    cb.lower(skillJoin),
                                    "%" + skill.toLowerCase() + "%"
                            )
                    );
                }

                predicates.add(
                        cb.or(skillPredicates.toArray(new Predicate[0]))
                );

                query.distinct(true);
            }

            // 3. Multiple city filter
            if (request.getCities() != null
                    && !request.getCities().isEmpty()) {

                predicates.add(
                        cb.lower(root.get("location").get("city"))
                                .in(
                                        request.getCities().stream()
                                                .map(String::toLowerCase)
                                                .toList()
                                )
                );
            }

            // 4. Job type filter
            if (request.getJobTypes() != null
                    && !request.getJobTypes().isEmpty()) {

                predicates.add(
                        root.get("jobType").in(request.getJobTypes())
                );
            }

            // 5. Work mode filter
            if (request.getWorkModes() != null
                    && !request.getWorkModes().isEmpty()) {

                predicates.add(
                        root.get("workMode").in(request.getWorkModes())
                );
            }

//            // 6. Active jobs only
//            if (request.getActive() != null) {
//
//                predicates.add(
//                        cb.equal(root.get("active"), request.getActive())
//                );
//            }

            // 7. Minimum experience
            if (request.getMinExperience() != null) {

                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("experinceLevel").get("max_Level"),
                                request.getMinExperience()
                        )
                );
            }

            // 8. Maximum experience
            if (request.getMaxExperience() != null) {

                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("experinceLevel").get("min_Level"),
                                request.getMaxExperience()
                        )
                );
            }

            return cb.and(
                    predicates.toArray(new Predicate[0])
            );
        };
    }
}
