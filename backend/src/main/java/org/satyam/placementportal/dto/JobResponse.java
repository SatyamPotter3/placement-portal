package org.satyam.placementportal.dto;

import lombok.Builder;
import lombok.Getter;
import org.satyam.placementportal.enums.JobType;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
public class JobResponse {
private Long id;
private Long companyId;
private String companyName;
private String title;
private String description;
private String location;
private JobType jobType;
private Double packageLpa;
private Double minCgpa;
private Integer maxBacklogs;
private String allowedBranches;
private LocalDate deadline;
private boolean active;
private LocalDateTime createdAt;
}
