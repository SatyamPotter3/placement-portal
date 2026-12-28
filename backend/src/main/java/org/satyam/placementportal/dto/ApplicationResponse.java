package org.satyam.placementportal.dto;

import lombok.Builder;
import lombok.Getter;
import org.satyam.placementportal.enums.ApplicationStatus;
import java.time.LocalDateTime;

@Getter
@Builder
public class ApplicationResponse {
    private Long id;
    private Long jobId;
    private String jobTitle;
    private String companyName;
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private String rollNo;
    private String branch;
    private Double cgpa;
    private String phone;
    private String resumePath;
    private ApplicationStatus status;
    private String remarks;
    private LocalDateTime appliedAt;
    private LocalDateTime updatedAt;
}
