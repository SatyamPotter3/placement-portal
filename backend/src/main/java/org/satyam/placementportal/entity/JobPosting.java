package org.satyam.placementportal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.satyam.placementportal.enums.JobType;

import java.time.LocalDate;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name="job_postings")
@Getter
@Setter
@NoArgsConstructor
public class JobPosting extends BaseEntity {
    @ManyToOne(fetch = LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    @Column(nullable = false)
    private String title;
    @Column(length = 4000)
    private String description;
    private String location;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType jobType;
    private Double packageLpa;
    // Eligibility criteria
    private Double minCgpa;
    private Integer maxBacklogs;
    private String allowedBranches; //Example= "CSE,IT,ECE".
    private LocalDate deadline;
    private boolean active = true;
}


