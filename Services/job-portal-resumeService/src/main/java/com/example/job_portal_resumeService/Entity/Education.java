package com.example.job_portal_resumeService.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Education {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Long id;

        @ManyToOne
        @JoinColumn(name = "resume_id", nullable = false)
        @JsonIgnore
        private Resume  resume;

        @Column(nullable = false)
        private String instituteName;

        @Column(nullable = false)
        private String degreeName;

        private String fieldOfStudy;

        @Column(nullable = false)
        private String grade;

        @Column(nullable = false)
        private LocalDate statDate;

        private LocalDate endDate;

        private boolean isCurrentlyStudying;

        private String description;

        @CreationTimestamp
        private LocalDateTime createdDate;
}
